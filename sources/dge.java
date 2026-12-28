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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class dge extends FrameLayout implements tie {
    public final vxa a;
    public final cge b;
    public final cge c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final wie n;

    public dge(int i, wie wieVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = wieVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        vxa vxaVar = new vxa(wieVar, context, true);
        this.a = vxaVar;
        vxaVar.setOnLinkLongPressListener(new jd6(this) { // from class: bge
            public final /* synthetic */ dge b;

            {
                this.b = this;
            }

            @Override // jd6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                dge dgeVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(dgeVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(dgeVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(dgeVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        vxaVar.setTextSize(1, 16.0f);
        vxaVar.setGravity(ki6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(nm.M(60.0f));
        } else {
            vxaVar.setLines(1);
            vxaVar.setMaxLines(1);
            vxaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        vxaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        vxaVar.setImportantForAccessibility(2);
        vxaVar.setPadding(nm.M(6.0f), nm.M(2.0f), nm.M(6.0f), nm.M(5.0f));
        float f = i - 6;
        addView(vxaVar, nqh.d(-2, -2.0f, ki6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        cge cgeVar = new cge(this, context, wieVar, (byte) 0);
        this.b = cgeVar;
        cgeVar.setOnLinkLongPressListener(new jd6(this) { // from class: bge
            public final /* synthetic */ dge b;

            {
                this.b = this;
            }

            @Override // jd6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                dge dgeVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(dgeVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(dgeVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(dgeVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(nm.M(60.0f));
        } else {
            cgeVar.setLines(1);
            cgeVar.setSingleLine(true);
        }
        cgeVar.setTextSize(1, 13.0f);
        cgeVar.setGravity(ki6.a0 ? 5 : 3);
        cgeVar.setImportantForAccessibility(2);
        cgeVar.setEllipsize(truncateAt);
        cgeVar.setPadding(0, nm.M(1.0f), 0, nm.M(6.0f));
        boolean z4 = ki6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(cgeVar, nqh.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(cgeVar, nqh.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        cge cgeVar2 = new cge(this, context, wieVar, (byte) 1);
        this.c = cgeVar2;
        cgeVar2.setOnLinkLongPressListener(new jd6(this) { // from class: bge
            public final /* synthetic */ dge b;

            {
                this.b = this;
            }

            @Override // jd6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                dge dgeVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(dgeVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(dgeVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(dgeVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(nm.M(60.0f));
        } else {
            cgeVar2.setLines(1);
            cgeVar2.setSingleLine(true);
        }
        cgeVar2.setTextSize(1, 13.0f);
        cgeVar2.setGravity(ki6.a0 ? 3 : 5);
        cgeVar2.setImportantForAccessibility(2);
        cgeVar2.setEllipsize(truncateAt);
        cgeVar2.setPadding(0, nm.M(1.0f), 0, nm.M(6.0f));
        boolean z5 = ki6.a0;
        if (z) {
            float f4 = i;
            addView(cgeVar2, nqh.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(cgeVar2, nqh.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, nqh.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (ki6.a0 || drawable == null) ? nm.M(23.0f) : nm.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = nm.M(48.0f);
            int i = aje.c6;
            wie wieVar = this.n;
            wu9 g0 = aje.g0(M, 0, aje.u0(i, wieVar));
            yje M2 = cke.M(i);
            imageView.setBackground(g0);
            cke.j(imageView, g0, null, M2, wieVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = nm.M(23.0f) + (drawable != null ? nm.M(48.0f) : 0);
        boolean z = ki6.a0;
        vxa vxaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) vxaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) vxaVar.getLayoutParams()).rightMargin = M3;
        }
        vxaVar.requestLayout();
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
        cge cgeVar = this.c;
        cgeVar.setVisibility(0);
        cgeVar.setText(str2);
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
            wie wieVar = this.n;
            Paint c = wieVar != null ? wieVar.c("paintDivider") : aje.h0;
            if (c == null) {
                c = aje.h0;
            }
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
            i2 = View.MeasureSpec.makeMeasureSpec(nm.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        cge cgeVar = this.b;
        boolean z = cgeVar.b(x - cgeVar.getLeft(), ((int) motionEvent.getY()) - cgeVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            vxa vxaVar = this.a;
            z = vxaVar.a(x2 - vxaVar.getLeft(), ((int) motionEvent.getY()) - vxaVar.getTop()) != null;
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

    @Override // tie
    public final void updateColors() {
        int i = aje.Rc;
        wie wieVar = this.n;
        int a = a(aje.u0(i, wieVar));
        vxa vxaVar = this.a;
        vxaVar.setLinkTextColor(a);
        vxaVar.setTextColor(aje.u0(aje.A6, wieVar));
        vxaVar.invalidate();
        int a2 = a(aje.u0(i, wieVar));
        cge cgeVar = this.b;
        cgeVar.setLinkTextColor(a2);
        int i2 = aje.t6;
        cgeVar.setTextColor(aje.u0(i2, wieVar));
        this.c.setTextColor(aje.u0(i2, wieVar));
        cgeVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    public dge(wie wieVar, Context context, boolean z) {
        this(23, wieVar, context, z, false);
    }
}
