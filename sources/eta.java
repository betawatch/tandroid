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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eta extends LinearLayout implements ypd {
    public final bqd a;
    public final je0 b;
    public final vg0 c;
    public final j4b d;
    public final TextView e;
    public final ImageView f;
    public final nn h;
    public final nn n;
    public int r;

    public eta(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        setOrientation(0);
        this.b = new je0((bqd) null);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(14.0f));
        j4b j4bVar = new j4b(context);
        this.d = j4bVar;
        j4bVar.setTextSize(15);
        j4bVar.setTypeface(an.o());
        hrd.W(j4bVar, fqd.A6, bqdVar);
        this.h = new nn(an.M(24.0f), 7, j4bVar, false);
        this.n = new nn(an.M(24.0f), 7, j4bVar, false);
        j4bVar.addOnAttachStateChangeListener(new ke(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(an.M(6.66f), 0, an.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        hrd.X(textView, fqd.Bi, bqdVar);
        int M = an.M(10.0f);
        int i = fqd.xi;
        ShapeDrawable Z = fqd.Z(M, fqd.u0(i, bqdVar));
        drd M2 = hrd.M(i);
        textView.setBackground(Z);
        hrd.j(textView, Z, M2, null, bqdVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hrd.s(imageView, fqd.g6, bqdVar, PorterDuff.Mode.SRC_IN);
        if (!oo6.a0) {
            j4bVar.setGravity(19);
            addView(vg0Var, hyg.t(28, 28, 19, 18, 0, 18, 0));
            addView(j4bVar, hyg.q(0, -1, 1.0f, q28.D1, 0, 0, 18, 0));
            addView(textView, hyg.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, hyg.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        j4bVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, hyg.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, hyg.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(j4bVar, hyg.q(0, -1, 1.0f, q28.D1, 18, 0, 0, 0));
        addView(vg0Var, hyg.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.ii));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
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
        TLRPC.User f = aee.h(i).f();
        je0 je0Var = this.b;
        je0Var.q(f);
        vg0 vg0Var = this.c;
        vg0Var.getImageReceiver().d = i;
        vg0Var.g(f, je0Var);
        String r = nee.r(f);
        j4b j4bVar = this.d;
        j4bVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        nn nnVar = this.h;
        nnVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        nn nnVar2 = this.n;
        nnVar2.y = valueOf2;
        int i3 = fqd.ii;
        bqd bqdVar = this.a;
        nnVar.k(Integer.valueOf(fqd.u0(i3, bqdVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                nnVar.j(j, false);
                i2 = nee.i(f);
                nnVar2.k(Integer.valueOf(fqd.u0(i3, bqdVar)));
                if (i2 == null) {
                    nnVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    nnVar2.g(null, false);
                } else {
                    nnVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (nnVar.d()) {
                    nnVar = null;
                }
                j4bVar.setLeftDrawable(nnVar);
                if (nnVar2.d()) {
                    nnVar2 = null;
                }
                j4bVar.i(nnVar2);
                int i4 = ms7.b0(i).O;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(oo6.E(i4, ','));
            }
        }
        nnVar.g(null, false);
        i2 = nee.i(f);
        nnVar2.k(Integer.valueOf(fqd.u0(i3, bqdVar)));
        if (i2 == null) {
        }
        if (nnVar.d()) {
        }
        j4bVar.setLeftDrawable(nnVar);
        if (nnVar2.d()) {
        }
        j4bVar.i(nnVar2);
        int i42 = ms7.b0(i).O;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(oo6.E(i42, ','));
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.A6;
        bqd bqdVar = this.a;
        int u0 = fqd.u0(i, bqdVar);
        j4b j4bVar = this.d;
        j4bVar.setTextColor(u0);
        TextView textView = this.e;
        fqd.B1(fqd.u0(fqd.xi, bqdVar), textView.getBackground());
        textView.invalidate();
        int u02 = fqd.u0(fqd.g6, bqdVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = fqd.ii;
        this.n.k(Integer.valueOf(fqd.u0(i3, bqdVar)));
        try {
            nn nnVar = this.h;
            if (nnVar != null) {
                nnVar.k(Integer.valueOf(fqd.u0(i3, bqdVar)));
                j4bVar.invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
