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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a57 extends Dialog {
    public final z47 E;
    public final /* synthetic */ b57 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final ny8 h;
    public final x47 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public af0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a57(b57 b57Var, Activity activity, lc9 lc9Var, rtb rtbVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.F = b57Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        z47 z47Var = new z47(this, getContext());
        this.E = z47Var;
        final byte b = 1;
        setCancelable(true);
        z47Var.setVisibility(4);
        int i = wtb.G8;
        e eVar = b57Var.g;
        wtb.v0(i, eVar.getResourceProvider());
        uub.x(z47Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(z47Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, rtbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        uub.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        z47Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        x47 x47Var = new x47(getContext());
        this.n = x47Var;
        ny8 ny8Var = new ny8(activity, eVar.getActionBar(), lc9Var, x47Var);
        this.h = ny8Var;
        ny8Var.setCreateThumbFromParent(true);
        z47Var.addView(ny8Var);
        x47Var.setProfileGalleryView(ny8Var);
        z47Var.addView(x47Var);
        textView.setMaxLines(1);
        uub.X(textView, wtb.G6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(ol.o());
        z47Var.addView(textView);
        uub.X(textView2, wtb.y6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        z47Var.addView(textView2);
        a8 a8Var = new a8(0, rtbVar, activity, true, false);
        int i2 = wtb.E8;
        int i3 = wtb.F8;
        a8Var.c(i2, i3);
        int i4 = wtb.I5;
        a8Var.h(1.0f, i4);
        a8Var.j(of6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: w47
            public final /* synthetic */ a57 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                a57 a57Var = this.b;
                switch (b3) {
                    case 0:
                        b57 b57Var2 = a57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = a57Var.r;
                        if (tL_chatInviteImporter != null) {
                            b57Var2.d(tL_chatInviteImporter, true);
                        }
                        b57Var2.s.e(false);
                        b57Var2.r = null;
                        break;
                    case 1:
                        a57Var.d();
                        break;
                    default:
                        b57 b57Var3 = a57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = a57Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            b57Var3.d(tL_chatInviteImporter2, false);
                        }
                        b57Var3.s.e(false);
                        b57Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(0, rtbVar, activity, false, false);
        a8Var2.c(i2, i3);
        a8Var2.h(1.0f, i4);
        a8Var2.j(of6.M0(2131745316, null), R.drawable.msg_msgbubble3, null);
        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: w47
            public final /* synthetic */ a57 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                a57 a57Var = this.b;
                switch (b3) {
                    case 0:
                        b57 b57Var2 = a57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = a57Var.r;
                        if (tL_chatInviteImporter != null) {
                            b57Var2.d(tL_chatInviteImporter, true);
                        }
                        b57Var2.s.e(false);
                        b57Var2.r = null;
                        break;
                    case 1:
                        a57Var.d();
                        break;
                    default:
                        b57 b57Var3 = a57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = a57Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            b57Var3.d(tL_chatInviteImporter2, false);
                        }
                        b57Var3.s.e(false);
                        b57Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        a8 a8Var3 = new a8(0, rtbVar, activity, false, true);
        a8Var3.c(wtb.q7, wtb.p7);
        a8Var3.h(1.0f, i4);
        a8Var3.j(of6.M0(2131751325, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: w47
            public final /* synthetic */ a57 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                a57 a57Var = this.b;
                switch (b32) {
                    case 0:
                        b57 b57Var2 = a57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = a57Var.r;
                        if (tL_chatInviteImporter != null) {
                            b57Var2.d(tL_chatInviteImporter, true);
                        }
                        b57Var2.s.e(false);
                        b57Var2.r = null;
                        break;
                    case 1:
                        a57Var.d();
                        break;
                    default:
                        b57 b57Var3 = a57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = a57Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            b57Var3.d(tL_chatInviteImporter2, false);
                        }
                        b57Var3.s.e(false);
                        b57Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + ol.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + ol.M(4.0f);
        }
        return this.f.getMeasuredHeight() + ol.M(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        b57 b57Var = this.F;
        e eVar = b57Var.g;
        if (this.r != null) {
            b57Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new bw1(bundle));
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
        ny8 ny8Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / ny8Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (ny8Var.getLeft() + ((int) ((ny8Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (ny8Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new v47(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new y47(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(j63.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : ds7.d4;
        Resources resources = getContext().getResources();
        z47 z47Var = this.E;
        int measuredWidth = (int) (z47Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (z47Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(lo2.o(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / ds7.J2));
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(resources, createBitmap);
        this.x = bitmapDrawable2;
        bitmapDrawable2.setAlpha(alpha);
        getWindow().setBackgroundDrawable(this.x);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setWindowAnimations(R.style.DialogNoAnimation);
        setContentView(this.E, new ViewGroup.LayoutParams(-1, -1));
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
        ol.e3(new pc6(this, (byte) 23), 80L);
    }
}
