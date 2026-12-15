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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rka extends LinearLayout implements oxb {
    public final rxb a;
    public final ad0 b;
    public final mf0 c;
    public final sva d;
    public final TextView e;
    public final ImageView f;
    public final om h;
    public final om n;
    public int r;

    public rka(Context context, rxb rxbVar) {
        super(context);
        this.a = rxbVar;
        setOrientation(0);
        this.b = new ad0((rxb) null);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        sva svaVar = new sva(context);
        this.d = svaVar;
        svaVar.setTextSize(15);
        svaVar.setTypeface(bm.o());
        xyb.W(svaVar, vxb.A6, rxbVar);
        this.h = new om(bm.M(24.0f), 7, svaVar, false);
        this.n = new om(bm.M(24.0f), 7, svaVar, false);
        svaVar.addOnAttachStateChangeListener(new id(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        xyb.X(textView, vxb.Bi, rxbVar);
        int M = bm.M(10.0f);
        int i = vxb.xi;
        ShapeDrawable Y = vxb.Y(M, vxb.u0(i, rxbVar));
        tyb M2 = xyb.M(i);
        textView.setBackground(Y);
        xyb.j(textView, Y, M2, null, rxbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        xyb.s(imageView, vxb.g6, rxbVar, PorterDuff.Mode.SRC_IN);
        if (!fi6.a0) {
            svaVar.setGravity(19);
            addView(mf0Var, x2f.t(28, 28, 19, 18, 0, 18, 0));
            addView(svaVar, x2f.q(0, -1, 1.0f, ov7.D1, 0, 0, 18, 0));
            addView(textView, x2f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, x2f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        svaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, x2f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, x2f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(svaVar, x2f.q(0, -1, 1.0f, ov7.D1, 18, 0, 0, 0));
        addView(mf0Var, x2f.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.ii));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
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
        TLRPC.User f = wkc.h(i).f();
        ad0 ad0Var = this.b;
        ad0Var.q(f);
        mf0 mf0Var = this.c;
        mf0Var.getImageReceiver().d = i;
        mf0Var.g(f, ad0Var);
        String r = klc.r(f);
        sva svaVar = this.d;
        svaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        om omVar = this.h;
        omVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        om omVar2 = this.n;
        omVar2.y = valueOf2;
        int i3 = vxb.ii;
        rxb rxbVar = this.a;
        omVar.k(Integer.valueOf(vxb.u0(i3, rxbVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                omVar.j(j, false);
                i2 = klc.i(f);
                omVar2.k(Integer.valueOf(vxb.u0(i3, rxbVar)));
                if (i2 == null) {
                    omVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    omVar2.g(null, false);
                } else {
                    omVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (omVar.d()) {
                    omVar = null;
                }
                svaVar.setLeftDrawable(omVar);
                if (omVar2.d()) {
                    omVar2 = null;
                }
                svaVar.i(omVar2);
                int i4 = wl7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(fi6.E(i4, ','));
            }
        }
        omVar.g(null, false);
        i2 = klc.i(f);
        omVar2.k(Integer.valueOf(vxb.u0(i3, rxbVar)));
        if (i2 == null) {
        }
        if (omVar.d()) {
        }
        svaVar.setLeftDrawable(omVar);
        if (omVar2.d()) {
        }
        svaVar.i(omVar2);
        int i42 = wl7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(fi6.E(i42, ','));
    }

    @Override // oxb
    public final void updateColors() {
        int i = vxb.A6;
        rxb rxbVar = this.a;
        int u0 = vxb.u0(i, rxbVar);
        sva svaVar = this.d;
        svaVar.setTextColor(u0);
        TextView textView = this.e;
        vxb.A1(vxb.u0(vxb.xi, rxbVar), textView.getBackground());
        textView.invalidate();
        int u02 = vxb.u0(vxb.g6, rxbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = vxb.ii;
        this.n.k(Integer.valueOf(vxb.u0(i3, rxbVar)));
        try {
            om omVar = this.h;
            if (omVar != null) {
                omVar.k(Integer.valueOf(vxb.u0(i3, rxbVar)));
                svaVar.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
