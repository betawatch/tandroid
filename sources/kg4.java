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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class kg4 extends FrameLayout implements qrb {
    public TL_chatlists.TL_exportedChatlistInvite E;
    public final e a;
    public final int b;
    public final int c;
    public final Drawable d;
    public final Drawable e;
    public final in f;
    public final in h;
    public final Paint n;
    public final Paint r;
    public float s;
    public boolean w;
    public ValueAnimator x;
    public String y;

    public kg4(Context context, e eVar, int i, int i2) {
        super(context);
        this.a = eVar;
        this.b = i;
        this.c = i2;
        setImportantForAccessibility(1);
        in inVar = new in(context, true, true, false);
        this.f = inVar;
        inVar.setTextSize(hl.M(15.66f));
        vsb.U(inVar, xrb.G6, null);
        inVar.setGravity(xd6.a0 ? 5 : 3);
        inVar.setEllipsizeByGradient(true);
        boolean z = xd6.a0;
        addView(inVar, rwe.d(-1, 20.0f, 55, z ? 56.0f : 64.0f, 10.33f, z ? 64.0f : 56.0f, 0.0f));
        in inVar2 = new in(context, false, false, false);
        this.h = inVar2;
        inVar2.setTextSize(hl.M(13.0f));
        vsb.U(inVar2, xrb.z6, null);
        inVar2.setGravity(xd6.a0 ? 5 : 3);
        boolean z2 = xd6.a0;
        addView(inVar2, rwe.d(-1, 16.0f, 55, z2 ? 56.0f : 64.0f, 33.33f, z2 ? 64.0f : 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ic_ab_other));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.w0(null, i3, false), 1, -1);
        rsb M = vsb.M(i3);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M, null);
        int i4 = xrb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.s(imageView, i4, null, mode);
        imageView.setOnClickListener(new yh3(this, (byte) 14));
        imageView.setContentDescription(xd6.M0(2131754834, null));
        boolean z3 = xd6.a0;
        addView(imageView, rwe.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 8.0f : 4.0f, 4.0f, z3 ? 4.0f : 8.0f, 4.0f));
        Paint paint = new Paint();
        this.n = paint;
        paint.setColor(xrb.w0(null, xrb.Fi, false));
        Paint paint2 = new Paint();
        this.r = paint2;
        paint2.setColor(xrb.w0(null, xrb.nk, false));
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
        TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = this.c;
        tL_chatlists_deleteExportedInvite.slug = substring;
        ig4 ig4Var = new ig4(this, (byte) 2);
        ConnectionsManager.getInstance(this.b).sendRequest(tL_chatlists_deleteExportedInvite, new yw3(this, ig4Var, (byte) 3));
        hl.e3(ig4Var, 150L);
    }

    public abstract void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite);

    public void c() {
        e eVar = this.a;
        if (eVar instanceof qg4) {
            fu fuVar = ((qg4) eVar).a;
            jw5 K = jw5.K(eVar, this);
            K.Z(fuVar.Y0(this, false));
            K.b(R.drawable.msg_qrcode, xd6.M0(2131750425, null), new ig4(this, (byte) 0), false);
            K.b(R.drawable.msg_delete, xd6.M0(2131751491, null), new ig4(this, (byte) 1), true);
            if (xd6.a0) {
                K.i = (byte) 3;
            }
            K.c0();
        }
    }

    public final void d() {
        if (this.y == null) {
            return;
        }
        z19 z19Var = new z19(getContext(), xd6.M0(2131748916, null), this.y, xd6.M0(2131746225, null), false);
        z19Var.E0();
        z19Var.show();
    }

    public final void e(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite, boolean z) {
        byte b = 0;
        boolean z2 = this.E == tL_exportedChatlistInvite;
        this.E = tL_exportedChatlistInvite;
        String str = tL_exportedChatlistInvite.url;
        this.y = str;
        if (str.startsWith("http://")) {
            str = str.substring(7);
        }
        if (str.startsWith("https://")) {
            str = str.substring(8);
        }
        boolean isEmpty = TextUtils.isEmpty(tL_exportedChatlistInvite.title);
        in inVar = this.f;
        if (isEmpty) {
            inVar.c(str, z2, true);
        } else {
            inVar.c(tL_exportedChatlistInvite.title, z2, true);
        }
        this.h.c(xd6.G(tL_exportedChatlistInvite.peers.size(), "FilterInviteChats", new Object[0]), z2, true);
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
            ofFloat.addUpdateListener(new dz1(this, (byte) 27));
            this.x.addListener(new jg4(b, this, z3));
            this.x.setInterpolator(v43.h);
            this.x.setDuration(350L);
            this.x.start();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredWidth = xd6.a0 ? getMeasuredWidth() - hl.M(32.0f) : hl.M(32.0f);
        float f = measuredWidth;
        canvas.drawCircle(f, getMeasuredHeight() / 2.0f, hl.M(16.0f), this.n);
        if (this.s > 0.0f) {
            canvas.drawCircle(f, getMeasuredHeight() / 2.0f, hl.M(16.0f) * this.s, this.r);
        }
        float f2 = this.s;
        if (f2 < 1.0f) {
            Drawable drawable = this.d;
            drawable.setAlpha((int) ((1.0f - f2) * 255.0f));
            drawable.setBounds(measuredWidth - hl.M(14.0f), (getMeasuredHeight() / 2) - hl.M(14.0f), hl.M(14.0f) + measuredWidth, hl.M(14.0f) + (getMeasuredHeight() / 2));
            drawable.draw(canvas);
        }
        float f3 = this.s;
        if (f3 > 0.0f) {
            Drawable drawable2 = this.e;
            drawable2.setAlpha((int) (f3 * 255.0f));
            drawable2.setBounds(measuredWidth - hl.M(14.0f), (getMeasuredHeight() / 2) - hl.M(14.0f), hl.M(14.0f) + measuredWidth, hl.M(14.0f) + (getMeasuredHeight() / 2));
            drawable2.draw(canvas);
        }
        if (this.w) {
            canvas.drawRect(xd6.a0 ? 0.0f : hl.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(64.0f) : 0), getMeasuredHeight(), xrb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.E;
        String str = "";
        StringBuilder sb = new StringBuilder((tL_exportedChatlistInvite == null || TextUtils.isEmpty(tL_exportedChatlistInvite.title)) ? "" : b00.k(new StringBuilder(), this.E.title, "\n "));
        sb.append(xd6.M0(2131748895, null));
        sb.append(", ");
        sb.append((Object) this.h.getText());
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2 = this.E;
        if (tL_exportedChatlistInvite2 != null && TextUtils.isEmpty(tL_exportedChatlistInvite2.title)) {
            str = "\n\n" + this.E.url;
        }
        sb.append(str);
        accessibilityNodeInfo.setContentDescription(sb.toString());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(60.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.n.setColor(xrb.w0(null, xrb.Fi, false));
            this.r.setColor(xrb.w0(null, xrb.nk, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
