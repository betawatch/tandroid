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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class aha extends LinearLayout implements otb {
    public final rtb a;
    public final oc0 b;
    public final af0 c;
    public final tra d;
    public final TextView e;
    public final ImageView f;
    public final bm h;
    public final bm n;
    public int r;

    public aha(Context context, rtb rtbVar) {
        super(context);
        this.a = rtbVar;
        setOrientation(0);
        this.b = new oc0((rtb) null);
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(14.0f));
        tra traVar = new tra(context);
        this.d = traVar;
        traVar.setTextSize(15);
        traVar.setTypeface(ol.o());
        uub.W(traVar, wtb.G6, rtbVar);
        this.h = new bm(ol.M(24.0f), 7, traVar, false);
        this.n = new bm(ol.M(24.0f), 7, traVar, false);
        traVar.addOnAttachStateChangeListener(new ed(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(ol.M(6.66f), 0, ol.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        uub.X(textView, wtb.Ji, rtbVar);
        int M = ol.M(10.0f);
        int i = wtb.Fi;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i, rtbVar));
        qub M2 = uub.M(i);
        textView.setBackground(b0);
        uub.j(textView, b0, M2, null, rtbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.m6, rtbVar, PorterDuff.Mode.SRC_IN);
        if (!of6.a0) {
            traVar.setGravity(19);
            addView(af0Var, sye.t(28, 28, 19, 18, 0, 18, 0));
            addView(traVar, sye.q(0, -1, 1.0f, ds7.D1, 0, 0, 18, 0));
            addView(textView, sye.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, sye.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        traVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, sye.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, sye.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(traVar, sye.q(0, -1, 1.0f, ds7.D1, 18, 0, 0, 0));
        addView(af0Var, sye.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.qi));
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
        TLRPC.User f = xgc.h(i).f();
        oc0 oc0Var = this.b;
        oc0Var.q(f);
        af0 af0Var = this.c;
        af0Var.getImageReceiver().d = i;
        af0Var.g(f, oc0Var);
        String r = lhc.r(f);
        tra traVar = this.d;
        traVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        bm bmVar = this.h;
        bmVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        bm bmVar2 = this.n;
        bmVar2.y = valueOf2;
        int i3 = wtb.qi;
        rtb rtbVar = this.a;
        bmVar.k(Integer.valueOf(wtb.v0(i3, rtbVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                bmVar.j(j, false);
                i2 = lhc.i(f);
                bmVar2.k(Integer.valueOf(wtb.v0(i3, rtbVar)));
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
                traVar.setLeftDrawable(bmVar);
                if (bmVar2.d()) {
                    bmVar2 = null;
                }
                traVar.i(bmVar2);
                int i4 = oj7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(of6.E(i4, ','));
            }
        }
        bmVar.g(null, false);
        i2 = lhc.i(f);
        bmVar2.k(Integer.valueOf(wtb.v0(i3, rtbVar)));
        if (i2 == null) {
        }
        if (bmVar.d()) {
        }
        traVar.setLeftDrawable(bmVar);
        if (bmVar2.d()) {
        }
        traVar.i(bmVar2);
        int i42 = oj7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(of6.E(i42, ','));
    }

    @Override // otb
    public final void updateColors() {
        int i = wtb.G6;
        rtb rtbVar = this.a;
        int v0 = wtb.v0(i, rtbVar);
        tra traVar = this.d;
        traVar.setTextColor(v0);
        TextView textView = this.e;
        wtb.A1(wtb.v0(wtb.Fi, rtbVar), textView.getBackground());
        textView.invalidate();
        int v02 = wtb.v0(wtb.m6, rtbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = wtb.qi;
        this.n.k(Integer.valueOf(wtb.v0(i3, rtbVar)));
        try {
            bm bmVar = this.h;
            if (bmVar != null) {
                bmVar.k(Integer.valueOf(wtb.v0(i3, rtbVar)));
                traVar.invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
