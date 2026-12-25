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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mta extends LinearLayout implements w6c {
    public final z6c a;
    public final le0 b;
    public final yg0 c;
    public final q4b d;
    public final TextView e;
    public final ImageView f;
    public final pn h;
    public final pn n;
    public int r;

    public mta(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        setOrientation(0);
        this.b = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(14.0f));
        q4b q4bVar = new q4b(context);
        this.d = q4bVar;
        q4bVar.setTextSize(15);
        q4bVar.setTypeface(cn.o());
        f8c.W(q4bVar, d7c.A6, z6cVar);
        this.h = new pn(cn.M(24.0f), 7, q4bVar, false);
        this.n = new pn(cn.M(24.0f), 7, q4bVar, false);
        q4bVar.addOnAttachStateChangeListener(new ke(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(cn.M(6.66f), 0, cn.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        f8c.X(textView, d7c.Bi, z6cVar);
        int M = cn.M(10.0f);
        int i = d7c.xi;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i, z6cVar));
        b8c M2 = f8c.M(i);
        textView.setBackground(Z);
        f8c.j(textView, Z, M2, null, z6cVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(imageView, d7c.g6, z6cVar, PorterDuff.Mode.SRC_IN);
        if (!uo6.a0) {
            q4bVar.setGravity(19);
            addView(yg0Var, eff.t(28, 28, 19, 18, 0, 18, 0));
            addView(q4bVar, eff.q(0, -1, 1.0f, v28.D1, 0, 0, 18, 0));
            addView(textView, eff.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, eff.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        q4bVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, eff.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, eff.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(q4bVar, eff.q(0, -1, 1.0f, v28.D1, 18, 0, 0, 0));
        addView(yg0Var, eff.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.ii));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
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
        TLRPC.User f = yuc.h(i).f();
        le0 le0Var = this.b;
        le0Var.q(f);
        yg0 yg0Var = this.c;
        yg0Var.getImageReceiver().d = i;
        yg0Var.g(f, le0Var);
        String r = lvc.r(f);
        q4b q4bVar = this.d;
        q4bVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        pn pnVar = this.h;
        pnVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        pn pnVar2 = this.n;
        pnVar2.y = valueOf2;
        int i3 = d7c.ii;
        z6c z6cVar = this.a;
        pnVar.k(Integer.valueOf(d7c.u0(i3, z6cVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                pnVar.j(j, false);
                i2 = lvc.i(f);
                pnVar2.k(Integer.valueOf(d7c.u0(i3, z6cVar)));
                if (i2 == null) {
                    pnVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    pnVar2.g(null, false);
                } else {
                    pnVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (pnVar.d()) {
                    pnVar = null;
                }
                q4bVar.setLeftDrawable(pnVar);
                if (pnVar2.d()) {
                    pnVar2 = null;
                }
                q4bVar.i(pnVar2);
                int i4 = qs7.a0(i).O;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(uo6.E(i4, ','));
            }
        }
        pnVar.g(null, false);
        i2 = lvc.i(f);
        pnVar2.k(Integer.valueOf(d7c.u0(i3, z6cVar)));
        if (i2 == null) {
        }
        if (pnVar.d()) {
        }
        q4bVar.setLeftDrawable(pnVar);
        if (pnVar2.d()) {
        }
        q4bVar.i(pnVar2);
        int i42 = qs7.a0(i).O;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(uo6.E(i42, ','));
    }

    @Override // w6c
    public final void updateColors() {
        int i = d7c.A6;
        z6c z6cVar = this.a;
        int u0 = d7c.u0(i, z6cVar);
        q4b q4bVar = this.d;
        q4bVar.setTextColor(u0);
        TextView textView = this.e;
        d7c.B1(d7c.u0(d7c.xi, z6cVar), textView.getBackground());
        textView.invalidate();
        int u02 = d7c.u0(d7c.g6, z6cVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = d7c.ii;
        this.n.k(Integer.valueOf(d7c.u0(i3, z6cVar)));
        try {
            pn pnVar = this.h;
            if (pnVar != null) {
                pnVar.k(Integer.valueOf(d7c.u0(i3, z6cVar)));
                q4bVar.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
