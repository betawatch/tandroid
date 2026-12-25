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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class g4c extends FrameLayout implements w6c {
    public final f8b a;
    public final f4c b;
    public final f4c c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final z6c n;

    public g4c(int i, z6c z6cVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = z6cVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        f8b f8bVar = new f8b(z6cVar, context, true);
        this.a = f8bVar;
        f8bVar.setOnLinkLongPressListener(new sj6(this) { // from class: e4c
            public final /* synthetic */ g4c b;

            {
                this.b = this;
            }

            @Override // sj6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                g4c g4cVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(g4cVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(g4cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(g4cVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        f8bVar.setTextSize(1, 16.0f);
        f8bVar.setGravity(uo6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(cn.M(60.0f));
        } else {
            f8bVar.setLines(1);
            f8bVar.setMaxLines(1);
            f8bVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        f8bVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        f8bVar.setImportantForAccessibility(2);
        f8bVar.setPadding(cn.M(6.0f), cn.M(2.0f), cn.M(6.0f), cn.M(5.0f));
        float f = i - 6;
        addView(f8bVar, eff.d(-2, -2.0f, uo6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        f4c f4cVar = new f4c(this, context, z6cVar, (byte) 0);
        this.b = f4cVar;
        f4cVar.setOnLinkLongPressListener(new sj6(this) { // from class: e4c
            public final /* synthetic */ g4c b;

            {
                this.b = this;
            }

            @Override // sj6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                g4c g4cVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(g4cVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(g4cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(g4cVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(cn.M(60.0f));
        } else {
            f4cVar.setLines(1);
            f4cVar.setSingleLine(true);
        }
        f4cVar.setTextSize(1, 13.0f);
        f4cVar.setGravity(uo6.a0 ? 5 : 3);
        f4cVar.setImportantForAccessibility(2);
        f4cVar.setEllipsize(truncateAt);
        f4cVar.setPadding(0, cn.M(1.0f), 0, cn.M(6.0f));
        boolean z4 = uo6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(f4cVar, eff.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(f4cVar, eff.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        f4c f4cVar2 = new f4c(this, context, z6cVar, (byte) 1);
        this.c = f4cVar2;
        f4cVar2.setOnLinkLongPressListener(new sj6(this) { // from class: e4c
            public final /* synthetic */ g4c b;

            {
                this.b = this;
            }

            @Override // sj6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                g4c g4cVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(g4cVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(g4cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(g4cVar.b);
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
            f4cVar2.setLines(1);
            f4cVar2.setSingleLine(true);
        }
        f4cVar2.setTextSize(1, 13.0f);
        f4cVar2.setGravity(uo6.a0 ? 3 : 5);
        f4cVar2.setImportantForAccessibility(2);
        f4cVar2.setEllipsize(truncateAt);
        f4cVar2.setPadding(0, cn.M(1.0f), 0, cn.M(6.0f));
        boolean z5 = uo6.a0;
        if (z) {
            float f4 = i;
            addView(f4cVar2, eff.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(f4cVar2, eff.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, eff.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (uo6.a0 || drawable == null) ? cn.M(23.0f) : cn.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = cn.M(48.0f);
            int i = d7c.c6;
            z6c z6cVar = this.n;
            k3a g0 = d7c.g0(M, 0, d7c.u0(i, z6cVar));
            b8c M2 = f8c.M(i);
            imageView.setBackground(g0);
            f8c.j(imageView, g0, null, M2, z6cVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = cn.M(23.0f) + (drawable != null ? cn.M(48.0f) : 0);
        boolean z = uo6.a0;
        f8b f8bVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) f8bVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) f8bVar.getLayoutParams()).rightMargin = M3;
        }
        f8bVar.requestLayout();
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
        f4c f4cVar = this.c;
        f4cVar.setVisibility(0);
        f4cVar.setText(str2);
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
            z6c z6cVar = this.n;
            Paint c = z6cVar != null ? z6cVar.c("paintDivider") : d7c.h0;
            if (c == null) {
                c = d7c.h0;
            }
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
        f4c f4cVar = this.b;
        boolean z = f4cVar.b(x - f4cVar.getLeft(), ((int) motionEvent.getY()) - f4cVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            f8b f8bVar = this.a;
            z = f8bVar.a(x2 - f8bVar.getLeft(), ((int) motionEvent.getY()) - f8bVar.getTop()) != null;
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

    @Override // w6c
    public final void updateColors() {
        int i = d7c.Rc;
        z6c z6cVar = this.n;
        int a = a(d7c.u0(i, z6cVar));
        f8b f8bVar = this.a;
        f8bVar.setLinkTextColor(a);
        f8bVar.setTextColor(d7c.u0(d7c.A6, z6cVar));
        f8bVar.invalidate();
        int a2 = a(d7c.u0(i, z6cVar));
        f4c f4cVar = this.b;
        f4cVar.setLinkTextColor(a2);
        int i2 = d7c.t6;
        f4cVar.setTextColor(d7c.u0(i2, z6cVar));
        this.c.setTextColor(d7c.u0(i2, z6cVar));
        f4cVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public g4c(z6c z6cVar, Context context, boolean z) {
        this(23, z6cVar, context, z, false);
    }
}
