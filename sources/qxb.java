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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class qxb extends FrameLayout implements h0c {
    public final j1b a;
    public final pxb b;
    public final pxb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final k0c n;

    public qxb(int i, k0c k0cVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = k0cVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        j1b j1bVar = new j1b(k0cVar, context, true);
        this.a = j1bVar;
        j1bVar.setOnLinkLongPressListener(new td6(this) { // from class: oxb
            public final /* synthetic */ qxb b;

            {
                this.b = this;
            }

            @Override // td6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                qxb qxbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(qxbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(qxbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(qxbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        j1bVar.setTextSize(1, 16.0f);
        j1bVar.setGravity(wi6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            j1bVar.setLines(1);
            j1bVar.setMaxLines(1);
            j1bVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        j1bVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        j1bVar.setImportantForAccessibility(2);
        j1bVar.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(6.0f), bm.M(5.0f));
        float f = i - 6;
        addView(j1bVar, o6f.d(-2, -2.0f, wi6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        pxb pxbVar = new pxb(this, context, k0cVar, (byte) 0);
        this.b = pxbVar;
        pxbVar.setOnLinkLongPressListener(new td6(this) { // from class: oxb
            public final /* synthetic */ qxb b;

            {
                this.b = this;
            }

            @Override // td6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                qxb qxbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(qxbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(qxbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(qxbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            pxbVar.setLines(1);
            pxbVar.setSingleLine(true);
        }
        pxbVar.setTextSize(1, 13.0f);
        pxbVar.setGravity(wi6.a0 ? 5 : 3);
        pxbVar.setImportantForAccessibility(2);
        pxbVar.setEllipsize(truncateAt);
        pxbVar.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z4 = wi6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(pxbVar, o6f.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(pxbVar, o6f.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        pxb pxbVar2 = new pxb(this, context, k0cVar, (byte) 1);
        this.c = pxbVar2;
        pxbVar2.setOnLinkLongPressListener(new td6(this) { // from class: oxb
            public final /* synthetic */ qxb b;

            {
                this.b = this;
            }

            @Override // td6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                qxb qxbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(qxbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(qxbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(qxbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            pxbVar2.setLines(1);
            pxbVar2.setSingleLine(true);
        }
        pxbVar2.setTextSize(1, 13.0f);
        pxbVar2.setGravity(wi6.a0 ? 3 : 5);
        pxbVar2.setImportantForAccessibility(2);
        pxbVar2.setEllipsize(truncateAt);
        pxbVar2.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z5 = wi6.a0;
        if (z) {
            float f4 = i;
            addView(pxbVar2, o6f.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(pxbVar2, o6f.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, o6f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (wi6.a0 || drawable == null) ? bm.M(23.0f) : bm.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = bm.M(48.0f);
            int i = p0c.c6;
            k0c k0cVar = this.n;
            tx9 g0 = p0c.g0(M, 0, p0c.u0(i, k0cVar));
            n1c M2 = r1c.M(i);
            imageView.setBackground(g0);
            r1c.j(imageView, g0, null, M2, k0cVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = bm.M(23.0f) + (drawable != null ? bm.M(48.0f) : 0);
        boolean z = wi6.a0;
        j1b j1bVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) j1bVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) j1bVar.getLayoutParams()).rightMargin = M3;
        }
        j1bVar.requestLayout();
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
        pxb pxbVar = this.c;
        pxbVar.setVisibility(0);
        pxbVar.setText(str2);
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
            k0c k0cVar = this.n;
            Paint c = k0cVar != null ? k0cVar.c("paintDivider") : p0c.h0;
            if (c == null) {
                c = p0c.h0;
            }
            canvas.drawLine(wi6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
            i2 = View.MeasureSpec.makeMeasureSpec(bm.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        pxb pxbVar = this.b;
        boolean z = pxbVar.b(x - pxbVar.getLeft(), ((int) motionEvent.getY()) - pxbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            j1b j1bVar = this.a;
            z = j1bVar.a(x2 - j1bVar.getLeft(), ((int) motionEvent.getY()) - j1bVar.getTop()) != null;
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

    @Override // h0c
    public final void updateColors() {
        int i = p0c.Rc;
        k0c k0cVar = this.n;
        int a = a(p0c.u0(i, k0cVar));
        j1b j1bVar = this.a;
        j1bVar.setLinkTextColor(a);
        j1bVar.setTextColor(p0c.u0(p0c.A6, k0cVar));
        j1bVar.invalidate();
        int a2 = a(p0c.u0(i, k0cVar));
        pxb pxbVar = this.b;
        pxbVar.setLinkTextColor(a2);
        int i2 = p0c.t6;
        pxbVar.setTextColor(p0c.u0(i2, k0cVar));
        this.c.setTextColor(p0c.u0(i2, k0cVar));
        pxbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    public qxb(k0c k0cVar, Context context, boolean z) {
        this(23, k0cVar, context, z, false);
    }
}
