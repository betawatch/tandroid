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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class l3c extends FrameLayout implements c6c {
    public final h7b a;
    public final k3c b;
    public final k3c c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final f6c n;

    public l3c(int i, f6c f6cVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = f6cVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        h7b h7bVar = new h7b(f6cVar, context, true);
        this.a = h7bVar;
        h7bVar.setOnLinkLongPressListener(new li6(this) { // from class: j3c
            public final /* synthetic */ l3c b;

            {
                this.b = this;
            }

            @Override // li6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                l3c l3cVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(l3cVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(l3cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(l3cVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        h7bVar.setTextSize(1, 16.0f);
        h7bVar.setGravity(on6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(cm.M(60.0f));
        } else {
            h7bVar.setLines(1);
            h7bVar.setMaxLines(1);
            h7bVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        h7bVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        h7bVar.setImportantForAccessibility(2);
        h7bVar.setPadding(cm.M(6.0f), cm.M(2.0f), cm.M(6.0f), cm.M(5.0f));
        float f = i - 6;
        addView(h7bVar, zdf.d(-2, -2.0f, on6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        k3c k3cVar = new k3c(this, context, f6cVar, (byte) 0);
        this.b = k3cVar;
        k3cVar.setOnLinkLongPressListener(new li6(this) { // from class: j3c
            public final /* synthetic */ l3c b;

            {
                this.b = this;
            }

            @Override // li6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                l3c l3cVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(l3cVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(l3cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(l3cVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(cm.M(60.0f));
        } else {
            k3cVar.setLines(1);
            k3cVar.setSingleLine(true);
        }
        k3cVar.setTextSize(1, 13.0f);
        k3cVar.setGravity(on6.a0 ? 5 : 3);
        k3cVar.setImportantForAccessibility(2);
        k3cVar.setEllipsize(truncateAt);
        k3cVar.setPadding(0, cm.M(1.0f), 0, cm.M(6.0f));
        boolean z4 = on6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(k3cVar, zdf.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(k3cVar, zdf.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        k3c k3cVar2 = new k3c(this, context, f6cVar, (byte) 1);
        this.c = k3cVar2;
        k3cVar2.setOnLinkLongPressListener(new li6(this) { // from class: j3c
            public final /* synthetic */ l3c b;

            {
                this.b = this;
            }

            @Override // li6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                l3c l3cVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(l3cVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(l3cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(l3cVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(cm.M(60.0f));
        } else {
            k3cVar2.setLines(1);
            k3cVar2.setSingleLine(true);
        }
        k3cVar2.setTextSize(1, 13.0f);
        k3cVar2.setGravity(on6.a0 ? 3 : 5);
        k3cVar2.setImportantForAccessibility(2);
        k3cVar2.setEllipsize(truncateAt);
        k3cVar2.setPadding(0, cm.M(1.0f), 0, cm.M(6.0f));
        boolean z5 = on6.a0;
        if (z) {
            float f4 = i;
            addView(k3cVar2, zdf.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(k3cVar2, zdf.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, zdf.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (on6.a0 || drawable == null) ? cm.M(23.0f) : cm.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = cm.M(48.0f);
            int i = j6c.c6;
            f6c f6cVar = this.n;
            w2a f0 = j6c.f0(M, 0, j6c.u0(i, f6cVar));
            i7c M2 = m7c.M(i);
            imageView.setBackground(f0);
            m7c.j(imageView, f0, null, M2, f6cVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = cm.M(23.0f) + (drawable != null ? cm.M(48.0f) : 0);
        boolean z = on6.a0;
        h7b h7bVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) h7bVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) h7bVar.getLayoutParams()).rightMargin = M3;
        }
        h7bVar.requestLayout();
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
        k3c k3cVar = this.c;
        k3cVar.setVisibility(0);
        k3cVar.setText(str2);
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
            f6c f6cVar = this.n;
            Paint c = f6cVar != null ? f6cVar.c("paintDivider") : j6c.h0;
            if (c == null) {
                c = j6c.h0;
            }
            canvas.drawLine(on6.a0 ? 0.0f : cm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
            i2 = View.MeasureSpec.makeMeasureSpec(cm.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        k3c k3cVar = this.b;
        boolean z = k3cVar.b(x - k3cVar.getLeft(), ((int) motionEvent.getY()) - k3cVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            h7b h7bVar = this.a;
            z = h7bVar.a(x2 - h7bVar.getLeft(), ((int) motionEvent.getY()) - h7bVar.getTop()) != null;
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

    @Override // c6c
    public final void updateColors() {
        int i = j6c.Rc;
        f6c f6cVar = this.n;
        int a = a(j6c.u0(i, f6cVar));
        h7b h7bVar = this.a;
        h7bVar.setLinkTextColor(a);
        h7bVar.setTextColor(j6c.u0(j6c.A6, f6cVar));
        h7bVar.invalidate();
        int a2 = a(j6c.u0(i, f6cVar));
        k3c k3cVar = this.b;
        k3cVar.setLinkTextColor(a2);
        int i2 = j6c.t6;
        k3cVar.setTextColor(j6c.u0(i2, f6cVar));
        this.c.setTextColor(j6c.u0(i2, f6cVar));
        k3cVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public l3c(f6c f6cVar, Context context, boolean z) {
        this(23, f6cVar, context, z, false);
    }
}
