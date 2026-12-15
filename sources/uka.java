// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uka extends LinearLayout implements vxb {
    public final yxb a;
    public final ad0 b;
    public final mf0 c;
    public final vva d;
    public final TextView e;
    public final ImageView f;
    public final om h;
    public final om n;
    public int r;

    public uka(Context context, yxb yxbVar) {
        super(context);
        this.a = yxbVar;
        setOrientation(0);
        this.b = new ad0((yxb) null);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        vva vvaVar = new vva(context);
        this.d = vvaVar;
        vvaVar.setTextSize(15);
        vvaVar.setTypeface(bm.o());
        ezb.W(vvaVar, cyb.A6, yxbVar);
        this.h = new om(bm.M(24.0f), 7, vvaVar, false);
        this.n = new om(bm.M(24.0f), 7, vvaVar, false);
        vvaVar.addOnAttachStateChangeListener(new id(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        ezb.X(textView, cyb.Bi, yxbVar);
        int M = bm.M(10.0f);
        int i = cyb.xi;
        ShapeDrawable Y = cyb.Y(M, cyb.u0(i, yxbVar));
        azb M2 = ezb.M(i);
        textView.setBackground(Y);
        ezb.j(textView, Y, M2, null, yxbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ezb.s(imageView, cyb.g6, yxbVar, PorterDuff.Mode.SRC_IN);
        if (!hi6.a0) {
            vvaVar.setGravity(19);
            addView(mf0Var, h3f.t(28, 28, 19, 18, 0, 18, 0));
            addView(vvaVar, h3f.q(0, -1, 1.0f, rv7.D1, 0, 0, 18, 0));
            addView(textView, h3f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, h3f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        vvaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, h3f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, h3f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(vvaVar, h3f.q(0, -1, 1.0f, rv7.D1, 18, 0, 0, 0));
        addView(mf0Var, h3f.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.ii));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void set(int i) {
        Long i2;
        TLRPC.User f = dlc.h(i).f();
        ad0 ad0Var = this.b;
        ad0Var.q(f);
        mf0 mf0Var = this.c;
        mf0Var.getImageReceiver().d = i;
        mf0Var.g(f, ad0Var);
        String r = rlc.r(f);
        vva vvaVar = this.d;
        vvaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        om omVar = this.h;
        omVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        om omVar2 = this.n;
        omVar2.y = valueOf2;
        int i3 = cyb.ii;
        yxb yxbVar = this.a;
        omVar.k(Integer.valueOf(cyb.u0(i3, yxbVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                omVar.j(j, false);
                i2 = rlc.i(f);
                omVar2.k(Integer.valueOf(cyb.u0(i3, yxbVar)));
                if (i2 == null) {
                    omVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    omVar2.g(null, false);
                } else {
                    omVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (omVar.d()) {
                    omVar = null;
                }
                vvaVar.setLeftDrawable(omVar);
                if (omVar2.d()) {
                    omVar2 = null;
                }
                vvaVar.i(omVar2);
                int i4 = zl7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(hi6.E(i4, ','));
            }
        }
        omVar.g(null, false);
        i2 = rlc.i(f);
        omVar2.k(Integer.valueOf(cyb.u0(i3, yxbVar)));
        if (i2 == null) {
        }
        if (omVar.d()) {
        }
        vvaVar.setLeftDrawable(omVar);
        if (omVar2.d()) {
        }
        vvaVar.i(omVar2);
        int i42 = zl7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(hi6.E(i42, ','));
    }

    @Override // vxb
    public final void updateColors() {
        int i = cyb.A6;
        yxb yxbVar = this.a;
        int u0 = cyb.u0(i, yxbVar);
        vva vvaVar = this.d;
        vvaVar.setTextColor(u0);
        TextView textView = this.e;
        cyb.A1(cyb.u0(cyb.xi, yxbVar), textView.getBackground());
        textView.invalidate();
        int u02 = cyb.u0(cyb.g6, yxbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = cyb.ii;
        this.n.k(Integer.valueOf(cyb.u0(i3, yxbVar)));
        try {
            om omVar = this.h;
            if (omVar != null) {
                omVar.k(Integer.valueOf(cyb.u0(i3, yxbVar)));
                vvaVar.invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
