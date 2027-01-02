// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n49 extends FrameLayout {
    public final fl4 a;
    public final TextView b;
    public final ce0 c;
    public final ImageView d;
    public final vf0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final n57 s;
    public int w;
    public dt2 x;

    public n49(Context context, int i, n57 n57Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = n57Var;
        fl4 fl4Var = new fl4(context, null);
        this.a = fl4Var;
        fl4Var.e(eve.A8, eve.c6, -1);
        fl4Var.setViewType(13);
        fl4Var.setIsSingleCell(false);
        addView(fl4Var, f2i.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        fwe.X(textView, eve.y8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, f2i.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        ce0 ce0Var = new ce0(context, false);
        this.c = ce0Var;
        ce0Var.setStyle(11);
        ce0Var.setAvatarsTextSize(pm.M(22.0f));
        addView(ce0Var, f2i.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, f2i.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_reactions).mutate();
        fwe.x(this, mutate, eve.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        vf0 vf0Var = new vf0(context);
        this.e = vf0Var;
        addView(vf0Var, f2i.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        ce0Var.setAlpha(0.0f);
        setBackground(eve.L0(false));
    }

    public final void a() {
        int i = this.f;
        rd7 w1 = rd7.w1(i);
        cbe cbeVar = new cbe();
        n57 n57Var = this.s;
        cbeVar.peer = w1.n1(n57.E0(n57Var.k));
        cbeVar.id = n57Var.j1();
        cbeVar.limit = 3;
        cbeVar.reaction = null;
        cbeVar.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(cbeVar, new df5(this, (byte) 22), 64);
    }

    public List<m49> getSeenUsers() {
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.f;
        rd7 w1 = rd7.w1(i);
        n57 n57Var = this.s;
        jlb O0 = w1.O0(Long.valueOf(n57Var.y0()));
        nlb P0 = w1.P0(n57Var.y0());
        if (O0 == null || !n57Var.c4() || !n57Var.D4() || n57Var.m3() || n57Var.B4() || n57Var.A4() || n57Var.k.media_unread || n57Var.T4() || ConnectionsManager.getInstance(i).getCurrentTime() - n57Var.k.date >= 604800 || ((!lc2.n0(O0) && lc2.T(O0)) || P0 == null || P0.participants_count > rd7.w1(i).r4.f1.f() || (n57Var.k.action instanceof x9c))) {
            a();
            return;
        }
        dbe dbeVar = new dbe();
        dbeVar.msg_id = n57Var.j1();
        dbeVar.peer = rd7.w1(i).n1(n57.E0(n57Var.k));
        ylc ylcVar = n57Var.k.from_id;
        ConnectionsManager.getInstance(i).sendRequest(dbeVar, new r97((Object) this, ylcVar != null ? ylcVar.user_id : 0L, (Object) O0, (byte) 14), 64);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.w;
        if (i3 > 0) {
            i = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
        }
        fl4 fl4Var = this.a;
        if (fl4Var.getVisibility() != 0) {
            super.onMeasure(i, i2);
            return;
        }
        this.h = true;
        fl4Var.setVisibility(8);
        super.onMeasure(i, i2);
        fl4Var.getLayoutParams().width = getMeasuredWidth();
        fl4Var.setVisibility(0);
        this.h = false;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setSeenCallback(dt2 dt2Var) {
        this.x = dt2Var;
    }
}
