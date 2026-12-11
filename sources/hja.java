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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hja extends LinearLayout implements bwb {
    public final ewb a;
    public final zc0 b;
    public final lf0 c;
    public final kua d;
    public final TextView e;
    public final ImageView f;
    public final nm h;
    public final nm n;
    public int r;

    public hja(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        setOrientation(0);
        this.b = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(am.M(14.0f));
        kua kuaVar = new kua(context);
        this.d = kuaVar;
        kuaVar.setTextSize(15);
        kuaVar.setTypeface(am.o());
        hxb.W(kuaVar, jwb.G6, ewbVar);
        this.h = new nm(am.M(24.0f), 7, kuaVar, false);
        this.n = new nm(am.M(24.0f), 7, kuaVar, false);
        kuaVar.addOnAttachStateChangeListener(new hd(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(am.M(6.66f), 0, am.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        hxb.X(textView, jwb.Hi, ewbVar);
        int M = am.M(10.0f);
        int i = jwb.Di;
        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        textView.setBackground(b0);
        hxb.j(textView, b0, M2, null, ewbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(imageView, jwb.m6, ewbVar, PorterDuff.Mode.SRC_IN);
        if (!jh6.a0) {
            kuaVar.setGravity(19);
            addView(lf0Var, b1f.t(28, 28, 19, 18, 0, 18, 0));
            addView(kuaVar, b1f.q(0, -1, 1.0f, ru7.D1, 0, 0, 18, 0));
            addView(textView, b1f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, b1f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        kuaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, b1f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, b1f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(kuaVar, b1f.q(0, -1, 1.0f, ru7.D1, 18, 0, 0, 0));
        addView(lf0Var, b1f.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.oi));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30));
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
        TLRPC.User f = djc.h(i).f();
        zc0 zc0Var = this.b;
        zc0Var.q(f);
        lf0 lf0Var = this.c;
        lf0Var.getImageReceiver().d = i;
        lf0Var.g(f, zc0Var);
        String r = rjc.r(f);
        kua kuaVar = this.d;
        kuaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        nm nmVar = this.h;
        nmVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        nm nmVar2 = this.n;
        nmVar2.y = valueOf2;
        int i3 = jwb.oi;
        ewb ewbVar = this.a;
        nmVar.k(Integer.valueOf(jwb.w0(i3, ewbVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                nmVar.j(j, false);
                i2 = rjc.i(f);
                nmVar2.k(Integer.valueOf(jwb.w0(i3, ewbVar)));
                if (i2 == null) {
                    nmVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    nmVar2.g(null, false);
                } else {
                    nmVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (nmVar.d()) {
                    nmVar = null;
                }
                kuaVar.setLeftDrawable(nmVar);
                if (nmVar2.d()) {
                    nmVar2 = null;
                }
                kuaVar.i(nmVar2);
                int i4 = zk7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(jh6.E(i4, ','));
            }
        }
        nmVar.g(null, false);
        i2 = rjc.i(f);
        nmVar2.k(Integer.valueOf(jwb.w0(i3, ewbVar)));
        if (i2 == null) {
        }
        if (nmVar.d()) {
        }
        kuaVar.setLeftDrawable(nmVar);
        if (nmVar2.d()) {
        }
        kuaVar.i(nmVar2);
        int i42 = zk7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(jh6.E(i42, ','));
    }

    @Override // bwb
    public final void updateColors() {
        int i = jwb.G6;
        ewb ewbVar = this.a;
        int w0 = jwb.w0(i, ewbVar);
        kua kuaVar = this.d;
        kuaVar.setTextColor(w0);
        TextView textView = this.e;
        jwb.C1(jwb.w0(jwb.Di, ewbVar), textView.getBackground());
        textView.invalidate();
        int w02 = jwb.w0(jwb.m6, ewbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (w02 != i2 || imageView.getColorFilter() == null) {
            this.r = w02;
            imageView.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = jwb.oi;
        this.n.k(Integer.valueOf(jwb.w0(i3, ewbVar)));
        try {
            nm nmVar = this.h;
            if (nmVar != null) {
                nmVar.k(Integer.valueOf(jwb.w0(i3, ewbVar)));
                kuaVar.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
