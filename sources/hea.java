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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hea extends LinearLayout implements tqb {
    public final wqb a;
    public final rc0 b;
    public final df0 c;
    public final yoa d;
    public final TextView e;
    public final ImageView f;
    public final um h;
    public final um n;
    public int r;

    public hea(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        setOrientation(0);
        this.b = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(14.0f));
        yoa yoaVar = new yoa(context);
        this.d = yoaVar;
        yoaVar.setTextSize(15);
        yoaVar.setTypeface(hm.o());
        asb.W(yoaVar, brb.G6, wqbVar);
        this.h = new um(hm.L(24.0f), 7, yoaVar, false);
        this.n = new um(hm.L(24.0f), 7, yoaVar, false);
        yoaVar.addOnAttachStateChangeListener(new xd(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(hm.L(6.66f), 0, hm.L(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        asb.X(textView, brb.Ji, wqbVar);
        int L = hm.L(10.0f);
        int i = brb.Fi;
        ShapeDrawable b0 = brb.b0(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        textView.setBackground(b0);
        asb.j(textView, b0, M, null, wqbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.m6, wqbVar, PorterDuff.Mode.SRC_IN);
        if (!nd6.a0) {
            yoaVar.setGravity(19);
            addView(df0Var, dve.t(28, 28, 19, 18, 0, 18, 0));
            addView(yoaVar, dve.q(0, -1, 1.0f, op7.D1, 0, 0, 18, 0));
            addView(textView, dve.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, dve.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        yoaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, dve.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, dve.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(yoaVar, dve.q(0, -1, 1.0f, op7.D1, 18, 0, 0, 0));
        addView(df0Var, dve.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.qi));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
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
        TLRPC.User f = aec.h(i).f();
        rc0 rc0Var = this.b;
        rc0Var.q(f);
        df0 df0Var = this.c;
        df0Var.getImageReceiver().d = i;
        df0Var.g(f, rc0Var);
        String r = nec.r(f);
        yoa yoaVar = this.d;
        yoaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        um umVar = this.h;
        umVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        um umVar2 = this.n;
        umVar2.y = valueOf2;
        int i3 = brb.qi;
        wqb wqbVar = this.a;
        umVar.k(Integer.valueOf(brb.v0(i3, wqbVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                umVar.j(j, false);
                i2 = nec.i(f);
                umVar2.k(Integer.valueOf(brb.v0(i3, wqbVar)));
                if (i2 == null) {
                    umVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    umVar2.g(null, false);
                } else {
                    umVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (umVar.d()) {
                    umVar = null;
                }
                yoaVar.setLeftDrawable(umVar);
                if (umVar2.d()) {
                    umVar2 = null;
                }
                yoaVar.i(umVar2);
                int i4 = nh7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(nd6.E(i4, ','));
            }
        }
        umVar.g(null, false);
        i2 = nec.i(f);
        umVar2.k(Integer.valueOf(brb.v0(i3, wqbVar)));
        if (i2 == null) {
        }
        if (umVar.d()) {
        }
        yoaVar.setLeftDrawable(umVar);
        if (umVar2.d()) {
        }
        yoaVar.i(umVar2);
        int i42 = nh7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(nd6.E(i42, ','));
    }

    @Override // tqb
    public final void updateColors() {
        int i = brb.G6;
        wqb wqbVar = this.a;
        int v0 = brb.v0(i, wqbVar);
        yoa yoaVar = this.d;
        yoaVar.setTextColor(v0);
        TextView textView = this.e;
        brb.A1(brb.v0(brb.Fi, wqbVar), textView.getBackground());
        textView.invalidate();
        int v02 = brb.v0(brb.m6, wqbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = brb.qi;
        this.n.k(Integer.valueOf(brb.v0(i3, wqbVar)));
        try {
            um umVar = this.h;
            if (umVar != null) {
                umVar.k(Integer.valueOf(brb.v0(i3, wqbVar)));
                yoaVar.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
