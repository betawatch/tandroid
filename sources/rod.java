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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class rod extends FrameLayout implements hrd {
    public final x8b a;
    public final qod b;
    public final qod c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final krd n;

    public rod(int i, krd krdVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = krdVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        x8b x8bVar = new x8b(krdVar, context, true);
        this.a = x8bVar;
        x8bVar.setOnLinkLongPressListener(new oj6(this) { // from class: pod
            public final /* synthetic */ rod b;

            {
                this.b = this;
            }

            @Override // oj6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                rod rodVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(rodVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(rodVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(rodVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        x8bVar.setTextSize(1, 16.0f);
        x8bVar.setGravity(qo6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(an.M(60.0f));
        } else {
            x8bVar.setLines(1);
            x8bVar.setMaxLines(1);
            x8bVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        x8bVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        x8bVar.setImportantForAccessibility(2);
        x8bVar.setPadding(an.M(6.0f), an.M(2.0f), an.M(6.0f), an.M(5.0f));
        float f = i - 6;
        addView(x8bVar, tzg.d(-2, -2.0f, qo6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        qod qodVar = new qod(this, context, krdVar, (byte) 0);
        this.b = qodVar;
        qodVar.setOnLinkLongPressListener(new oj6(this) { // from class: pod
            public final /* synthetic */ rod b;

            {
                this.b = this;
            }

            @Override // oj6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                rod rodVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(rodVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(rodVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(rodVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(an.M(60.0f));
        } else {
            qodVar.setLines(1);
            qodVar.setSingleLine(true);
        }
        qodVar.setTextSize(1, 13.0f);
        qodVar.setGravity(qo6.a0 ? 5 : 3);
        qodVar.setImportantForAccessibility(2);
        qodVar.setEllipsize(truncateAt);
        qodVar.setPadding(0, an.M(1.0f), 0, an.M(6.0f));
        boolean z4 = qo6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(qodVar, tzg.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(qodVar, tzg.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        qod qodVar2 = new qod(this, context, krdVar, (byte) 1);
        this.c = qodVar2;
        qodVar2.setOnLinkLongPressListener(new oj6(this) { // from class: pod
            public final /* synthetic */ rod b;

            {
                this.b = this;
            }

            @Override // oj6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                rod rodVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(rodVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(rodVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(rodVar.b);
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
            qodVar2.setLines(1);
            qodVar2.setSingleLine(true);
        }
        qodVar2.setTextSize(1, 13.0f);
        qodVar2.setGravity(qo6.a0 ? 3 : 5);
        qodVar2.setImportantForAccessibility(2);
        qodVar2.setEllipsize(truncateAt);
        qodVar2.setPadding(0, an.M(1.0f), 0, an.M(6.0f));
        boolean z5 = qo6.a0;
        if (z) {
            float f4 = i;
            addView(qodVar2, tzg.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(qodVar2, tzg.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, tzg.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (qo6.a0 || drawable == null) ? an.M(23.0f) : an.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = an.M(48.0f);
            int i = ord.c6;
            krd krdVar = this.n;
            e4a g0 = ord.g0(M, 0, ord.u0(i, krdVar));
            msd M2 = qsd.M(i);
            imageView.setBackground(g0);
            qsd.j(imageView, g0, null, M2, krdVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = an.M(23.0f) + (drawable != null ? an.M(48.0f) : 0);
        boolean z = qo6.a0;
        x8b x8bVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) x8bVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) x8bVar.getLayoutParams()).rightMargin = M3;
        }
        x8bVar.requestLayout();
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
        qod qodVar = this.c;
        qodVar.setVisibility(0);
        qodVar.setText(str2);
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
            krd krdVar = this.n;
            Paint c = krdVar != null ? krdVar.c("paintDivider") : ord.h0;
            if (c == null) {
                c = ord.h0;
            }
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
        qod qodVar = this.b;
        boolean z = qodVar.b(x - qodVar.getLeft(), ((int) motionEvent.getY()) - qodVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            x8b x8bVar = this.a;
            z = x8bVar.a(x2 - x8bVar.getLeft(), ((int) motionEvent.getY()) - x8bVar.getTop()) != null;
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

    @Override // hrd
    public final void updateColors() {
        int i = ord.Rc;
        krd krdVar = this.n;
        int a = a(ord.u0(i, krdVar));
        x8b x8bVar = this.a;
        x8bVar.setLinkTextColor(a);
        x8bVar.setTextColor(ord.u0(ord.A6, krdVar));
        x8bVar.invalidate();
        int a2 = a(ord.u0(i, krdVar));
        qod qodVar = this.b;
        qodVar.setLinkTextColor(a2);
        int i2 = ord.t6;
        qodVar.setTextColor(ord.u0(i2, krdVar));
        this.c.setTextColor(ord.u0(i2, krdVar));
        qodVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    public rod(krd krdVar, Context context, boolean z) {
        this(23, krdVar, context, z, false);
    }
}
