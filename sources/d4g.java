// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d4g extends FrameLayout {
    public final Rect H;
    public final Rect I;
    public final int[] J;
    public final int[] K;
    public final l95 L;
    public final ne M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public final TextView[] R;
    public final EditText a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public final wue e;
    public Runnable f;
    public Runnable h;
    public Runnable n;
    public Runnable r;
    public PopupWindow s;
    public boolean w;
    public LinearLayout x;
    public ImageView y;

    public d4g(int i, wue wueVar, Context context, boolean z) {
        super(context);
        this.H = new Rect();
        this.I = new Rect();
        this.J = new int[2];
        this.K = new int[2];
        this.L = new l95(this, (byte) 4);
        this.M = new ne(this, (byte) 4);
        this.R = new TextView[3];
        this.e = wueVar;
        int M = pm.M(16.0f);
        int i2 = ave.U6;
        Drawable Z = ave.Z(M, ave.q1(0.5f, ave.u0(i2, wueVar)));
        xve K = bwe.K(0.5f, i2);
        setBackground(Z);
        bwe.j(this, Z, K, null, wueVar);
        final byte b = 0;
        setPadding(pm.M(20.0f), 0, pm.M(11.0f), 0);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(15.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        StringBuilder sb = new StringBuilder();
        final byte b2 = 1;
        sb.append(i + 1);
        sb.append(".");
        textView.setText(sb.toString());
        bwe.X(textView, ave.u6, wueVar);
        addView(textView, g2i.d(22, -2.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
        setClipChildren(false);
        EditText editText = new EditText(context);
        this.a = editText;
        editText.setTextSize(16.0f);
        editText.setGravity(16);
        editText.setBackground(null);
        editText.setPadding(0, pm.M(15.0f), 0, pm.M(15.0f));
        editText.setIncludeFontPadding(false);
        editText.setSingleLine(true);
        byte b3 = 5;
        editText.setImeOptions(5);
        editText.setTypeface(Typeface.DEFAULT);
        bwe.D(editText, ave.t6, wueVar);
        bwe.X(editText, ave.A6, wueVar);
        editText.setHint("");
        editText.setOnFocusChangeListener(new au0(this, (byte) 21));
        editText.addTextChangedListener(new yhb(this, (byte) 13));
        addView(editText, g2i.d(-1, -1.0f, 16, 30.0f, 0.0f, z ? 64.0f : 8.0f, 0.0f));
        editText.setOnEditorActionListener(new lef(this, b3));
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, g2i.e(-2, -2, 21));
        if (z) {
            TextView textView2 = new TextView(context);
            this.c = textView2;
            textView2.setTextSize(14.0f);
            textView2.setTypeface(pm.o());
            textView2.setGravity(17);
            qp8.y(textView2, ave.k6, wueVar, null, 2131742441);
            textView2.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(6.0f));
            int M2 = pm.M(28.0f);
            int i3 = ave.X5;
            ShapeDrawable Z2 = ave.Z(M2, ave.u0(i3, wueVar));
            xve M3 = bwe.M(i3);
            textView2.setBackground(Z2);
            bwe.j(textView2, Z2, M3, null, wueVar);
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: b4g
                public final /* synthetic */ d4g b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CharSequence text;
                    byte b4 = b;
                    d4g d4gVar = this.b;
                    switch (b4) {
                        case 0:
                            EditText editText2 = d4gVar.a;
                            try {
                                ClipboardManager clipboardManager = (ClipboardManager) d4gVar.getContext().getSystemService("clipboard");
                                if (clipboardManager != null && clipboardManager.hasPrimaryClip() && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() > 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                                    editText2.setText(text.toString().trim());
                                    editText2.setSelection(editText2.getText().length());
                                    Runnable runnable = d4gVar.h;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                                return;
                            }
                            break;
                        default:
                            EditText editText3 = d4gVar.a;
                            editText3.setText("");
                            editText3.setSelection(0);
                            break;
                    }
                }
            });
            frameLayout.addView(textView2, g2i.e(-2, -2, 17));
        } else {
            this.c = null;
        }
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.s6, wueVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(R.drawable.ic_ab_close);
        int i4 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i4, wueVar), 3, -1);
        xve M4 = bwe.M(i4);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M4, wueVar);
        imageView.setVisibility(8);
        imageView.setFocusable(false);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: b4g
            public final /* synthetic */ d4g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CharSequence text;
                byte b4 = b2;
                d4g d4gVar = this.b;
                switch (b4) {
                    case 0:
                        EditText editText2 = d4gVar.a;
                        try {
                            ClipboardManager clipboardManager = (ClipboardManager) d4gVar.getContext().getSystemService("clipboard");
                            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() > 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                                editText2.setText(text.toString().trim());
                                editText2.setSelection(editText2.getText().length());
                                Runnable runnable = d4gVar.h;
                                if (runnable != null) {
                                    runnable.run();
                                    break;
                                }
                            }
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                    default:
                        EditText editText3 = d4gVar.a;
                        editText3.setText("");
                        editText3.setSelection(0);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, g2i.e(28, 28, 17));
        e();
        d();
    }

    public final void a() {
        PopupWindow popupWindow = this.s;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.s.dismiss();
    }

    public final boolean b() {
        String lowerCase = this.a.getText().toString().trim().toLowerCase();
        if (lowerCase.isEmpty()) {
            return true;
        }
        for (String str : WalletEngine2.getMnemonicWordlist()) {
            if (str.equals(lowerCase)) {
                return true;
            }
        }
        return false;
    }

    public final void c() {
        Rect rect = this.H;
        getWindowVisibleDisplayFrame(rect);
        int[] iArr = this.J;
        getLocationOnScreen(iArr);
        int[] iArr2 = this.K;
        getLocationInWindow(iArr2);
        Rect rect2 = this.I;
        if (!getLocalVisibleRect(rect2)) {
            a();
            return;
        }
        rect2.offset(iArr[0], iArr[1]);
        if (!Rect.intersects(rect2, rect)) {
            a();
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.s.getContentView();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(260.0f), rect.width()), TLObject.FLAG_31), 0);
        int measuredWidth = linearLayout.getMeasuredWidth();
        int measuredHeight = linearLayout.getMeasuredHeight();
        int M = pm.M(9.0f);
        int i = ((getHeight() + iArr[1]) + M) + measuredHeight > rect.bottom ? 1 : 0;
        if (i != 0 && (iArr[1] - M) - measuredHeight < rect.top) {
            a();
            return;
        }
        if (linearLayout.indexOfChild(this.y) != i) {
            linearLayout.removeView(this.y);
            linearLayout.addView(this.y, i);
            this.y.setRotation(i != 0 ? 180.0f : 0.0f);
        }
        int max = Math.max(rect.left, Math.min(((getWidth() - measuredWidth) / 2) + iArr[0], rect.right - measuredWidth));
        int height = i != 0 ? (iArr[1] - M) - measuredHeight : getHeight() + iArr[1] + M;
        int i2 = (max + iArr2[0]) - iArr[0];
        int i3 = (height + iArr2[1]) - iArr[1];
        if (!this.s.isShowing()) {
            this.s.setWidth(measuredWidth);
            this.s.setHeight(measuredHeight);
            this.s.showAtLocation(this, 51, i2, i3);
            getViewTreeObserver().addOnGlobalLayoutListener(this.L);
            getViewTreeObserver().addOnScrollChangedListener(this.M);
        } else if (this.N != i2 || this.O != i3 || this.P != measuredWidth || this.Q != measuredHeight) {
            this.s.update(i2, i3, measuredWidth, measuredHeight);
        }
        this.N = i2;
        this.O = i3;
        this.P = measuredWidth;
        this.Q = measuredHeight;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (android.text.TextUtils.isEmpty(r4.getPrimaryClip().getItemAt(0).getText()) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        EditText editText = this.a;
        boolean z = true;
        boolean z2 = editText.getText().length() > 0;
        try {
            ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() > 0) {
            }
        } catch (Exception unused) {
        }
        z = false;
        TextView textView = this.c;
        if (textView != null) {
            textView.setVisibility((z2 || !z) ? 8 : 0);
        }
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility((z2 && editText.hasFocus()) ? 0 : 8);
        }
    }

    public final void e() {
        bwe.X(this.b, this.w ? ave.k7 : this.w || this.a.getText().length() > 0 ? ave.A6 : ave.u6, this.e);
    }

    public final void f(String str) {
        if (!this.a.hasFocus() || TextUtils.isEmpty(str) || str.length() < 1 || WalletEngine2.getMnemonicWordlist().length == 0) {
            a();
            return;
        }
        ArrayList arrayList = new ArrayList();
        byte b = 0;
        for (String str2 : WalletEngine2.getMnemonicWordlist()) {
            if (str2.startsWith(str) && !str2.equals(str)) {
                arrayList.add(str2);
                if (arrayList.size() >= 3) {
                    break;
                }
            }
        }
        if (arrayList.isEmpty()) {
            a();
            return;
        }
        Context context = getContext();
        PopupWindow popupWindow = this.s;
        TextView[] textViewArr = this.R;
        if (popupWindow == null) {
            PopupWindow popupWindow2 = new PopupWindow(context);
            this.s = popupWindow2;
            popupWindow2.setOutsideTouchable(false);
            this.s.setFocusable(false);
            this.s.setInputMethodMode(1);
            this.s.setBackgroundDrawable(null);
            this.s.setElevation(pm.M(8.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            this.y.setColorFilter(new PorterDuffColorFilter(-872415232, PorterDuff.Mode.SRC_IN));
            this.y.setImageResource(R.drawable.wallet_tooltip_arrow);
            linearLayout.addView(this.y, g2i.t(18, 9, 1, 0, 0, 0, 0));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.x = linearLayout2;
            linearLayout2.setOrientation(0);
            this.x.setGravity(16);
            this.x.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
            this.x.setClipToPadding(false);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-872415232);
            gradientDrawable.setCornerRadius(pm.M(8.0f));
            this.x.setBackground(gradientDrawable);
            int i = 0;
            while (i < 3) {
                TextView textView = new TextView(context);
                textView.setTextSize(14.0f);
                textView.setTypeface(pm.r1("fonts/rmedium.ttf"));
                textView.setGravity(17);
                textView.setIncludeFontPadding(false);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setMaxWidth(pm.M(140.0f));
                textView.setPadding(pm.M(14.0f), pm.M(9.0f), pm.M(14.0f), pm.M(9.0f));
                textView.setVisibility(8);
                textView.setOnClickListener(new c4g(this, i, b));
                textViewArr[i] = textView;
                this.x.addView(textView, g2i.t(-2, -2, 16, i == 0 ? 0 : 12, 0, 0, 0));
                i++;
            }
            linearLayout.addView(this.x, g2i.o(-2, -2));
            this.s.setContentView(linearLayout);
            this.s.setWidth(-2);
            this.s.setHeight(-2);
            this.s.setOnDismissListener(new a7(this, (byte) 7));
        }
        int i2 = 0;
        while (i2 < 3) {
            TextView textView2 = textViewArr[i2];
            if (i2 < arrayList.size()) {
                String str3 = (String) arrayList.get(i2);
                SpannableString spannableString = new SpannableString(str3);
                int min = Math.min(str.length(), str3.length());
                spannableString.setSpan(new ForegroundColorSpan(-4539718), 0, min, 33);
                spannableString.setSpan(new ForegroundColorSpan(-1), min, str3.length(), 33);
                textView2.setText(spannableString);
                textView2.setBackground(i2 == 0 ? ave.Z(pm.M(5.0f), 452984831) : null);
                textView2.setVisibility(0);
            } else {
                textView2.setText("");
                textView2.setBackground(null);
                textView2.setVisibility(8);
            }
            i2++;
        }
        c();
    }

    public String getWord() {
        return this.a.getText().toString().trim();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(256.0f), View.MeasureSpec.getSize(i)), View.MeasureSpec.getMode(i)), i2);
    }

    public void setError(boolean z) {
        if (this.w != z) {
            this.w = z;
            ImageView imageView = this.d;
            EditText editText = this.a;
            wue wueVar = this.e;
            if (z) {
                int M = pm.M(16.0f);
                int i = ave.l7;
                ShapeDrawable Z = ave.Z(M, ave.q1(0.24f, ave.u0(i, wueVar)));
                xve K = bwe.K(0.24f, i);
                setBackground(Z);
                bwe.j(this, Z, K, null, wueVar);
                int i2 = ave.k7;
                bwe.X(this.b, i2, wueVar);
                bwe.X(editText, i2, wueVar);
                if (imageView != null) {
                    bwe.s(imageView, i2, wueVar, PorterDuff.Mode.SRC_IN);
                }
                pm.G3(this);
            } else {
                int M2 = pm.M(16.0f);
                int i3 = ave.U6;
                ShapeDrawable Z2 = ave.Z(M2, ave.q1(0.5f, ave.u0(i3, wueVar)));
                xve K2 = bwe.K(0.5f, i3);
                setBackground(Z2);
                bwe.j(this, Z2, K2, null, wueVar);
                bwe.X(editText, ave.A6, wueVar);
                if (imageView != null) {
                    bwe.s(imageView, ave.s6, wueVar, PorterDuff.Mode.SRC_IN);
                }
                e();
                d();
            }
            Runnable runnable = this.n;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public void setOnErrorClearListener(Runnable runnable) {
        this.n = runnable;
    }

    public void setOnNextListener(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnPasteListener(Runnable runnable) {
        this.h = runnable;
    }

    public void setOnTextChangedListener(Runnable runnable) {
        this.f = runnable;
    }

    public void setText(String str) {
        EditText editText = this.a;
        editText.setText(str);
        editText.setSelection(str.length());
        setError(false);
        e();
        d();
        a();
    }
}
