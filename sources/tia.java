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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tia extends LinearLayout implements kvb {
    public final nvb a;
    public final uc0 b;
    public final gf0 c;
    public final tta d;
    public final TextView e;
    public final ImageView f;
    public final hm h;
    public final hm n;
    public int r;

    public tia(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        setOrientation(0);
        this.b = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(14.0f));
        tta ttaVar = new tta(context);
        this.d = ttaVar;
        ttaVar.setTextSize(15);
        ttaVar.setTypeface(ul.o());
        qwb.W(ttaVar, svb.G6, nvbVar);
        this.h = new hm(ul.M(24.0f), 7, ttaVar, false);
        this.n = new hm(ul.M(24.0f), 7, ttaVar, false);
        ttaVar.addOnAttachStateChangeListener(new jd(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(ul.M(6.66f), 0, ul.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        qwb.X(textView, svb.Hi, nvbVar);
        int M = ul.M(10.0f);
        int i = svb.Di;
        ShapeDrawable b0 = svb.b0(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        textView.setBackground(b0);
        qwb.j(textView, b0, M2, null, nvbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(imageView, svb.m6, nvbVar, PorterDuff.Mode.SRC_IN);
        if (!fg6.a0) {
            ttaVar.setGravity(19);
            addView(gf0Var, n0f.t(28, 28, 19, 18, 0, 18, 0));
            addView(ttaVar, n0f.q(0, -1, 1.0f, yt7.D1, 0, 0, 18, 0));
            addView(textView, n0f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, n0f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        ttaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, n0f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, n0f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(ttaVar, n0f.q(0, -1, 1.0f, yt7.D1, 18, 0, 0, 0));
        addView(gf0Var, n0f.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.oi));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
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
        TLRPC.User f = uic.h(i).f();
        uc0 uc0Var = this.b;
        uc0Var.q(f);
        gf0 gf0Var = this.c;
        gf0Var.getImageReceiver().d = i;
        gf0Var.g(f, uc0Var);
        String r = ijc.r(f);
        tta ttaVar = this.d;
        ttaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        hm hmVar = this.h;
        hmVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        hm hmVar2 = this.n;
        hmVar2.y = valueOf2;
        int i3 = svb.oi;
        nvb nvbVar = this.a;
        hmVar.k(Integer.valueOf(svb.w0(i3, nvbVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                hmVar.j(j, false);
                i2 = ijc.i(f);
                hmVar2.k(Integer.valueOf(svb.w0(i3, nvbVar)));
                if (i2 == null) {
                    hmVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    hmVar2.g(null, false);
                } else {
                    hmVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (hmVar.d()) {
                    hmVar = null;
                }
                ttaVar.setLeftDrawable(hmVar);
                if (hmVar2.d()) {
                    hmVar2 = null;
                }
                ttaVar.i(hmVar2);
                int i4 = gk7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(fg6.E(i4, ','));
            }
        }
        hmVar.g(null, false);
        i2 = ijc.i(f);
        hmVar2.k(Integer.valueOf(svb.w0(i3, nvbVar)));
        if (i2 == null) {
        }
        if (hmVar.d()) {
        }
        ttaVar.setLeftDrawable(hmVar);
        if (hmVar2.d()) {
        }
        ttaVar.i(hmVar2);
        int i42 = gk7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(fg6.E(i42, ','));
    }

    @Override // kvb
    public final void updateColors() {
        int i = svb.G6;
        nvb nvbVar = this.a;
        int w0 = svb.w0(i, nvbVar);
        tta ttaVar = this.d;
        ttaVar.setTextColor(w0);
        TextView textView = this.e;
        svb.C1(svb.w0(svb.Di, nvbVar), textView.getBackground());
        textView.invalidate();
        int w02 = svb.w0(svb.m6, nvbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (w02 != i2 || imageView.getColorFilter() == null) {
            this.r = w02;
            imageView.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = svb.oi;
        this.n.k(Integer.valueOf(svb.w0(i3, nvbVar)));
        try {
            hm hmVar = this.h;
            if (hmVar != null) {
                hmVar.k(Integer.valueOf(svb.w0(i3, nvbVar)));
                ttaVar.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
