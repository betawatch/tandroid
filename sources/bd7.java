// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bd7 extends Dialog {
    public final ad7 H;
    public final /* synthetic */ cd7 I;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final f99 h;
    public final yc7 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public xf0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd7(cd7 cd7Var, Activity activity, bn9 bn9Var, f6c f6cVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.I = cd7Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        ad7 ad7Var = new ad7(this, getContext());
        this.H = ad7Var;
        final byte b = 1;
        setCancelable(true);
        ad7Var.setVisibility(4);
        int i = j6c.A8;
        e eVar = cd7Var.g;
        j6c.u0(i, eVar.getResourceProvider());
        m7c.x(ad7Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(ad7Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, f6cVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        m7c.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        ad7Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        yc7 yc7Var = new yc7(getContext());
        this.n = yc7Var;
        f99 f99Var = new f99(activity, eVar.getActionBar(), bn9Var, yc7Var);
        this.h = f99Var;
        f99Var.setCreateThumbFromParent(true);
        ad7Var.addView(f99Var);
        yc7Var.setProfileGalleryView(f99Var);
        ad7Var.addView(yc7Var);
        textView.setMaxLines(1);
        m7c.X(textView, j6c.A6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(cm.o());
        ad7Var.addView(textView);
        m7c.X(textView2, j6c.s6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        ad7Var.addView(textView2);
        c8 c8Var = new c8(0, f6cVar, activity, true, false);
        int i2 = j6c.y8;
        int i3 = j6c.z8;
        c8Var.c(i2, i3);
        int i4 = j6c.C5;
        c8Var.i(1.0f, i4);
        c8Var.k(on6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: xc7
            public final /* synthetic */ bd7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                bd7 bd7Var = this.b;
                switch (b3) {
                    case 0:
                        cd7 cd7Var2 = bd7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = bd7Var.r;
                        if (tL_chatInviteImporter != null) {
                            cd7Var2.d(tL_chatInviteImporter, true);
                        }
                        cd7Var2.s.e(false);
                        cd7Var2.r = null;
                        break;
                    case 1:
                        bd7Var.d();
                        break;
                    default:
                        cd7 cd7Var3 = bd7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = bd7Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            cd7Var3.d(tL_chatInviteImporter2, false);
                        }
                        cd7Var3.s.e(false);
                        cd7Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(0, f6cVar, activity, false, false);
        c8Var2.c(i2, i3);
        c8Var2.i(1.0f, i4);
        c8Var2.k(on6.M0(2131745199, null), R.drawable.msg_msgbubble3, null);
        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: xc7
            public final /* synthetic */ bd7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                bd7 bd7Var = this.b;
                switch (b3) {
                    case 0:
                        cd7 cd7Var2 = bd7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = bd7Var.r;
                        if (tL_chatInviteImporter != null) {
                            cd7Var2.d(tL_chatInviteImporter, true);
                        }
                        cd7Var2.s.e(false);
                        cd7Var2.r = null;
                        break;
                    case 1:
                        bd7Var.d();
                        break;
                    default:
                        cd7 cd7Var3 = bd7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = bd7Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            cd7Var3.d(tL_chatInviteImporter2, false);
                        }
                        cd7Var3.s.e(false);
                        cd7Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        c8 c8Var3 = new c8(0, f6cVar, activity, false, true);
        c8Var3.c(j6c.k7, j6c.j7);
        c8Var3.i(1.0f, i4);
        c8Var3.k(on6.M0(2131751327, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: xc7
            public final /* synthetic */ bd7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                bd7 bd7Var = this.b;
                switch (b32) {
                    case 0:
                        cd7 cd7Var2 = bd7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = bd7Var.r;
                        if (tL_chatInviteImporter != null) {
                            cd7Var2.d(tL_chatInviteImporter, true);
                        }
                        cd7Var2.s.e(false);
                        cd7Var2.r = null;
                        break;
                    case 1:
                        bd7Var.d();
                        break;
                    default:
                        cd7 cd7Var3 = bd7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = bd7Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            cd7Var3.d(tL_chatInviteImporter2, false);
                        }
                        cd7Var3.s.e(false);
                        cd7Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + cm.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + cm.M(4.0f);
        }
        return this.f.getMeasuredHeight() + cm.M(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        cd7 cd7Var = this.I;
        e eVar = cd7Var.g;
        if (this.r != null) {
            cd7Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new zw1(bundle));
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        e(false);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int[] iArr = new int[2];
        this.w.getLocationOnScreen(iArr);
        float f = 1.0f;
        f99 f99Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / f99Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (f99Var.getLeft() + ((int) ((f99Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (f99Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new wc7(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new zc7(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(i83.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : v18.d4;
        Resources resources = getContext().getResources();
        ad7 ad7Var = this.H;
        int measuredWidth = (int) (ad7Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (ad7Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.I.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(lq2.o(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / v18.J2));
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(resources, createBitmap);
        this.x = bitmapDrawable2;
        bitmapDrawable2.setAlpha(alpha);
        getWindow().setBackgroundDrawable(this.x);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setWindowAnimations(R.style.DialogNoAnimation);
        setContentView(this.H, new ViewGroup.LayoutParams(-1, -1));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.gravity = 51;
        attributes.flags = i | (-2147417856);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        getWindow().setAttributes(attributes);
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        cm.g3(new nd6(this, (byte) 27), 80L);
    }
}
