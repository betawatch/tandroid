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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class iia extends LinearLayout implements evb {
    public final hvb a;
    public final pc0 b;
    public final bf0 c;
    public final gta d;
    public final TextView e;
    public final ImageView f;
    public final cm h;
    public final cm n;
    public int r;

    public iia(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        setOrientation(0);
        this.b = new pc0((hvb) null);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(14.0f));
        gta gtaVar = new gta(context);
        this.d = gtaVar;
        gtaVar.setTextSize(15);
        gtaVar.setTypeface(pl.o());
        jwb.W(gtaVar, lvb.G6, hvbVar);
        this.h = new cm(pl.M(24.0f), 7, gtaVar, false);
        this.n = new cm(pl.M(24.0f), 7, gtaVar, false);
        gtaVar.addOnAttachStateChangeListener(new fd(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(pl.M(6.66f), 0, pl.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        jwb.X(textView, lvb.Ji, hvbVar);
        int M = pl.M(10.0f);
        int i = lvb.Fi;
        ShapeDrawable b0 = lvb.b0(M, lvb.v0(i, hvbVar));
        fwb M2 = jwb.M(i);
        textView.setBackground(b0);
        jwb.j(textView, b0, M2, null, hvbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jwb.s(imageView, lvb.m6, hvbVar, PorterDuff.Mode.SRC_IN);
        if (!ag6.a0) {
            gtaVar.setGravity(19);
            addView(bf0Var, j0f.t(28, 28, 19, 18, 0, 18, 0));
            addView(gtaVar, j0f.q(0, -1, 1.0f, rt7.D1, 0, 0, 18, 0));
            addView(textView, j0f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, j0f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        gtaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, j0f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, j0f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(gtaVar, j0f.q(0, -1, 1.0f, rt7.D1, 18, 0, 0, 0));
        addView(bf0Var, j0f.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.qi));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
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
        TLRPC.User f = nic.h(i).f();
        pc0 pc0Var = this.b;
        pc0Var.q(f);
        bf0 bf0Var = this.c;
        bf0Var.getImageReceiver().d = i;
        bf0Var.g(f, pc0Var);
        String r = bjc.r(f);
        gta gtaVar = this.d;
        gtaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        cm cmVar = this.h;
        cmVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        cm cmVar2 = this.n;
        cmVar2.y = valueOf2;
        int i3 = lvb.qi;
        hvb hvbVar = this.a;
        cmVar.k(Integer.valueOf(lvb.v0(i3, hvbVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                cmVar.j(j, false);
                i2 = bjc.i(f);
                cmVar2.k(Integer.valueOf(lvb.v0(i3, hvbVar)));
                if (i2 == null) {
                    cmVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    cmVar2.g(null, false);
                } else {
                    cmVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (cmVar.d()) {
                    cmVar = null;
                }
                gtaVar.setLeftDrawable(cmVar);
                if (cmVar2.d()) {
                    cmVar2 = null;
                }
                gtaVar.i(cmVar2);
                int i4 = ak7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(ag6.E(i4, ','));
            }
        }
        cmVar.g(null, false);
        i2 = bjc.i(f);
        cmVar2.k(Integer.valueOf(lvb.v0(i3, hvbVar)));
        if (i2 == null) {
        }
        if (cmVar.d()) {
        }
        gtaVar.setLeftDrawable(cmVar);
        if (cmVar2.d()) {
        }
        gtaVar.i(cmVar2);
        int i42 = ak7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(ag6.E(i42, ','));
    }

    @Override // evb
    public final void updateColors() {
        int i = lvb.G6;
        hvb hvbVar = this.a;
        int v0 = lvb.v0(i, hvbVar);
        gta gtaVar = this.d;
        gtaVar.setTextColor(v0);
        TextView textView = this.e;
        lvb.A1(lvb.v0(lvb.Fi, hvbVar), textView.getBackground());
        textView.invalidate();
        int v02 = lvb.v0(lvb.m6, hvbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = lvb.qi;
        this.n.k(Integer.valueOf(lvb.v0(i3, hvbVar)));
        try {
            cm cmVar = this.h;
            if (cmVar != null) {
                cmVar.k(Integer.valueOf(lvb.v0(i3, hvbVar)));
                gtaVar.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
