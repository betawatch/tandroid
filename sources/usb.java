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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class usb extends FrameLayout implements kvb {
    public final hxa a;
    public final tsb b;
    public final tsb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final nvb n;

    public usb(int i, nvb nvbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = nvbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        hxa hxaVar = new hxa(nvbVar, context, true);
        this.a = hxaVar;
        hxaVar.setOnLinkLongPressListener(new cb6(this) { // from class: ssb
            public final /* synthetic */ usb b;

            {
                this.b = this;
            }

            @Override // cb6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                usb usbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(usbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(usbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(usbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        hxaVar.setTextSize(1, 16.0f);
        hxaVar.setGravity(fg6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(ul.M(60.0f));
        } else {
            hxaVar.setLines(1);
            hxaVar.setMaxLines(1);
            hxaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        hxaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        hxaVar.setImportantForAccessibility(2);
        hxaVar.setPadding(ul.M(6.0f), ul.M(2.0f), ul.M(6.0f), ul.M(5.0f));
        float f = i - 6;
        addView(hxaVar, n0f.d(-2, -2.0f, fg6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        tsb tsbVar = new tsb(this, context, nvbVar, (byte) 0);
        this.b = tsbVar;
        tsbVar.setOnLinkLongPressListener(new cb6(this) { // from class: ssb
            public final /* synthetic */ usb b;

            {
                this.b = this;
            }

            @Override // cb6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                usb usbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(usbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(usbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(usbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(ul.M(60.0f));
        } else {
            tsbVar.setLines(1);
            tsbVar.setSingleLine(true);
        }
        tsbVar.setTextSize(1, 13.0f);
        tsbVar.setGravity(fg6.a0 ? 5 : 3);
        tsbVar.setImportantForAccessibility(2);
        tsbVar.setEllipsize(truncateAt);
        tsbVar.setPadding(0, ul.M(1.0f), 0, ul.M(6.0f));
        boolean z4 = fg6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(tsbVar, n0f.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(tsbVar, n0f.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        tsb tsbVar2 = new tsb(this, context, nvbVar, (byte) 1);
        this.c = tsbVar2;
        tsbVar2.setOnLinkLongPressListener(new cb6(this) { // from class: ssb
            public final /* synthetic */ usb b;

            {
                this.b = this;
            }

            @Override // cb6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                usb usbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(usbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(usbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(usbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(ul.M(60.0f));
        } else {
            tsbVar2.setLines(1);
            tsbVar2.setSingleLine(true);
        }
        tsbVar2.setTextSize(1, 13.0f);
        tsbVar2.setGravity(fg6.a0 ? 3 : 5);
        tsbVar2.setImportantForAccessibility(2);
        tsbVar2.setEllipsize(truncateAt);
        tsbVar2.setPadding(0, ul.M(1.0f), 0, ul.M(6.0f));
        boolean z5 = fg6.a0;
        if (z) {
            float f4 = i;
            addView(tsbVar2, n0f.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(tsbVar2, n0f.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n0f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (fg6.a0 || drawable == null) ? ul.M(23.0f) : ul.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = ul.M(48.0f);
            int i = svb.i6;
            nvb nvbVar = this.n;
            kg0 h0 = svb.h0(M, 0, svb.w0(i, nvbVar));
            mwb M2 = qwb.M(i);
            imageView.setBackground(h0);
            qwb.j(imageView, h0, null, M2, nvbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = ul.M(23.0f) + (drawable != null ? ul.M(48.0f) : 0);
        boolean z = fg6.a0;
        hxa hxaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) hxaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) hxaVar.getLayoutParams()).rightMargin = M3;
        }
        hxaVar.requestLayout();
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
        tsb tsbVar = this.c;
        tsbVar.setVisibility(0);
        tsbVar.setText(str2);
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
            nvb nvbVar = this.n;
            Paint e = nvbVar != null ? nvbVar.e("paintDivider") : svb.j0;
            if (e == null) {
                e = svb.j0;
            }
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(20.0f) : 0), getMeasuredHeight() - 1, e);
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
            i2 = View.MeasureSpec.makeMeasureSpec(ul.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        tsb tsbVar = this.b;
        boolean z = tsbVar.b(x - tsbVar.getLeft(), ((int) motionEvent.getY()) - tsbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            hxa hxaVar = this.a;
            z = hxaVar.a(x2 - hxaVar.getLeft(), ((int) motionEvent.getY()) - hxaVar.getTop()) != null;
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

    @Override // kvb
    public final void updateColors() {
        int i = svb.Xc;
        nvb nvbVar = this.n;
        int a = a(svb.w0(i, nvbVar));
        hxa hxaVar = this.a;
        hxaVar.setLinkTextColor(a);
        hxaVar.setTextColor(svb.w0(svb.G6, nvbVar));
        hxaVar.invalidate();
        int a2 = a(svb.w0(i, nvbVar));
        tsb tsbVar = this.b;
        tsbVar.setLinkTextColor(a2);
        int i2 = svb.z6;
        tsbVar.setTextColor(svb.w0(i2, nvbVar));
        this.c.setTextColor(svb.w0(i2, nvbVar));
        tsbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public usb(nvb nvbVar, Context context, boolean z) {
        this(23, nvbVar, context, z, false);
    }
}
