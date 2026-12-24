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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class m5c extends FrameLayout implements e8c {
    public final e9b a;
    public final l5c b;
    public final l5c c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final h8c n;

    public m5c(int i, h8c h8cVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = h8cVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        e9b e9bVar = new e9b(h8cVar, context, true);
        this.a = e9bVar;
        e9bVar.setOnLinkLongPressListener(new uj6(this) { // from class: k5c
            public final /* synthetic */ m5c b;

            {
                this.b = this;
            }

            @Override // uj6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                m5c m5cVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(m5cVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(m5cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(m5cVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        e9bVar.setTextSize(1, 16.0f);
        e9bVar.setGravity(xo6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(cn.M(60.0f));
        } else {
            e9bVar.setLines(1);
            e9bVar.setMaxLines(1);
            e9bVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        e9bVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        e9bVar.setImportantForAccessibility(2);
        e9bVar.setPadding(cn.M(6.0f), cn.M(2.0f), cn.M(6.0f), cn.M(5.0f));
        float f = i - 6;
        addView(e9bVar, mgf.d(-2, -2.0f, xo6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        l5c l5cVar = new l5c(this, context, h8cVar, (byte) 0);
        this.b = l5cVar;
        l5cVar.setOnLinkLongPressListener(new uj6(this) { // from class: k5c
            public final /* synthetic */ m5c b;

            {
                this.b = this;
            }

            @Override // uj6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                m5c m5cVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(m5cVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(m5cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(m5cVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(cn.M(60.0f));
        } else {
            l5cVar.setLines(1);
            l5cVar.setSingleLine(true);
        }
        l5cVar.setTextSize(1, 13.0f);
        l5cVar.setGravity(xo6.a0 ? 5 : 3);
        l5cVar.setImportantForAccessibility(2);
        l5cVar.setEllipsize(truncateAt);
        l5cVar.setPadding(0, cn.M(1.0f), 0, cn.M(6.0f));
        boolean z4 = xo6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(l5cVar, mgf.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(l5cVar, mgf.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        l5c l5cVar2 = new l5c(this, context, h8cVar, (byte) 1);
        this.c = l5cVar2;
        l5cVar2.setOnLinkLongPressListener(new uj6(this) { // from class: k5c
            public final /* synthetic */ m5c b;

            {
                this.b = this;
            }

            @Override // uj6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                m5c m5cVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(m5cVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(m5cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(m5cVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(cn.M(60.0f));
        } else {
            l5cVar2.setLines(1);
            l5cVar2.setSingleLine(true);
        }
        l5cVar2.setTextSize(1, 13.0f);
        l5cVar2.setGravity(xo6.a0 ? 3 : 5);
        l5cVar2.setImportantForAccessibility(2);
        l5cVar2.setEllipsize(truncateAt);
        l5cVar2.setPadding(0, cn.M(1.0f), 0, cn.M(6.0f));
        boolean z5 = xo6.a0;
        if (z) {
            float f4 = i;
            addView(l5cVar2, mgf.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(l5cVar2, mgf.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, mgf.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (xo6.a0 || drawable == null) ? cn.M(23.0f) : cn.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = cn.M(48.0f);
            int i = l8c.c6;
            h8c h8cVar = this.n;
            l4a g0 = l8c.g0(M, 0, l8c.u0(i, h8cVar));
            j9c M2 = n9c.M(i);
            imageView.setBackground(g0);
            n9c.j(imageView, g0, null, M2, h8cVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = cn.M(23.0f) + (drawable != null ? cn.M(48.0f) : 0);
        boolean z = xo6.a0;
        e9b e9bVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) e9bVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) e9bVar.getLayoutParams()).rightMargin = M3;
        }
        e9bVar.requestLayout();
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
        l5c l5cVar = this.c;
        l5cVar.setVisibility(0);
        l5cVar.setText(str2);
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
            h8c h8cVar = this.n;
            Paint c = h8cVar != null ? h8cVar.c("paintDivider") : l8c.h0;
            if (c == null) {
                c = l8c.h0;
            }
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
            i2 = View.MeasureSpec.makeMeasureSpec(cn.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        l5c l5cVar = this.b;
        boolean z = l5cVar.b(x - l5cVar.getLeft(), ((int) motionEvent.getY()) - l5cVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            e9b e9bVar = this.a;
            z = e9bVar.a(x2 - e9bVar.getLeft(), ((int) motionEvent.getY()) - e9bVar.getTop()) != null;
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

    @Override // e8c
    public final void updateColors() {
        int i = l8c.Rc;
        h8c h8cVar = this.n;
        int a = a(l8c.u0(i, h8cVar));
        e9b e9bVar = this.a;
        e9bVar.setLinkTextColor(a);
        e9bVar.setTextColor(l8c.u0(l8c.A6, h8cVar));
        e9bVar.invalidate();
        int a2 = a(l8c.u0(i, h8cVar));
        l5c l5cVar = this.b;
        l5cVar.setLinkTextColor(a2);
        int i2 = l8c.t6;
        l5cVar.setTextColor(l8c.u0(i2, h8cVar));
        this.c.setTextColor(l8c.u0(i2, h8cVar));
        l5cVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public m5c(h8c h8cVar, Context context, boolean z) {
        this(23, h8cVar, context, z, false);
    }
}
