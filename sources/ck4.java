// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ck4 extends FrameLayout implements rle {
    public TL_chatlists.TL_exportedChatlistInvite H;
    public final e a;
    public final int b;
    public final int c;
    public final Drawable d;
    public final Drawable e;
    public final vo f;
    public final vo h;
    public final Paint n;
    public final Paint r;
    public float s;
    public boolean w;
    public ValueAnimator x;
    public String y;

    public ck4(Context context, e eVar, int i, int i2) {
        super(context);
        this.a = eVar;
        this.b = i;
        this.c = i2;
        setImportantForAccessibility(1);
        vo voVar = new vo(context, true, true, false);
        this.f = voVar;
        voVar.setTextSize(nm.M(15.66f));
        ane.U(voVar, yle.A6, null);
        voVar.setGravity(fj6.a0 ? 5 : 3);
        voVar.setEllipsizeByGradient(true);
        boolean z = fj6.a0;
        addView(voVar, euh.d(-1, 20.0f, 55, z ? 56.0f : 64.0f, 10.33f, z ? 64.0f : 56.0f, 0.0f));
        vo voVar2 = new vo(context, false, false, false);
        this.h = voVar2;
        voVar2.setTextSize(nm.M(13.0f));
        ane.U(voVar2, yle.t6, null);
        voVar2.setGravity(fj6.a0 ? 5 : 3);
        boolean z2 = fj6.a0;
        addView(voVar2, euh.d(-1, 16.0f, 55, z2 ? 56.0f : 64.0f, 33.33f, z2 ? 64.0f : 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ic_ab_other));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = yle.c6;
        qw9 d0 = yle.d0(yle.v0(null, i3, false), 1, -1);
        wme M = ane.M(i3);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, null);
        int i4 = yle.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView, i4, null, mode);
        imageView.setOnClickListener(new uh3(this, (byte) 16));
        imageView.setContentDescription(fj6.M0(2131754834, null));
        boolean z3 = fj6.a0;
        addView(imageView, euh.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 8.0f : 4.0f, 4.0f, z3 ? 4.0f : 8.0f, 4.0f));
        Paint paint = new Paint();
        this.n = paint;
        paint.setColor(yle.v0(null, yle.xi, false));
        Paint paint2 = new Paint();
        this.r = paint2;
        paint2.setColor(yle.v0(null, yle.fk, false));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_link_1).mutate();
        this.d = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_link_2).mutate();
        this.e = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        setWillNotDraw(false);
    }

    public final void a() {
        String str = this.y;
        String substring = str == null ? null : str.substring(str.lastIndexOf(47) + 1);
        if (substring == null) {
            return;
        }
        bvd bvdVar = new bvd();
        m5c m5cVar = new m5c();
        bvdVar.chatlist = m5cVar;
        m5cVar.filter_id = this.c;
        bvdVar.slug = substring;
        bk4 bk4Var = new bk4(this, (byte) 2);
        ConnectionsManager.getInstance(this.b).sendRequest(bvdVar, new j04(this, bk4Var, (byte) 4));
        nm.i3(bk4Var, 150L);
    }

    public abstract void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite);

    public void c() {
        e eVar = this.a;
        if (eVar instanceof ik4) {
            ov ovVar = ((ik4) eVar).a;
            h16 K = h16.K(eVar, this);
            K.Z(ovVar.c1(this, false));
            K.b(R.drawable.msg_qrcode, fj6.M0(2131750352, null), new bk4(this, (byte) 0), false);
            K.b(R.drawable.msg_delete, fj6.M0(2131751457, null), new bk4(this, (byte) 1), true);
            if (fj6.a0) {
                K.i = (byte) 3;
            }
            K.c0();
        }
    }

    public final void d() {
        if (this.y == null) {
            return;
        }
        s89 s89Var = new s89(getContext(), fj6.M0(2131748812, null), this.y, fj6.M0(2131746037, null), false);
        s89Var.z0();
        s89Var.show();
    }

    public final void e(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite, boolean z) {
        boolean z2 = this.H == tL_exportedChatlistInvite;
        this.H = tL_exportedChatlistInvite;
        String str = tL_exportedChatlistInvite.url;
        this.y = str;
        if (str.startsWith("http://")) {
            str = str.substring(7);
        }
        if (str.startsWith("https://")) {
            str = str.substring(8);
        }
        boolean isEmpty = TextUtils.isEmpty(tL_exportedChatlistInvite.title);
        vo voVar = this.f;
        if (isEmpty) {
            voVar.c(str, z2, true);
        } else {
            voVar.c(tL_exportedChatlistInvite.title, z2, true);
        }
        this.h.c(fj6.G(tL_exportedChatlistInvite.peers.size(), "FilterInviteChats", new Object[0]), z2, true);
        if (this.w != z) {
            this.w = z;
            invalidate();
        }
        boolean z3 = tL_exportedChatlistInvite.revoked;
        if ((z3 ? 1.0f : 0.0f) != this.s) {
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.x = null;
            }
            if (!z2) {
                this.s = z3 ? 1.0f : 0.0f;
                invalidate();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, z3 ? 1.0f : 0.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new od4(this, (byte) 5));
            this.x.addListener(new y7((Object) this, z3, (byte) 29));
            this.x.setInterpolator(i63.h);
            this.x.setDuration(350L);
            this.x.start();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredWidth = fj6.a0 ? getMeasuredWidth() - nm.M(32.0f) : nm.M(32.0f);
        float f = measuredWidth;
        canvas.drawCircle(f, getMeasuredHeight() / 2.0f, nm.M(16.0f), this.n);
        if (this.s > 0.0f) {
            canvas.drawCircle(f, getMeasuredHeight() / 2.0f, nm.M(16.0f) * this.s, this.r);
        }
        float f2 = this.s;
        if (f2 < 1.0f) {
            Drawable drawable = this.d;
            drawable.setAlpha((int) ((1.0f - f2) * 255.0f));
            drawable.setBounds(measuredWidth - nm.M(14.0f), (getMeasuredHeight() / 2) - nm.M(14.0f), nm.M(14.0f) + measuredWidth, nm.M(14.0f) + (getMeasuredHeight() / 2));
            drawable.draw(canvas);
        }
        float f3 = this.s;
        if (f3 > 0.0f) {
            Drawable drawable2 = this.e;
            drawable2.setAlpha((int) (f3 * 255.0f));
            drawable2.setBounds(measuredWidth - nm.M(14.0f), (getMeasuredHeight() / 2) - nm.M(14.0f), nm.M(14.0f) + measuredWidth, nm.M(14.0f) + (getMeasuredHeight() / 2));
            drawable2.draw(canvas);
        }
        if (this.w) {
            canvas.drawRect(fj6.a0 ? 0.0f : nm.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(64.0f) : 0), getMeasuredHeight(), yle.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.H;
        String str = "";
        StringBuilder sb = new StringBuilder((tL_exportedChatlistInvite == null || TextUtils.isEmpty(tL_exportedChatlistInvite.title)) ? "" : h50.k(new StringBuilder(), this.H.title, "\n "));
        sb.append(fj6.M0(2131748791, null));
        sb.append(", ");
        sb.append((Object) this.h.getText());
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2 = this.H;
        if (tL_exportedChatlistInvite2 != null && TextUtils.isEmpty(tL_exportedChatlistInvite2.title)) {
            str = "\n\n" + this.H.url;
        }
        sb.append(str);
        accessibilityNodeInfo.setContentDescription(sb.toString());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), TLObject.FLAG_30));
    }

    @Override // rle
    public final void updateColors() {
        try {
            this.n.setColor(yle.v0(null, yle.xi, false));
            this.r.setColor(yle.v0(null, yle.fk, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
