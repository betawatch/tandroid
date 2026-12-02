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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class mga extends LinearLayout implements xsb {
    public final atb a;
    public final bc0 b;
    public final ne0 c;
    public final era d;
    public final TextView e;
    public final ImageView f;
    public final tl h;
    public final tl n;
    public int r;

    public mga(Context context, atb atbVar) {
        super(context);
        this.a = atbVar;
        setOrientation(0);
        this.b = new bc0((atb) null);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(14.0f));
        era eraVar = new era(context);
        this.d = eraVar;
        eraVar.setTextSize(15);
        eraVar.setTypeface(gl.o());
        cub.W(eraVar, etb.G6, atbVar);
        this.h = new tl(gl.M(24.0f), 7, eraVar, false);
        this.n = new tl(gl.M(24.0f), 7, eraVar, false);
        eraVar.addOnAttachStateChangeListener(new wc(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(gl.M(6.66f), 0, gl.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        cub.X(textView, etb.Ji, atbVar);
        int M = gl.M(10.0f);
        int i = etb.Fi;
        ShapeDrawable b0 = etb.b0(M, etb.v0(i, atbVar));
        ytb M2 = cub.M(i);
        textView.setBackground(b0);
        cub.j(textView, b0, M2, null, atbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cub.s(imageView, etb.m6, atbVar, PorterDuff.Mode.SRC_IN);
        if (!ue6.a0) {
            eraVar.setGravity(19);
            addView(ne0Var, vxe.t(28, 28, 19, 18, 0, 18, 0));
            addView(eraVar, vxe.q(0, -1, 1.0f, or7.D1, 0, 0, 18, 0));
            addView(textView, vxe.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, vxe.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        eraVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, vxe.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, vxe.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(eraVar, vxe.q(0, -1, 1.0f, or7.D1, 18, 0, 0, 0));
        addView(ne0Var, vxe.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.qi));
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
        TLRPC.User f = dgc.h(i).f();
        bc0 bc0Var = this.b;
        bc0Var.q(f);
        ne0 ne0Var = this.c;
        ne0Var.getImageReceiver().d = i;
        ne0Var.g(f, bc0Var);
        String r = rgc.r(f);
        era eraVar = this.d;
        eraVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        tl tlVar = this.h;
        tlVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        tl tlVar2 = this.n;
        tlVar2.y = valueOf2;
        int i3 = etb.qi;
        atb atbVar = this.a;
        tlVar.k(Integer.valueOf(etb.v0(i3, atbVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                tlVar.j(j, false);
                i2 = rgc.i(f);
                tlVar2.k(Integer.valueOf(etb.v0(i3, atbVar)));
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
                eraVar.setLeftDrawable(tlVar);
                if (tlVar2.d()) {
                    tlVar2 = null;
                }
                eraVar.i(tlVar2);
                int i4 = vi7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(ue6.E(i4, ','));
            }
        }
        tlVar.g(null, false);
        i2 = rgc.i(f);
        tlVar2.k(Integer.valueOf(etb.v0(i3, atbVar)));
        if (i2 == null) {
        }
        if (tlVar.d()) {
        }
        eraVar.setLeftDrawable(tlVar);
        if (tlVar2.d()) {
        }
        eraVar.i(tlVar2);
        int i42 = vi7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(ue6.E(i42, ','));
    }

    @Override // xsb
    public final void updateColors() {
        int i = etb.G6;
        atb atbVar = this.a;
        int v0 = etb.v0(i, atbVar);
        era eraVar = this.d;
        eraVar.setTextColor(v0);
        TextView textView = this.e;
        etb.A1(etb.v0(etb.Fi, atbVar), textView.getBackground());
        textView.invalidate();
        int v02 = etb.v0(etb.m6, atbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = etb.qi;
        this.n.k(Integer.valueOf(etb.v0(i3, atbVar)));
        try {
            tl tlVar = this.h;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(etb.v0(i3, atbVar)));
                eraVar.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
