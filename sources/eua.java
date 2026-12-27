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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eua extends LinearLayout implements hrd {
    public final krd a;
    public final je0 b;
    public final vg0 c;
    public final i5b d;
    public final TextView e;
    public final ImageView f;
    public final nn h;
    public final nn n;
    public int r;

    public eua(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        setOrientation(0);
        this.b = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(14.0f));
        i5b i5bVar = new i5b(context);
        this.d = i5bVar;
        i5bVar.setTextSize(15);
        i5bVar.setTypeface(an.o());
        qsd.W(i5bVar, ord.A6, krdVar);
        this.h = new nn(an.M(24.0f), 7, i5bVar, false);
        this.n = new nn(an.M(24.0f), 7, i5bVar, false);
        i5bVar.addOnAttachStateChangeListener(new ke(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(an.M(6.66f), 0, an.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        qsd.X(textView, ord.Bi, krdVar);
        int M = an.M(10.0f);
        int i = ord.xi;
        ShapeDrawable Z = ord.Z(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        textView.setBackground(Z);
        qsd.j(textView, Z, M2, null, krdVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(imageView, ord.g6, krdVar, PorterDuff.Mode.SRC_IN);
        if (!qo6.a0) {
            i5bVar.setGravity(19);
            addView(vg0Var, tzg.t(28, 28, 19, 18, 0, 18, 0));
            addView(i5bVar, tzg.q(0, -1, 1.0f, e38.D1, 0, 0, 18, 0));
            addView(textView, tzg.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, tzg.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        i5bVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, tzg.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, tzg.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(i5bVar, tzg.q(0, -1, 1.0f, e38.D1, 18, 0, 0, 0));
        addView(vg0Var, tzg.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.ii));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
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
        TLRPC.User f = mfe.h(i).f();
        je0 je0Var = this.b;
        je0Var.q(f);
        vg0 vg0Var = this.c;
        vg0Var.getImageReceiver().d = i;
        vg0Var.g(f, je0Var);
        String r = zfe.r(f);
        i5b i5bVar = this.d;
        i5bVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        nn nnVar = this.h;
        nnVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        nn nnVar2 = this.n;
        nnVar2.y = valueOf2;
        int i3 = ord.ii;
        krd krdVar = this.a;
        nnVar.k(Integer.valueOf(ord.u0(i3, krdVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                nnVar.j(j, false);
                i2 = zfe.i(f);
                nnVar2.k(Integer.valueOf(ord.u0(i3, krdVar)));
                if (i2 == null) {
                    nnVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    nnVar2.g(null, false);
                } else {
                    nnVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (nnVar.d()) {
                    nnVar = null;
                }
                i5bVar.setLeftDrawable(nnVar);
                if (nnVar2.d()) {
                    nnVar2 = null;
                }
                i5bVar.i(nnVar2);
                int i4 = at7.b0(i).O;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(qo6.E(i4, ','));
            }
        }
        nnVar.g(null, false);
        i2 = zfe.i(f);
        nnVar2.k(Integer.valueOf(ord.u0(i3, krdVar)));
        if (i2 == null) {
        }
        if (nnVar.d()) {
        }
        i5bVar.setLeftDrawable(nnVar);
        if (nnVar2.d()) {
        }
        i5bVar.i(nnVar2);
        int i42 = at7.b0(i).O;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(qo6.E(i42, ','));
    }

    @Override // hrd
    public final void updateColors() {
        int i = ord.A6;
        krd krdVar = this.a;
        int u0 = ord.u0(i, krdVar);
        i5b i5bVar = this.d;
        i5bVar.setTextColor(u0);
        TextView textView = this.e;
        ord.B1(ord.u0(ord.xi, krdVar), textView.getBackground());
        textView.invalidate();
        int u02 = ord.u0(ord.g6, krdVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = ord.ii;
        this.n.k(Integer.valueOf(ord.u0(i3, krdVar)));
        try {
            nn nnVar = this.h;
            if (nnVar != null) {
                nnVar.k(Integer.valueOf(ord.u0(i3, krdVar)));
                i5bVar.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
