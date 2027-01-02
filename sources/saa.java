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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class saa extends LinearLayout implements xue {
    public final ave a;
    public final md0 b;
    public final vf0 c;
    public final nka d;
    public final TextView e;
    public final ImageView f;
    public final cn h;
    public final cn n;
    public int r;

    public saa(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        setOrientation(0);
        this.b = new md0((ave) null);
        vf0 vf0Var = new vf0(context);
        this.c = vf0Var;
        vf0Var.setRoundRadius(pm.M(14.0f));
        nka nkaVar = new nka(context);
        this.d = nkaVar;
        nkaVar.setTextSize(15);
        nkaVar.setTypeface(pm.o());
        fwe.W(nkaVar, eve.A6, aveVar);
        this.h = new cn(pm.M(24.0f), 7, nkaVar, false);
        this.n = new cn(pm.M(24.0f), 7, nkaVar, false);
        nkaVar.addOnAttachStateChangeListener(new ie(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(pm.M(6.66f), 0, pm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        fwe.X(textView, eve.Bi, aveVar);
        int M = pm.M(10.0f);
        int i = eve.xi;
        ShapeDrawable Z = eve.Z(M, eve.u0(i, aveVar));
        bwe M2 = fwe.M(i);
        textView.setBackground(Z);
        fwe.j(textView, Z, M2, null, aveVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        fwe.s(imageView, eve.g6, aveVar, PorterDuff.Mode.SRC_IN);
        if (!md6.a0) {
            nkaVar.setGravity(19);
            addView(vf0Var, f2i.t(28, 28, 19, 18, 0, 18, 0));
            addView(nkaVar, f2i.q(0, -1, 1.0f, jq7.D1, 0, 0, 18, 0));
            addView(textView, f2i.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, f2i.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        nkaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, f2i.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, f2i.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(nkaVar, f2i.q(0, -1, 1.0f, jq7.D1, 18, 0, 0, 0));
        addView(vf0Var, f2i.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.ii));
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
        w8d f = yhf.h(i).f();
        md0 md0Var = this.b;
        md0Var.p(f);
        vf0 vf0Var = this.c;
        vf0Var.getImageReceiver().d = i;
        vf0Var.h(f, md0Var);
        String r = hif.r(f);
        nka nkaVar = this.d;
        nkaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        cn cnVar = this.h;
        cnVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        cn cnVar2 = this.n;
        cnVar2.y = valueOf2;
        int i3 = eve.ii;
        ave aveVar = this.a;
        cnVar.k(Integer.valueOf(eve.u0(i3, aveVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                cnVar.j(j, false);
                i2 = hif.i(f);
                cnVar2.k(Integer.valueOf(eve.u0(i3, aveVar)));
                if (i2 == null) {
                    cnVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    cnVar2.i(null, false);
                } else {
                    cnVar2.i(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (cnVar.d()) {
                    cnVar = null;
                }
                nkaVar.setLeftDrawable(cnVar);
                if (cnVar2.d()) {
                    cnVar2 = null;
                }
                nkaVar.i(cnVar2);
                int i4 = hg7.c0(i).O;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(md6.E(i4, ','));
            }
        }
        cnVar.i(null, false);
        i2 = hif.i(f);
        cnVar2.k(Integer.valueOf(eve.u0(i3, aveVar)));
        if (i2 == null) {
        }
        if (cnVar.d()) {
        }
        nkaVar.setLeftDrawable(cnVar);
        if (cnVar2.d()) {
        }
        nkaVar.i(cnVar2);
        int i42 = hg7.c0(i).O;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(md6.E(i42, ','));
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.A6;
        ave aveVar = this.a;
        int u0 = eve.u0(i, aveVar);
        nka nkaVar = this.d;
        nkaVar.setTextColor(u0);
        TextView textView = this.e;
        eve.B1(eve.u0(eve.xi, aveVar), textView.getBackground());
        textView.invalidate();
        int u02 = eve.u0(eve.g6, aveVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = eve.ii;
        this.n.k(Integer.valueOf(eve.u0(i3, aveVar)));
        try {
            cn cnVar = this.h;
            if (cnVar != null) {
                cnVar.k(Integer.valueOf(eve.u0(i3, aveVar)));
                nkaVar.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
