// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class ltb extends FrameLayout implements bwb {
    public final xxa a;
    public final ktb b;
    public final ktb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final ewb n;

    public ltb(int i, ewb ewbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = ewbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        xxa xxaVar = new xxa(ewbVar, context, true);
        this.a = xxaVar;
        xxaVar.setOnLinkLongPressListener(new gc6(this) { // from class: jtb
            public final /* synthetic */ ltb b;

            {
                this.b = this;
            }

            @Override // gc6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                ltb ltbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(ltbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(ltbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(ltbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        xxaVar.setTextSize(1, 16.0f);
        xxaVar.setGravity(jh6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(am.M(60.0f));
        } else {
            xxaVar.setLines(1);
            xxaVar.setMaxLines(1);
            xxaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        xxaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        xxaVar.setImportantForAccessibility(2);
        xxaVar.setPadding(am.M(6.0f), am.M(2.0f), am.M(6.0f), am.M(5.0f));
        float f = i - 6;
        addView(xxaVar, b1f.d(-2, -2.0f, jh6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        ktb ktbVar = new ktb(this, context, ewbVar, (byte) 0);
        this.b = ktbVar;
        ktbVar.setOnLinkLongPressListener(new gc6(this) { // from class: jtb
            public final /* synthetic */ ltb b;

            {
                this.b = this;
            }

            @Override // gc6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                ltb ltbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(ltbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(ltbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(ltbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(am.M(60.0f));
        } else {
            ktbVar.setLines(1);
            ktbVar.setSingleLine(true);
        }
        ktbVar.setTextSize(1, 13.0f);
        ktbVar.setGravity(jh6.a0 ? 5 : 3);
        ktbVar.setImportantForAccessibility(2);
        ktbVar.setEllipsize(truncateAt);
        ktbVar.setPadding(0, am.M(1.0f), 0, am.M(6.0f));
        boolean z4 = jh6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(ktbVar, b1f.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(ktbVar, b1f.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        ktb ktbVar2 = new ktb(this, context, ewbVar, (byte) 1);
        this.c = ktbVar2;
        ktbVar2.setOnLinkLongPressListener(new gc6(this) { // from class: jtb
            public final /* synthetic */ ltb b;

            {
                this.b = this;
            }

            @Override // gc6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                ltb ltbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(ltbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(ltbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(ltbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(am.M(60.0f));
        } else {
            ktbVar2.setLines(1);
            ktbVar2.setSingleLine(true);
        }
        ktbVar2.setTextSize(1, 13.0f);
        ktbVar2.setGravity(jh6.a0 ? 3 : 5);
        ktbVar2.setImportantForAccessibility(2);
        ktbVar2.setEllipsize(truncateAt);
        ktbVar2.setPadding(0, am.M(1.0f), 0, am.M(6.0f));
        boolean z5 = jh6.a0;
        if (z) {
            float f4 = i;
            addView(ktbVar2, b1f.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(ktbVar2, b1f.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, b1f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (jh6.a0 || drawable == null) ? am.M(23.0f) : am.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = am.M(48.0f);
            int i = jwb.i6;
            ewb ewbVar = this.n;
            pg0 h0 = jwb.h0(M, 0, jwb.w0(i, ewbVar));
            dxb M2 = hxb.M(i);
            imageView.setBackground(h0);
            hxb.j(imageView, h0, null, M2, ewbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = am.M(23.0f) + (drawable != null ? am.M(48.0f) : 0);
        boolean z = jh6.a0;
        xxa xxaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) xxaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) xxaVar.getLayoutParams()).rightMargin = M3;
        }
        xxaVar.requestLayout();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.a.setText(charSequence);
        this.b.setText(charSequence2);
        this.c.setVisibility(8);
        this.e = z;
        setWillNotDraw(!z);
    }

    public final void d(CharSequence charSequence, String str, String str2) {
        this.a.setText(charSequence);
        this.b.setText(str);
        ktb ktbVar = this.c;
        ktbVar.setVisibility(0);
        ktbVar.setText(str2);
        this.e = false;
        setWillNotDraw(true);
    }

    public ImageView getImageView() {
        return this.d;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e) {
            ewb ewbVar = this.n;
            Paint e = ewbVar != null ? ewbVar.e("paintDivider") : jwb.j0;
            if (e == null) {
                e = jwb.j0;
            }
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(20.0f) : 0), getMeasuredHeight() - 1, e);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence text = this.a.getText();
        CharSequence text2 = this.b.getText();
        if (TextUtils.isEmpty(text) || TextUtils.isEmpty(text2)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) (this.f ? text2 : text));
        sb.append(": ");
        if (!this.f) {
            text = text2;
        }
        sb.append((Object) text);
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        if (!this.h) {
            i2 = View.MeasureSpec.makeMeasureSpec(am.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        ktb ktbVar = this.b;
        boolean z = ktbVar.b(x - ktbVar.getLeft(), ((int) motionEvent.getY()) - ktbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            xxa xxaVar = this.a;
            z = xxaVar.a(x2 - xxaVar.getLeft(), ((int) motionEvent.getY()) - xxaVar.getTop()) != null;
        }
        if (z) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setContentDescriptionValueFirst(boolean z) {
        this.f = z;
    }

    public void setImage(Drawable drawable) {
        b(drawable, null);
    }

    public void setImageClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.d;
        imageView.setOnClickListener(onClickListener);
        if (onClickListener == null) {
            imageView.setClickable(false);
        }
    }

    @Override // bwb
    public final void updateColors() {
        int i = jwb.Xc;
        ewb ewbVar = this.n;
        int a = a(jwb.w0(i, ewbVar));
        xxa xxaVar = this.a;
        xxaVar.setLinkTextColor(a);
        xxaVar.setTextColor(jwb.w0(jwb.G6, ewbVar));
        xxaVar.invalidate();
        int a2 = a(jwb.w0(i, ewbVar));
        ktb ktbVar = this.b;
        ktbVar.setLinkTextColor(a2);
        int i2 = jwb.z6;
        ktbVar.setTextColor(jwb.w0(i2, ewbVar));
        this.c.setTextColor(jwb.w0(i2, ewbVar));
        ktbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public ltb(ewb ewbVar, Context context, boolean z) {
        this(23, ewbVar, context, z, false);
    }
}
