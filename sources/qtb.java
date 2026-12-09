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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class qtb extends FrameLayout implements fwb {
    public final dya a;
    public final ptb b;
    public final ptb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final iwb n;

    public qtb(int i, iwb iwbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = iwbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        dya dyaVar = new dya(iwbVar, context, true);
        this.a = dyaVar;
        dyaVar.setOnLinkLongPressListener(new hc6(this) { // from class: otb
            public final /* synthetic */ qtb b;

            {
                this.b = this;
            }

            @Override // hc6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                qtb qtbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(qtbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(qtbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(qtbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        dyaVar.setTextSize(1, 16.0f);
        dyaVar.setGravity(kh6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            dyaVar.setLines(1);
            dyaVar.setMaxLines(1);
            dyaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dyaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        dyaVar.setImportantForAccessibility(2);
        dyaVar.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(6.0f), bm.M(5.0f));
        float f = i - 6;
        addView(dyaVar, k1f.d(-2, -2.0f, kh6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        ptb ptbVar = new ptb(this, context, iwbVar, (byte) 0);
        this.b = ptbVar;
        ptbVar.setOnLinkLongPressListener(new hc6(this) { // from class: otb
            public final /* synthetic */ qtb b;

            {
                this.b = this;
            }

            @Override // hc6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                qtb qtbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(qtbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(qtbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(qtbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            ptbVar.setLines(1);
            ptbVar.setSingleLine(true);
        }
        ptbVar.setTextSize(1, 13.0f);
        ptbVar.setGravity(kh6.a0 ? 5 : 3);
        ptbVar.setImportantForAccessibility(2);
        ptbVar.setEllipsize(truncateAt);
        ptbVar.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z4 = kh6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(ptbVar, k1f.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(ptbVar, k1f.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        ptb ptbVar2 = new ptb(this, context, iwbVar, (byte) 1);
        this.c = ptbVar2;
        ptbVar2.setOnLinkLongPressListener(new hc6(this) { // from class: otb
            public final /* synthetic */ qtb b;

            {
                this.b = this;
            }

            @Override // hc6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                qtb qtbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(qtbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(qtbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(qtbVar.b);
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
            ptbVar2.setLines(1);
            ptbVar2.setSingleLine(true);
        }
        ptbVar2.setTextSize(1, 13.0f);
        ptbVar2.setGravity(kh6.a0 ? 3 : 5);
        ptbVar2.setImportantForAccessibility(2);
        ptbVar2.setEllipsize(truncateAt);
        ptbVar2.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z5 = kh6.a0;
        if (z) {
            float f4 = i;
            addView(ptbVar2, k1f.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(ptbVar2, k1f.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, k1f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (kh6.a0 || drawable == null) ? bm.M(23.0f) : bm.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = bm.M(48.0f);
            int i = nwb.i6;
            iwb iwbVar = this.n;
            pg0 h0 = nwb.h0(M, 0, nwb.w0(i, iwbVar));
            hxb M2 = lxb.M(i);
            imageView.setBackground(h0);
            lxb.j(imageView, h0, null, M2, iwbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = bm.M(23.0f) + (drawable != null ? bm.M(48.0f) : 0);
        boolean z = kh6.a0;
        dya dyaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) dyaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) dyaVar.getLayoutParams()).rightMargin = M3;
        }
        dyaVar.requestLayout();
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
        ptb ptbVar = this.c;
        ptbVar.setVisibility(0);
        ptbVar.setText(str2);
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
            iwb iwbVar = this.n;
            Paint e = iwbVar != null ? iwbVar.e("paintDivider") : nwb.j0;
            if (e == null) {
                e = nwb.j0;
            }
            canvas.drawLine(kh6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, e);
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
        ptb ptbVar = this.b;
        boolean z = ptbVar.b(x - ptbVar.getLeft(), ((int) motionEvent.getY()) - ptbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            dya dyaVar = this.a;
            z = dyaVar.a(x2 - dyaVar.getLeft(), ((int) motionEvent.getY()) - dyaVar.getTop()) != null;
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

    @Override // fwb
    public final void updateColors() {
        int i = nwb.Xc;
        iwb iwbVar = this.n;
        int a = a(nwb.w0(i, iwbVar));
        dya dyaVar = this.a;
        dyaVar.setLinkTextColor(a);
        dyaVar.setTextColor(nwb.w0(nwb.G6, iwbVar));
        dyaVar.invalidate();
        int a2 = a(nwb.w0(i, iwbVar));
        ptb ptbVar = this.b;
        ptbVar.setLinkTextColor(a2);
        int i2 = nwb.z6;
        ptbVar.setTextColor(nwb.w0(i2, iwbVar));
        this.c.setTextColor(nwb.w0(i2, iwbVar));
        ptbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public qtb(iwb iwbVar, Context context, boolean z) {
        this(23, iwbVar, context, z, false);
    }
}
