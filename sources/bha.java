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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class bha extends LinearLayout implements ptb {
    public final stb a;
    public final pc0 b;
    public final bf0 c;
    public final ura d;
    public final TextView e;
    public final ImageView f;
    public final cm h;
    public final cm n;
    public int r;

    public bha(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        setOrientation(0);
        this.b = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(14.0f));
        ura uraVar = new ura(context);
        this.d = uraVar;
        uraVar.setTextSize(15);
        uraVar.setTypeface(pl.o());
        uub.W(uraVar, wtb.G6, stbVar);
        this.h = new cm(pl.M(24.0f), 7, uraVar, false);
        this.n = new cm(pl.M(24.0f), 7, uraVar, false);
        uraVar.addOnAttachStateChangeListener(new fd(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(pl.M(6.66f), 0, pl.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        uub.X(textView, wtb.Ji, stbVar);
        int M = pl.M(10.0f);
        int i = wtb.Fi;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i, stbVar));
        qub M2 = uub.M(i);
        textView.setBackground(b0);
        uub.j(textView, b0, M2, null, stbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.m6, stbVar, PorterDuff.Mode.SRC_IN);
        if (!qf6.a0) {
            uraVar.setGravity(19);
            addView(bf0Var, sye.t(28, 28, 19, 18, 0, 18, 0));
            addView(uraVar, sye.q(0, -1, 1.0f, es7.D1, 0, 0, 18, 0));
            addView(textView, sye.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, sye.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        uraVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, sye.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, sye.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(uraVar, sye.q(0, -1, 1.0f, es7.D1, 18, 0, 0, 0));
        addView(bf0Var, sye.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.qi));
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
        TLRPC.User f = ygc.h(i).f();
        pc0 pc0Var = this.b;
        pc0Var.q(f);
        bf0 bf0Var = this.c;
        bf0Var.getImageReceiver().d = i;
        bf0Var.g(f, pc0Var);
        String r = mhc.r(f);
        ura uraVar = this.d;
        uraVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        cm cmVar = this.h;
        cmVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        cm cmVar2 = this.n;
        cmVar2.y = valueOf2;
        int i3 = wtb.qi;
        stb stbVar = this.a;
        cmVar.k(Integer.valueOf(wtb.v0(i3, stbVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                cmVar.j(j, false);
                i2 = mhc.i(f);
                cmVar2.k(Integer.valueOf(wtb.v0(i3, stbVar)));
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
                uraVar.setLeftDrawable(cmVar);
                if (cmVar2.d()) {
                    cmVar2 = null;
                }
                uraVar.i(cmVar2);
                int i4 = pj7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(qf6.E(i4, ','));
            }
        }
        cmVar.g(null, false);
        i2 = mhc.i(f);
        cmVar2.k(Integer.valueOf(wtb.v0(i3, stbVar)));
        if (i2 == null) {
        }
        if (cmVar.d()) {
        }
        uraVar.setLeftDrawable(cmVar);
        if (cmVar2.d()) {
        }
        uraVar.i(cmVar2);
        int i42 = pj7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(qf6.E(i42, ','));
    }

    @Override // ptb
    public final void updateColors() {
        int i = wtb.G6;
        stb stbVar = this.a;
        int v0 = wtb.v0(i, stbVar);
        ura uraVar = this.d;
        uraVar.setTextColor(v0);
        TextView textView = this.e;
        wtb.A1(wtb.v0(wtb.Fi, stbVar), textView.getBackground());
        textView.invalidate();
        int v02 = wtb.v0(wtb.m6, stbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = wtb.qi;
        this.n.k(Integer.valueOf(wtb.v0(i3, stbVar)));
        try {
            cm cmVar = this.h;
            if (cmVar != null) {
                cmVar.k(Integer.valueOf(wtb.v0(i3, stbVar)));
                uraVar.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
