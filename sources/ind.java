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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ind extends FrameLayout implements ypd {
    public final y7b a;
    public final hnd b;
    public final hnd c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final bqd n;

    public ind(int i, bqd bqdVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = bqdVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        y7b y7bVar = new y7b(bqdVar, context, true);
        this.a = y7bVar;
        y7bVar.setOnLinkLongPressListener(new mj6(this) { // from class: gnd
            public final /* synthetic */ ind b;

            {
                this.b = this;
            }

            @Override // mj6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                ind indVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                indVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(indVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                indVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(indVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                indVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(indVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        y7bVar.setTextSize(1, 16.0f);
        y7bVar.setGravity(oo6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(an.M(60.0f));
        } else {
            y7bVar.setLines(1);
            y7bVar.setMaxLines(1);
            y7bVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        y7bVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        y7bVar.setImportantForAccessibility(2);
        y7bVar.setPadding(an.M(6.0f), an.M(2.0f), an.M(6.0f), an.M(5.0f));
        float f = i - 6;
        addView(y7bVar, hyg.d(-2, -2.0f, oo6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        hnd hndVar = new hnd(this, context, bqdVar, (byte) 0);
        this.b = hndVar;
        hndVar.setOnLinkLongPressListener(new mj6(this) { // from class: gnd
            public final /* synthetic */ ind b;

            {
                this.b = this;
            }

            @Override // mj6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                ind indVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                indVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(indVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                indVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(indVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                indVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(indVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(an.M(60.0f));
        } else {
            hndVar.setLines(1);
            hndVar.setSingleLine(true);
        }
        hndVar.setTextSize(1, 13.0f);
        hndVar.setGravity(oo6.a0 ? 5 : 3);
        hndVar.setImportantForAccessibility(2);
        hndVar.setEllipsize(truncateAt);
        hndVar.setPadding(0, an.M(1.0f), 0, an.M(6.0f));
        boolean z4 = oo6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(hndVar, hyg.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(hndVar, hyg.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        hnd hndVar2 = new hnd(this, context, bqdVar, (byte) 1);
        this.c = hndVar2;
        hndVar2.setOnLinkLongPressListener(new mj6(this) { // from class: gnd
            public final /* synthetic */ ind b;

            {
                this.b = this;
            }

            @Override // mj6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                ind indVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                indVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(indVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                indVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(indVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                indVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(indVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(an.M(60.0f));
        } else {
            hndVar2.setLines(1);
            hndVar2.setSingleLine(true);
        }
        hndVar2.setTextSize(1, 13.0f);
        hndVar2.setGravity(oo6.a0 ? 3 : 5);
        hndVar2.setImportantForAccessibility(2);
        hndVar2.setEllipsize(truncateAt);
        hndVar2.setPadding(0, an.M(1.0f), 0, an.M(6.0f));
        boolean z5 = oo6.a0;
        if (z) {
            float f4 = i;
            addView(hndVar2, hyg.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(hndVar2, hyg.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, hyg.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (oo6.a0 || drawable == null) ? an.M(23.0f) : an.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = an.M(48.0f);
            int i = fqd.c6;
            bqd bqdVar = this.n;
            f3a g0 = fqd.g0(M, 0, fqd.u0(i, bqdVar));
            drd M2 = hrd.M(i);
            imageView.setBackground(g0);
            hrd.j(imageView, g0, null, M2, bqdVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = an.M(23.0f) + (drawable != null ? an.M(48.0f) : 0);
        boolean z = oo6.a0;
        y7b y7bVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) y7bVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) y7bVar.getLayoutParams()).rightMargin = M3;
        }
        y7bVar.requestLayout();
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
        hnd hndVar = this.c;
        hndVar.setVisibility(0);
        hndVar.setText(str2);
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
            bqd bqdVar = this.n;
            Paint c = bqdVar != null ? bqdVar.c("paintDivider") : fqd.h0;
            if (c == null) {
                c = fqd.h0;
            }
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
            i2 = View.MeasureSpec.makeMeasureSpec(an.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        hnd hndVar = this.b;
        boolean z = hndVar.b(x - hndVar.getLeft(), ((int) motionEvent.getY()) - hndVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            y7b y7bVar = this.a;
            z = y7bVar.a(x2 - y7bVar.getLeft(), ((int) motionEvent.getY()) - y7bVar.getTop()) != null;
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

    @Override // ypd
    public final void updateColors() {
        int i = fqd.Rc;
        bqd bqdVar = this.n;
        int a = a(fqd.u0(i, bqdVar));
        y7b y7bVar = this.a;
        y7bVar.setLinkTextColor(a);
        y7bVar.setTextColor(fqd.u0(fqd.A6, bqdVar));
        y7bVar.invalidate();
        int a2 = a(fqd.u0(i, bqdVar));
        hnd hndVar = this.b;
        hndVar.setLinkTextColor(a2);
        int i2 = fqd.t6;
        hndVar.setTextColor(fqd.u0(i2, bqdVar));
        this.c.setTextColor(fqd.u0(i2, bqdVar));
        hndVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    public ind(bqd bqdVar, Context context, boolean z) {
        this(23, bqdVar, context, z, false);
    }
}
