// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gnb extends FrameLayout implements e8c {
    public final TextView H;
    public final TextView I;
    public final q19 J;
    public final ImageView K;
    public AnimatorSet L;
    public final byte a;
    public final wi9 b;
    public final TextView c;
    public final yg0 d;
    public final fl2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: Multi-variable type inference failed */
    public gnb(Context context, int i) {
        super(context);
        float f;
        this.w = new Rect();
        this.a = i;
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.setAspectFit(true);
        yg0Var.setLayerNum(1);
        boolean z = xo6.a0;
        addView(yg0Var, mgf.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 13.0f, 9.0f, z ? 13.0f : 0.0f, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i2 = l8c.Ei;
                l4a d0 = l8c.d0(l8c.v0(null, i2, false), 1, -1);
                j9c M = n9c.M(i2);
                imageView.setBackground(d0);
                n9c.j(imageView, d0, null, M, null);
            }
            if (i == 1) {
                int i3 = l8c.Di;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                n9c.s(imageView, i3, null, mode);
                imageView.setImageResource(R.drawable.msg_actions);
                imageView.setContentDescription(xo6.M0(2131754834, null));
                addView(imageView, mgf.e(40, 40, (xo6.a0 ? 3 : 5) | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(R.drawable.list_reorder);
                n9c.s(imageView2, i3, null, mode);
                addView(imageView2, mgf.h(58.0f, 58.0f, 8388613));
                fl2 fl2Var = new fl2(21, null, context);
                this.e = fl2Var;
                fl2Var.b(-1, l8c.X5, l8c.e7);
                fl2Var.setDrawUnchecked(false);
                fl2Var.setDrawBackgroundAsArc(3);
                addView(fl2Var, mgf.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                n9c.s(imageView, l8c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.floating_check);
                boolean z2 = xo6.a0;
                addView(imageView, mgf.d(40, 40.0f, (z2 ? 3 : 5) | 48, z2 ? 10 : 0, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setText(xo6.M0(2131754479, null));
        n9c.X(textView, l8c.Bi, null);
        int i4 = l8c.xi;
        int v0 = l8c.v0(null, i4, false);
        int i5 = l8c.zi;
        l4a d = d8c.d(v0, l8c.v0(null, i5, false), 14.0f);
        j9c M2 = n9c.M(i4);
        j9c M3 = n9c.M(i5);
        textView.setBackground(d);
        n9c.j(textView, d, M2, M3, null);
        textView.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        byte b = 17;
        textView.setGravity(17);
        textView.setOnClickListener(new q30(this, (byte) 16));
        frameLayout.addView(textView, mgf.h(-2.0f, 28.0f, (xo6.a0 ? 3 : 5) | 16));
        anf.a(textView);
        TextView textView2 = new TextView(context);
        this.I = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setText(xo6.M0(2131744305, null));
        n9c.X(textView2, l8c.Ai, null);
        l4a d2 = d8c.d(0, l8c.v0(null, i4, false) & 452984831, 14.0f);
        j9c g = n9c.g(i4, 26);
        textView2.setBackground(d2);
        n9c.j(textView2, d2, null, g, null);
        textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new q30(this, (byte) 16));
        frameLayout.addView(textView2, mgf.i(-2.0f, 32.0f, (xo6.a0 ? 3 : 5) | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        anf.a(textView2);
        q19 q19Var = new q19(cn.M(4.0f), null, context, false);
        this.J = q19Var;
        q19Var.setIcon(R.raw.unlock_icon);
        q19Var.b(xo6.M0(2131743322, null), new q30(this, (byte) 16), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q19Var.getIconView().getLayoutParams();
            f = 8.0f;
            try {
                marginLayoutParams.leftMargin = cn.M(1.0f);
                marginLayoutParams.topMargin = cn.M(1.0f);
                int M4 = cn.M(20.0f);
                marginLayoutParams.height = M4;
                marginLayoutParams.width = M4;
                ((ViewGroup.MarginLayoutParams) q19Var.getTextView().getLayoutParams()).leftMargin = cn.M(3.0f);
                q19Var.getChildAt(0).setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            f = 8.0f;
        }
        this.y.addView(this.J, mgf.h(-2.0f, 28.0f, (xo6.a0 ? 3 : 5) | 16));
        anf.a(this.J);
        this.y.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        addView(this.y, mgf.d(-2, -1.0f, xo6.a0 ? 3 : 5, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new rxa(this, b));
        wi9 wi9Var = new wi9(context, (byte) 4);
        this.b = wi9Var;
        j38.i(wi9Var);
        n9c.X(wi9Var, l8c.A6, null);
        wi9Var.setTextSize(1, 16.0f);
        wi9Var.setTypeface(cn.o());
        wi9Var.setLines(1);
        wi9Var.setMaxLines(1);
        wi9Var.setSingleLine(true);
        wi9Var.setEllipsize(TextUtils.TruncateAt.END);
        wi9Var.setGravity(mgf.y());
        addView(wi9Var, mgf.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        n9c.X(textView3, l8c.t6, null);
        j19.x(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(mgf.y());
        addView(textView3, mgf.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.K = imageView3;
            imageView3.setImageResource(R.drawable.msg_close);
            imageView3.setPadding(cn.M(f), cn.M(f), cn.M(f), cn.M(f));
            n9c.s(imageView3, l8c.s6, null, PorterDuff.Mode.SRC_IN);
            int i6 = l8c.c6;
            l4a d02 = l8c.d0(l8c.v0(null, i6, false), 1, -1);
            j9c M5 = n9c.M(i6);
            imageView3.setBackground(d02);
            n9c.j(imageView3, d02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = xo6.a0;
            addView(imageView3, mgf.d(-2, -2.0f, (z3 ? 3 : 5) | 16, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
        }
        e(0);
    }

    public final boolean a() {
        byte b = this.a;
        if (b == 1) {
            return this.e.a.q;
        }
        if (b == 3) {
            if (this.h.getVisibility() != 0) {
                return false;
            }
        } else if (!this.x || this.y.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.g6));
    }

    public final void b(boolean z, boolean z2) {
        byte b = this.a;
        if (b == 1) {
            this.e.a(z, z2);
            return;
        }
        if (b == 3) {
            ImageView imageView = this.h;
            if (z2) {
                imageView.animate().cancel();
                imageView.animate().setListener(new enb(this, z, (byte) 0)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
                return;
            }
            imageView.setVisibility(z ? 0 : 4);
            if (z) {
                imageView.setAlpha(1.0f);
                imageView.setScaleX(1.0f);
                imageView.setScaleY(1.0f);
                return;
            } else {
                imageView.setAlpha(0.0f);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                return;
            }
        }
        if (this.x) {
            FrameLayout frameLayout = this.y;
            if (z2) {
                frameLayout.animate().cancel();
                frameLayout.animate().setListener(new enb(this, z, (byte) 1)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
                return;
            }
            frameLayout.setVisibility(z ? 0 : 4);
            if (z) {
                frameLayout.setAlpha(1.0f);
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(1.0f);
            } else {
                frameLayout.setAlpha(0.0f);
                frameLayout.setScaleX(0.1f);
                frameLayout.setScaleY(0.1f);
            }
        }
    }

    public final void c(final boolean z) {
        float f;
        final byte b = 1;
        if (this.a == 1) {
            float f2 = 0.0f;
            float f3 = 1.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            final byte b2 = 2;
            final byte b3 = 0;
            float[] fArr = {f, f2};
            float f4 = 0.66f;
            if (z) {
                f3 = 0.66f;
                f4 = 1.0f;
            }
            float[] fArr2 = {f4, f3};
            ImageView imageView = this.n;
            imageView.setVisibility(0);
            ViewPropertyAnimator duration = imageView.animate().alpha(fArr[0]).scaleX(fArr2[0]).scaleY(fArr2[0]).setDuration(200L);
            m93 m93Var = zz3.a;
            duration.setInterpolator(m93Var).withEndAction(new Runnable(this) { // from class: dnb
                public final /* synthetic */ gnb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    boolean z2 = z;
                    gnb gnbVar = this.b;
                    switch (b4) {
                        case 0:
                            if (!z2) {
                                gnbVar.n.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (z2) {
                                gnbVar.y.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (z2) {
                                gnbVar.h.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(m93Var).withEndAction(new Runnable(this) { // from class: dnb
                    public final /* synthetic */ gnb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        boolean z2 = z;
                        gnb gnbVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    gnbVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    gnbVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    gnbVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            } else {
                ImageView imageView2 = this.h;
                imageView2.setVisibility(0);
                imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(m93Var).withEndAction(new Runnable(this) { // from class: dnb
                    public final /* synthetic */ gnb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        boolean z2 = z;
                        gnb gnbVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    gnbVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    gnbVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    gnbVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            }
        }
    }

    public final void d(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
        TLRPC.Document document;
        this.f = z;
        this.r = tL_messages_stickerSet;
        this.s = z2;
        yg0 yg0Var = this.d;
        yg0Var.setVisibility(0);
        wi9 wi9Var = this.b;
        wi9Var.setTranslationY(0.0f);
        wi9Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            wi9Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            yg0Var.setAlpha(0.5f);
        } else {
            wi9Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            yg0Var.setAlpha(1.0f);
        }
        boolean z4 = tL_messages_stickerSet.set.emojis;
        this.x = z4;
        this.y.setVisibility(z4 ? 0 : 8);
        this.h.setVisibility(this.x ? 8 : 0);
        yg0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        if (arrayList == null || arrayList.isEmpty()) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            textView.setText(xo6.G(0, tL_messages_stickerSet2.set.emojis ? "EmojiCount" : "Stickers", new Object[0]));
            yg0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                rn.g(hwc.w0).b(tL_messages_stickerSet2.set.thumb_document_id, new vh7(this, (byte) 2));
            }
        } else {
            textView.setText(xo6.G(arrayList.size(), this.x ? "EmojiCount" : "Stickers", new Object[0]));
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    document = null;
                    break;
                }
                document = arrayList.get(i);
                if (document != null && document.id == tL_messages_stickerSet.set.thumb_document_id) {
                    break;
                } else {
                    i++;
                }
            }
            if (document == null) {
                document = arrayList.get(0);
            }
            TLRPC.Document document2 = document;
            ol6.e(1);
            TLObject y = ok4.y(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document2;
            }
            q0c d = hw3.d(tL_messages_stickerSet.set.thumbs, l8c.U6, 1.0f, false);
            boolean z5 = y instanceof TLRPC.Document;
            xz5 c = z5 ? xz5.c(ok4.y(document2.thumbs, 90, false, null, false), document2) : xz5.k((TLRPC.PhotoSize) y, document2, tL_messages_stickerSet.set.thumb_version);
            String concat = "50_50".concat(!ol6.e(this.x ? 16388 : 1) ? "_firstframe" : "");
            if (z5 && (fi7.U2(document2, true) || fi7.Z4(document2))) {
                if (d != null) {
                    yg0Var.q(xz5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    yg0Var.j(xz5.b(document2), concat, c, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (fi7.N4(document2)) {
                    yg0Var.setColorFilter(l8c.p3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (c == null || c.p != 1) {
                    yg0Var.o(c, concat, "webp", d, tL_messages_stickerSet2);
                } else {
                    yg0Var.o(c, concat, "tgs", d, tL_messages_stickerSet2);
                }
            }
        }
        if (this.s) {
            textView.setText((tL_messages_stickerSet2.set.emojis ? "t.me/addemoji/" : "t.me/addstickers/") + tL_messages_stickerSet2.set.short_name);
        }
    }

    public final void e(int i) {
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.L = null;
        }
        byte b = 16;
        q19 q19Var = this.J;
        if (i == 1) {
            q19Var.b(xo6.M0(2131743322, null), new q30(this, b), false);
        } else if (i == 2) {
            q19Var.b(xo6.M0(2131745640, null), new q30(this, b), false);
        }
        q19Var.setEnabled(i == 1 || i == 2);
        boolean z = i == 3;
        TextView textView = this.H;
        textView.setEnabled(z);
        boolean z2 = i == 4;
        TextView textView2 = this.I;
        textView2.setEnabled(z2);
        q19Var.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
        q19Var.setScaleX((i == 1 || i == 2) ? 1.0f : 0.6f);
        q19Var.setScaleY((i == 1 || i == 2) ? 1.0f : 0.6f);
        q19Var.setVisibility((i == 1 || i == 2) ? 0 : 8);
        textView.setAlpha(i == 3 ? 1.0f : 0.0f);
        textView.setScaleX(i == 3 ? 1.0f : 0.6f);
        textView.setScaleY(i == 3 ? 1.0f : 0.6f);
        textView.setVisibility(i == 3 ? 0 : 8);
        textView2.setAlpha(i == 4 ? 1.0f : 0.0f);
        textView2.setScaleX(i == 4 ? 1.0f : 0.6f);
        textView2.setScaleY(i != 4 ? 0.6f : 1.0f);
        textView2.setVisibility(i != 4 ? 8 : 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), TLObject.FLAG_30);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + cn.M(26.0f);
        boolean z3 = xo6.a0;
        TextView textView3 = this.c;
        wi9 wi9Var = this.b;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) wi9Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
        } else {
            ((ViewGroup.MarginLayoutParams) wi9Var.getLayoutParams()).rightMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
        }
    }

    public TLRPC.TL_messages_stickerSet getStickersSet() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(71.0f), getHeight() - 1, (getWidth() - getPaddingRight()) - (xo6.a0 ? cn.M(71.0f) : 0), getHeight() - 1, l8c.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        fl2 fl2Var = this.e;
        if (fl2Var == null || !fl2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout;
        ImageView imageView;
        Drawable background = getBackground();
        Rect rect = this.w;
        if (background != null && (imageView = this.h) != null) {
            imageView.getHitRect(rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        if (getBackground() != null && this.x && (frameLayout = this.y) != null) {
            frameLayout.getHitRect(rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setChecked(boolean z) {
        b(z, true);
    }

    public void setDeleteAction(View.OnClickListener onClickListener) {
        ImageView imageView = this.K;
        if (imageView != null) {
            imageView.setVisibility(onClickListener == null ? 8 : 0);
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setNeedDivider(boolean z) {
        this.f = z;
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        imageView.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.n.setOnTouchListener(onTouchListener);
    }

    public void setReorderable(boolean z) {
        c(z);
    }

    @Override // e8c
    public final void updateColors() {
    }
}
