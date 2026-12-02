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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class bha extends LinearLayout implements ptb {
    public final stb a;
    public final oc0 b;
    public final af0 c;
    public final ura d;
    public final TextView e;
    public final ImageView f;
    public final bm h;
    public final bm n;
    public int r;

    public bha(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        setOrientation(0);
        this.b = new oc0((stb) null);
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(14.0f));
        ura uraVar = new ura(context);
        this.d = uraVar;
        uraVar.setTextSize(15);
        uraVar.setTypeface(ol.o());
        vub.W(uraVar, xtb.G6, stbVar);
        this.h = new bm(ol.M(24.0f), 7, uraVar, false);
        this.n = new bm(ol.M(24.0f), 7, uraVar, false);
        uraVar.addOnAttachStateChangeListener(new ed(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(ol.M(6.66f), 0, ol.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        vub.X(textView, xtb.Ji, stbVar);
        int M = ol.M(10.0f);
        int i = xtb.Fi;
        ShapeDrawable b0 = xtb.b0(M, xtb.v0(i, stbVar));
        rub M2 = vub.M(i);
        textView.setBackground(b0);
        vub.j(textView, b0, M2, null, stbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vub.s(imageView, xtb.m6, stbVar, PorterDuff.Mode.SRC_IN);
        if (!pf6.a0) {
            uraVar.setGravity(19);
            addView(af0Var, tye.t(28, 28, 19, 18, 0, 18, 0));
            addView(uraVar, tye.q(0, -1, 1.0f, es7.D1, 0, 0, 18, 0));
            addView(textView, tye.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, tye.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        uraVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, tye.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, tye.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(uraVar, tye.q(0, -1, 1.0f, es7.D1, 18, 0, 0, 0));
        addView(af0Var, tye.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.qi));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30));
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
        TLRPC.User f = ygc.h(i).f();
        oc0 oc0Var = this.b;
        oc0Var.q(f);
        af0 af0Var = this.c;
        af0Var.getImageReceiver().d = i;
        af0Var.g(f, oc0Var);
        String r = mhc.r(f);
        ura uraVar = this.d;
        uraVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        bm bmVar = this.h;
        bmVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        bm bmVar2 = this.n;
        bmVar2.y = valueOf2;
        int i3 = xtb.qi;
        stb stbVar = this.a;
        bmVar.k(Integer.valueOf(xtb.v0(i3, stbVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                bmVar.j(j, false);
                i2 = mhc.i(f);
                bmVar2.k(Integer.valueOf(xtb.v0(i3, stbVar)));
                if (i2 == null) {
                    bmVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    bmVar2.g(null, false);
                } else {
                    bmVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (bmVar.d()) {
                    bmVar = null;
                }
                uraVar.setLeftDrawable(bmVar);
                if (bmVar2.d()) {
                    bmVar2 = null;
                }
                uraVar.i(bmVar2);
                int i4 = pj7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(pf6.E(i4, ','));
            }
        }
        bmVar.g(null, false);
        i2 = mhc.i(f);
        bmVar2.k(Integer.valueOf(xtb.v0(i3, stbVar)));
        if (i2 == null) {
        }
        if (bmVar.d()) {
        }
        uraVar.setLeftDrawable(bmVar);
        if (bmVar2.d()) {
        }
        uraVar.i(bmVar2);
        int i42 = pj7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(pf6.E(i42, ','));
    }

    @Override // ptb
    public final void updateColors() {
        int i = xtb.G6;
        stb stbVar = this.a;
        int v0 = xtb.v0(i, stbVar);
        ura uraVar = this.d;
        uraVar.setTextColor(v0);
        TextView textView = this.e;
        xtb.A1(xtb.v0(xtb.Fi, stbVar), textView.getBackground());
        textView.invalidate();
        int v02 = xtb.v0(xtb.m6, stbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = xtb.qi;
        this.n.k(Integer.valueOf(xtb.v0(i3, stbVar)));
        try {
            bm bmVar = this.h;
            if (bmVar != null) {
                bmVar.k(Integer.valueOf(xtb.v0(i3, stbVar)));
                uraVar.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
