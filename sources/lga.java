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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lga extends LinearLayout implements vsb {
    public final ysb a;
    public final bc0 b;
    public final ne0 c;
    public final dra d;
    public final TextView e;
    public final ImageView f;
    public final tl h;
    public final tl n;
    public int r;

    public lga(Context context, ysb ysbVar) {
        super(context);
        this.a = ysbVar;
        setOrientation(0);
        this.b = new bc0((ysb) null);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(14.0f));
        dra draVar = new dra(context);
        this.d = draVar;
        draVar.setTextSize(15);
        draVar.setTypeface(gl.o());
        aub.W(draVar, ctb.G6, ysbVar);
        this.h = new tl(gl.M(24.0f), 7, draVar, false);
        this.n = new tl(gl.M(24.0f), 7, draVar, false);
        draVar.addOnAttachStateChangeListener(new wc(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(gl.M(6.66f), 0, gl.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        aub.X(textView, ctb.Ji, ysbVar);
        int M = gl.M(10.0f);
        int i = ctb.Fi;
        ShapeDrawable b0 = ctb.b0(M, ctb.v0(i, ysbVar));
        wtb M2 = aub.M(i);
        textView.setBackground(b0);
        aub.j(textView, b0, M2, null, ysbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        aub.s(imageView, ctb.m6, ysbVar, PorterDuff.Mode.SRC_IN);
        if (!ve6.a0) {
            draVar.setGravity(19);
            addView(ne0Var, uxe.t(28, 28, 19, 18, 0, 18, 0));
            addView(draVar, uxe.q(0, -1, 1.0f, nr7.D1, 0, 0, 18, 0));
            addView(textView, uxe.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, uxe.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        draVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, uxe.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, uxe.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(draVar, uxe.q(0, -1, 1.0f, nr7.D1, 18, 0, 0, 0));
        addView(ne0Var, uxe.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.qi));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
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
        TLRPC.User f = bgc.h(i).f();
        bc0 bc0Var = this.b;
        bc0Var.q(f);
        ne0 ne0Var = this.c;
        ne0Var.getImageReceiver().d = i;
        ne0Var.g(f, bc0Var);
        String r = ogc.r(f);
        dra draVar = this.d;
        draVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        tl tlVar = this.h;
        tlVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        tl tlVar2 = this.n;
        tlVar2.y = valueOf2;
        int i3 = ctb.qi;
        ysb ysbVar = this.a;
        tlVar.k(Integer.valueOf(ctb.v0(i3, ysbVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                tlVar.j(j, false);
                i2 = ogc.i(f);
                tlVar2.k(Integer.valueOf(ctb.v0(i3, ysbVar)));
                if (i2 == null) {
                    tlVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    tlVar2.g(null, false);
                } else {
                    tlVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (tlVar.d()) {
                    tlVar = null;
                }
                draVar.setLeftDrawable(tlVar);
                if (tlVar2.d()) {
                    tlVar2 = null;
                }
                draVar.i(tlVar2);
                int i4 = vi7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(ve6.E(i4, ','));
            }
        }
        tlVar.g(null, false);
        i2 = ogc.i(f);
        tlVar2.k(Integer.valueOf(ctb.v0(i3, ysbVar)));
        if (i2 == null) {
        }
        if (tlVar.d()) {
        }
        draVar.setLeftDrawable(tlVar);
        if (tlVar2.d()) {
        }
        draVar.i(tlVar2);
        int i42 = vi7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(ve6.E(i42, ','));
    }

    @Override // vsb
    public final void updateColors() {
        int i = ctb.G6;
        ysb ysbVar = this.a;
        int v0 = ctb.v0(i, ysbVar);
        dra draVar = this.d;
        draVar.setTextColor(v0);
        TextView textView = this.e;
        ctb.A1(ctb.v0(ctb.Fi, ysbVar), textView.getBackground());
        textView.invalidate();
        int v02 = ctb.v0(ctb.m6, ysbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = ctb.qi;
        this.n.k(Integer.valueOf(ctb.v0(i3, ysbVar)));
        try {
            tl tlVar = this.h;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(ctb.v0(i3, ysbVar)));
                draVar.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
