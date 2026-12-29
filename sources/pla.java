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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pla extends LinearLayout implements rle {
    public final ule a;
    public final sd0 b;
    public final cg0 c;
    public final bwa d;
    public final TextView e;
    public final ImageView f;
    public final an h;
    public final an n;
    public int r;

    public pla(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        setOrientation(0);
        this.b = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(14.0f));
        bwa bwaVar = new bwa(context);
        this.d = bwaVar;
        bwaVar.setTextSize(15);
        bwaVar.setTypeface(nm.o());
        ane.W(bwaVar, yle.A6, uleVar);
        this.h = new an(nm.M(24.0f), 7, bwaVar, false);
        this.n = new an(nm.M(24.0f), 7, bwaVar, false);
        bwaVar.addOnAttachStateChangeListener(new ge(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(nm.M(6.66f), 0, nm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        ane.X(textView, yle.Bi, uleVar);
        int M = nm.M(10.0f);
        int i = yle.xi;
        ShapeDrawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        textView.setBackground(Z);
        ane.j(textView, Z, M2, null, uleVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(imageView, yle.g6, uleVar, PorterDuff.Mode.SRC_IN);
        if (!fj6.a0) {
            bwaVar.setGravity(19);
            addView(cg0Var, euh.t(28, 28, 19, 18, 0, 18, 0));
            addView(bwaVar, euh.q(0, -1, 1.0f, ex7.D1, 0, 0, 18, 0));
            addView(textView, euh.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, euh.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        bwaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, euh.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, euh.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(bwaVar, euh.q(0, -1, 1.0f, ex7.D1, 18, 0, 0, 0));
        addView(cg0Var, euh.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.ii));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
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
        Long h;
        k2d f = t9f.h(i).f();
        sd0 sd0Var = this.b;
        sd0Var.p(f);
        cg0 cg0Var = this.c;
        cg0Var.getImageReceiver().d = i;
        cg0Var.g(f, sd0Var);
        String r = faf.r(f);
        bwa bwaVar = this.d;
        bwaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        an anVar = this.h;
        anVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        an anVar2 = this.n;
        anVar2.y = valueOf2;
        int i2 = yle.ii;
        ule uleVar = this.a;
        anVar.k(Integer.valueOf(yle.u0(i2, uleVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                anVar.j(j, false);
                h = faf.h(f);
                anVar2.k(Integer.valueOf(yle.u0(i2, uleVar)));
                if (h == null) {
                    anVar2.j(h.longValue(), false);
                } else if (f == null || !f.premium) {
                    anVar2.g(null, false);
                } else {
                    anVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (anVar.d()) {
                    anVar = null;
                }
                bwaVar.setLeftDrawable(anVar);
                if (anVar2.d()) {
                    anVar2 = null;
                }
                bwaVar.i(anVar2);
                int i3 = cn7.c0(i).O;
                int i4 = i3 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i4);
                textView.setText(fj6.E(i3, ','));
            }
        }
        anVar.g(null, false);
        h = faf.h(f);
        anVar2.k(Integer.valueOf(yle.u0(i2, uleVar)));
        if (h == null) {
        }
        if (anVar.d()) {
        }
        bwaVar.setLeftDrawable(anVar);
        if (anVar2.d()) {
        }
        bwaVar.i(anVar2);
        int i32 = cn7.c0(i).O;
        if (i32 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i4);
        textView2.setText(fj6.E(i32, ','));
    }

    @Override // rle
    public final void updateColors() {
        int i = yle.A6;
        ule uleVar = this.a;
        int u0 = yle.u0(i, uleVar);
        bwa bwaVar = this.d;
        bwaVar.setTextColor(u0);
        TextView textView = this.e;
        yle.B1(yle.u0(yle.xi, uleVar), textView.getBackground());
        textView.invalidate();
        int u02 = yle.u0(yle.g6, uleVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = yle.ii;
        this.n.k(Integer.valueOf(yle.u0(i3, uleVar)));
        try {
            an anVar = this.h;
            if (anVar != null) {
                anVar.k(Integer.valueOf(yle.u0(i3, uleVar)));
                bwaVar.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
