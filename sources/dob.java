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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class dob extends FrameLayout implements tqb {
    public final osa a;
    public final cob b;
    public final cob c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final wqb n;

    public dob(int i, wqb wqbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = wqbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        osa osaVar = new osa(wqbVar, context, true);
        this.a = osaVar;
        osaVar.setOnLinkLongPressListener(new m86(this) { // from class: bob
            public final /* synthetic */ dob b;

            {
                this.b = this;
            }

            @Override // m86
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                dob dobVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(dobVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(dobVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(dobVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        osaVar.setTextSize(1, 16.0f);
        osaVar.setGravity(nd6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(hm.L(60.0f));
        } else {
            osaVar.setLines(1);
            osaVar.setMaxLines(1);
            osaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        osaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        osaVar.setImportantForAccessibility(2);
        osaVar.setPadding(hm.L(6.0f), hm.L(2.0f), hm.L(6.0f), hm.L(5.0f));
        float f = i - 6;
        addView(osaVar, dve.d(-2, -2.0f, nd6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        cob cobVar = new cob(this, context, wqbVar, (byte) 0);
        this.b = cobVar;
        cobVar.setOnLinkLongPressListener(new m86(this) { // from class: bob
            public final /* synthetic */ dob b;

            {
                this.b = this;
            }

            @Override // m86
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                dob dobVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(dobVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(dobVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(dobVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(hm.L(60.0f));
        } else {
            cobVar.setLines(1);
            cobVar.setSingleLine(true);
        }
        cobVar.setTextSize(1, 13.0f);
        cobVar.setGravity(nd6.a0 ? 5 : 3);
        cobVar.setImportantForAccessibility(2);
        cobVar.setEllipsize(truncateAt);
        cobVar.setPadding(0, hm.L(1.0f), 0, hm.L(6.0f));
        boolean z4 = nd6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(cobVar, dve.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(cobVar, dve.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        cob cobVar2 = new cob(this, context, wqbVar, (byte) 1);
        this.c = cobVar2;
        cobVar2.setOnLinkLongPressListener(new m86(this) { // from class: bob
            public final /* synthetic */ dob b;

            {
                this.b = this;
            }

            @Override // m86
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                dob dobVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(dobVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(dobVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(dobVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(hm.L(60.0f));
        } else {
            cobVar2.setLines(1);
            cobVar2.setSingleLine(true);
        }
        cobVar2.setTextSize(1, 13.0f);
        cobVar2.setGravity(nd6.a0 ? 3 : 5);
        cobVar2.setImportantForAccessibility(2);
        cobVar2.setEllipsize(truncateAt);
        cobVar2.setPadding(0, hm.L(1.0f), 0, hm.L(6.0f));
        boolean z5 = nd6.a0;
        if (z) {
            float f4 = i;
            addView(cobVar2, dve.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(cobVar2, dve.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, dve.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (nd6.a0 || drawable == null) ? hm.L(23.0f) : hm.L(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int L = hm.L(48.0f);
            int i = brb.i6;
            wqb wqbVar = this.n;
            hg0 h0 = brb.h0(L, 0, brb.v0(i, wqbVar));
            wrb M = asb.M(i);
            imageView.setBackground(h0);
            asb.j(imageView, h0, null, M, wqbVar);
            imageView.setImportantForAccessibility(1);
        }
        int L2 = hm.L(23.0f) + (drawable != null ? hm.L(48.0f) : 0);
        boolean z = nd6.a0;
        osa osaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) osaVar.getLayoutParams()).leftMargin = L2;
        } else {
            ((ViewGroup.MarginLayoutParams) osaVar.getLayoutParams()).rightMargin = L2;
        }
        osaVar.requestLayout();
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
        cob cobVar = this.c;
        cobVar.setVisibility(0);
        cobVar.setText(str2);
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
            wqb wqbVar = this.n;
            Paint d = wqbVar != null ? wqbVar.d("paintDivider") : brb.j0;
            if (d == null) {
                d = brb.j0;
            }
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(20.0f) : 0), getMeasuredHeight() - 1, d);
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
            i2 = View.MeasureSpec.makeMeasureSpec(hm.L(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        cob cobVar = this.b;
        boolean z = cobVar.b(x - cobVar.getLeft(), ((int) motionEvent.getY()) - cobVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            osa osaVar = this.a;
            z = osaVar.a(x2 - osaVar.getLeft(), ((int) motionEvent.getY()) - osaVar.getTop()) != null;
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

    @Override // tqb
    public final void updateColors() {
        int i = brb.Xc;
        wqb wqbVar = this.n;
        int a = a(brb.v0(i, wqbVar));
        osa osaVar = this.a;
        osaVar.setLinkTextColor(a);
        osaVar.setTextColor(brb.v0(brb.G6, wqbVar));
        osaVar.invalidate();
        int a2 = a(brb.v0(i, wqbVar));
        cob cobVar = this.b;
        cobVar.setLinkTextColor(a2);
        int i2 = brb.z6;
        cobVar.setTextColor(brb.v0(i2, wqbVar));
        this.c.setTextColor(brb.v0(i2, wqbVar));
        cobVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public dob(wqb wqbVar, Context context, boolean z) {
        this(23, wqbVar, context, z, false);
    }
}
