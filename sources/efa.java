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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class efa extends LinearLayout implements tue {
    public final wue a;
    public final nd0 b;
    public final wf0 c;
    public final kpa d;
    public final TextView e;
    public final ImageView f;
    public final cn h;
    public final cn n;
    public int r;

    public efa(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        setOrientation(0);
        this.b = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(14.0f));
        kpa kpaVar = new kpa(context);
        this.d = kpaVar;
        kpaVar.setTextSize(15);
        kpaVar.setTypeface(pm.o());
        bwe.W(kpaVar, ave.A6, wueVar);
        this.h = new cn(pm.M(24.0f), 7, kpaVar, false);
        this.n = new cn(pm.M(24.0f), 7, kpaVar, false);
        kpaVar.addOnAttachStateChangeListener(new ie(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(pm.M(6.66f), 0, pm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        bwe.X(textView, ave.Bi, wueVar);
        int M = pm.M(10.0f);
        int i = ave.xi;
        ShapeDrawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        textView.setBackground(Z);
        bwe.j(textView, Z, M2, null, wueVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.g6, wueVar, PorterDuff.Mode.SRC_IN);
        if (!rf6.a0) {
            kpaVar.setGravity(19);
            addView(wf0Var, g2i.t(28, 28, 19, 18, 0, 18, 0));
            addView(kpaVar, g2i.q(0, -1, 1.0f, ws7.D1, 0, 0, 18, 0));
            addView(textView, g2i.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, g2i.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        kpaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, g2i.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, g2i.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(kpaVar, g2i.q(0, -1, 1.0f, ws7.D1, 18, 0, 0, 0));
        addView(wf0Var, g2i.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.ii));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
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
        s8d f = zhf.h(i).f();
        nd0 nd0Var = this.b;
        nd0Var.p(f);
        wf0 wf0Var = this.c;
        wf0Var.getImageReceiver().d = i;
        wf0Var.g(f, nd0Var);
        String r = iif.r(f);
        kpa kpaVar = this.d;
        kpaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        cn cnVar = this.h;
        cnVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        cn cnVar2 = this.n;
        cnVar2.y = valueOf2;
        int i3 = ave.ii;
        wue wueVar = this.a;
        cnVar.k(Integer.valueOf(ave.u0(i3, wueVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                cnVar.j(j, false);
                i2 = iif.i(f);
                cnVar2.k(Integer.valueOf(ave.u0(i3, wueVar)));
                if (i2 == null) {
                    cnVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    cnVar2.g(null, false);
                } else {
                    cnVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (cnVar.d()) {
                    cnVar = null;
                }
                kpaVar.setLeftDrawable(cnVar);
                if (cnVar2.d()) {
                    cnVar2 = null;
                }
                kpaVar.i(cnVar2);
                int i4 = wi7.c0(i).O;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(rf6.E(i4, ','));
            }
        }
        cnVar.g(null, false);
        i2 = iif.i(f);
        cnVar2.k(Integer.valueOf(ave.u0(i3, wueVar)));
        if (i2 == null) {
        }
        if (cnVar.d()) {
        }
        kpaVar.setLeftDrawable(cnVar);
        if (cnVar2.d()) {
        }
        kpaVar.i(cnVar2);
        int i42 = wi7.c0(i).O;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(rf6.E(i42, ','));
    }

    @Override // tue
    public final void updateColors() {
        int i = ave.A6;
        wue wueVar = this.a;
        int u0 = ave.u0(i, wueVar);
        kpa kpaVar = this.d;
        kpaVar.setTextColor(u0);
        TextView textView = this.e;
        ave.B1(ave.u0(ave.xi, wueVar), textView.getBackground());
        textView.invalidate();
        int u02 = ave.u0(ave.g6, wueVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = ave.ii;
        this.n.k(Integer.valueOf(ave.u0(i3, wueVar)));
        try {
            cn cnVar = this.h;
            if (cnVar != null) {
                cnVar.k(Integer.valueOf(ave.u0(i3, wueVar)));
                kpaVar.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
