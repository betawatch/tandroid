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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ilb extends FrameLayout implements c6c {
    public final TextView H;
    public final TextView I;
    public final d09 J;
    public final ImageView K;
    public AnimatorSet L;
    public final byte a;
    public final ch9 b;
    public final TextView c;
    public final xf0 d;
    public final ck2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: Multi-variable type inference failed */
    public ilb(Context context, int i) {
        super(context);
        this.w = new Rect();
        this.a = i;
        xf0 xf0Var = new xf0(context);
        this.d = xf0Var;
        xf0Var.setAspectFit(true);
        xf0Var.setLayerNum(1);
        boolean z = on6.a0;
        addView(xf0Var, zdf.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 13.0f, 9.0f, z ? 13.0f : 0.0f, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i2 = j6c.Ei;
                w2a c0 = j6c.c0(j6c.v0(null, i2, false), 1, -1);
                i7c M = m7c.M(i2);
                imageView.setBackground(c0);
                m7c.j(imageView, c0, null, M, null);
            }
            if (i == 1) {
                int i3 = j6c.Di;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                m7c.s(imageView, i3, null, mode);
                imageView.setImageResource(R.drawable.msg_actions);
                imageView.setContentDescription(on6.M0(2131754834, null));
                addView(imageView, zdf.e(40, 40, (on6.a0 ? 3 : 5) | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(R.drawable.list_reorder);
                m7c.s(imageView2, i3, null, mode);
                addView(imageView2, zdf.h(58.0f, 58.0f, 8388613));
                ck2 ck2Var = new ck2(21, null, context);
                this.e = ck2Var;
                ck2Var.b(-1, j6c.X5, j6c.e7);
                ck2Var.setDrawUnchecked(false);
                ck2Var.setDrawBackgroundAsArc(3);
                addView(ck2Var, zdf.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                m7c.s(imageView, j6c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.floating_check);
                boolean z2 = on6.a0;
                addView(imageView, zdf.d(40, 40.0f, (z2 ? 3 : 5) | 48, z2 ? 10 : 0, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        textView.setText(on6.M0(2131754479, null));
        m7c.X(textView, j6c.Bi, null);
        int i4 = j6c.xi;
        int v0 = j6c.v0(null, i4, false);
        int i5 = j6c.zi;
        w2a d = b6c.d(v0, j6c.v0(null, i5, false), 14.0f);
        i7c M2 = m7c.M(i4);
        i7c M3 = m7c.M(i5);
        textView.setBackground(d);
        m7c.j(textView, d, M2, M3, null);
        textView.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        textView.setGravity(17);
        textView.setOnClickListener(new p20(this, (byte) 16));
        frameLayout.addView(textView, zdf.h(-2.0f, 28.0f, (on6.a0 ? 3 : 5) | 16));
        nkf.a(textView);
        TextView textView2 = new TextView(context);
        this.I = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setText(on6.M0(2131744379, null));
        m7c.X(textView2, j6c.Ai, null);
        w2a d2 = b6c.d(0, j6c.v0(null, i4, false) & 452984831, 14.0f);
        i7c g = m7c.g(i4, 26);
        textView2.setBackground(d2);
        m7c.j(textView2, d2, null, g, null);
        textView2.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new p20(this, (byte) 16));
        frameLayout.addView(textView2, zdf.i(-2.0f, 32.0f, (on6.a0 ? 3 : 5) | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        nkf.a(textView2);
        d09 d09Var = new d09(cm.M(4.0f), null, context, false);
        this.J = d09Var;
        d09Var.setIcon(R.raw.unlock_icon);
        d09Var.b(on6.M0(2131743398, null), new p20(this, (byte) 16), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) d09Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = cm.M(1.0f);
            marginLayoutParams.topMargin = cm.M(1.0f);
            int M4 = cm.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) d09Var.getTextView().getLayoutParams()).leftMargin = cm.M(3.0f);
            d09Var.getChildAt(0).setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.y.addView(this.J, zdf.h(-2.0f, 28.0f, (on6.a0 ? 3 : 5) | 16));
        nkf.a(this.J);
        this.y.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        addView(this.y, zdf.d(-2, -1.0f, on6.a0 ? 3 : 5, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new wya(this, (byte) 15));
        ch9 ch9Var = new ch9(context, (byte) 4);
        this.b = ch9Var;
        v18.i(ch9Var);
        m7c.X(ch9Var, j6c.A6, null);
        ch9Var.setTextSize(1, 16.0f);
        ch9Var.setTypeface(cm.o());
        ch9Var.setLines(1);
        ch9Var.setMaxLines(1);
        ch9Var.setSingleLine(true);
        ch9Var.setEllipsize(TextUtils.TruncateAt.END);
        ch9Var.setGravity(zdf.y());
        addView(ch9Var, zdf.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        m7c.X(textView3, j6c.t6, null);
        wz8.x(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(zdf.y());
        addView(textView3, zdf.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.K = imageView3;
            imageView3.setImageResource(R.drawable.msg_close);
            imageView3.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
            m7c.s(imageView3, j6c.s6, null, PorterDuff.Mode.SRC_IN);
            int i6 = j6c.c6;
            w2a c02 = j6c.c0(j6c.v0(null, i6, false), 1, -1);
            i7c M5 = m7c.M(i6);
            imageView3.setBackground(c02);
            m7c.j(imageView3, c02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = on6.a0;
            addView(imageView3, zdf.d(-2, -2.0f, (z3 ? 3 : 5) | 16, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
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

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.g6));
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
                imageView.animate().setListener(new glb(this, z, (byte) 0)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
                frameLayout.animate().setListener(new glb(this, z, (byte) 1)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
            i83 i83Var = ry3.a;
            duration.setInterpolator(i83Var).withEndAction(new Runnable(this) { // from class: flb
                public final /* synthetic */ ilb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    boolean z2 = z;
                    ilb ilbVar = this.b;
                    switch (b4) {
                        case 0:
                            if (!z2) {
                                ilbVar.n.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (z2) {
                                ilbVar.y.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (z2) {
                                ilbVar.h.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(i83Var).withEndAction(new Runnable(this) { // from class: flb
                    public final /* synthetic */ ilb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        boolean z2 = z;
                        ilb ilbVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    ilbVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    ilbVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    ilbVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            } else {
                ImageView imageView2 = this.h;
                imageView2.setVisibility(0);
                imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(i83Var).withEndAction(new Runnable(this) { // from class: flb
                    public final /* synthetic */ ilb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        boolean z2 = z;
                        ilb ilbVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    ilbVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    ilbVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    ilbVar.h.setVisibility(8);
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
        xf0 xf0Var = this.d;
        xf0Var.setVisibility(0);
        ch9 ch9Var = this.b;
        ch9Var.setTranslationY(0.0f);
        ch9Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            ch9Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            xf0Var.setAlpha(0.5f);
        } else {
            ch9Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            xf0Var.setAlpha(1.0f);
        }
        boolean z4 = tL_messages_stickerSet.set.emojis;
        this.x = z4;
        this.y.setVisibility(z4 ? 0 : 8);
        this.h.setVisibility(this.x ? 8 : 0);
        xf0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        if (arrayList == null || arrayList.isEmpty()) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            textView.setText(on6.G(0, tL_messages_stickerSet2.set.emojis ? "EmojiCount" : "Stickers", new Object[0]));
            xf0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                rm.g(ztc.w0).b(tL_messages_stickerSet2.set.thumb_document_id, new jg7(this, (byte) 2));
            }
        } else {
            textView.setText(on6.G(arrayList.size(), this.x ? "EmojiCount" : "Stickers", new Object[0]));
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
            fk6.e(1);
            TLObject x = kj4.x(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document2;
            }
            oyb d = av3.d(tL_messages_stickerSet.set.thumbs, j6c.U6, 1.0f, false);
            boolean z5 = x instanceof TLRPC.Document;
            qy5 c = z5 ? qy5.c(kj4.x(document2.thumbs, 90, false, null, false), document2) : qy5.k((TLRPC.PhotoSize) x, document2, tL_messages_stickerSet.set.thumb_version);
            String concat = "50_50".concat(!fk6.e(this.x ? 16388 : 1) ? "_firstframe" : "");
            if (z5 && (ug7.P2(document2, true) || ug7.S4(document2))) {
                if (d != null) {
                    xf0Var.q(qy5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    xf0Var.j(qy5.b(document2), concat, c, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (ug7.G4(document2)) {
                    xf0Var.setColorFilter(j6c.p3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (c == null || c.p != 1) {
                    xf0Var.o(c, concat, "webp", d, tL_messages_stickerSet2);
                } else {
                    xf0Var.o(c, concat, "tgs", d, tL_messages_stickerSet2);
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
        d09 d09Var = this.J;
        if (i == 1) {
            d09Var.b(on6.M0(2131743398, null), new p20(this, b), false);
        } else if (i == 2) {
            d09Var.b(on6.M0(2131745685, null), new p20(this, b), false);
        }
        d09Var.setEnabled(i == 1 || i == 2);
        boolean z = i == 3;
        TextView textView = this.H;
        textView.setEnabled(z);
        boolean z2 = i == 4;
        TextView textView2 = this.I;
        textView2.setEnabled(z2);
        d09Var.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
        d09Var.setScaleX((i == 1 || i == 2) ? 1.0f : 0.6f);
        d09Var.setScaleY((i == 1 || i == 2) ? 1.0f : 0.6f);
        d09Var.setVisibility((i == 1 || i == 2) ? 0 : 8);
        textView.setAlpha(i == 3 ? 1.0f : 0.0f);
        textView.setScaleX(i == 3 ? 1.0f : 0.6f);
        textView.setScaleY(i == 3 ? 1.0f : 0.6f);
        textView.setVisibility(i == 3 ? 0 : 8);
        textView2.setAlpha(i == 4 ? 1.0f : 0.0f);
        textView2.setScaleX(i == 4 ? 1.0f : 0.6f);
        textView2.setScaleY(i != 4 ? 0.6f : 1.0f);
        textView2.setVisibility(i != 4 ? 8 : 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.M(58.0f), TLObject.FLAG_30);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + cm.M(26.0f);
        boolean z3 = on6.a0;
        TextView textView3 = this.c;
        ch9 ch9Var = this.b;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) ch9Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
        } else {
            ((ViewGroup.MarginLayoutParams) ch9Var.getLayoutParams()).rightMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
        }
    }

    public TLRPC.TL_messages_stickerSet getStickersSet() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(on6.a0 ? 0.0f : cm.M(71.0f), getHeight() - 1, (getWidth() - getPaddingRight()) - (on6.a0 ? cm.M(71.0f) : 0), getHeight() - 1, j6c.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ck2 ck2Var = this.e;
        if (ck2Var == null || !ck2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(58.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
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

    @Override // c6c
    public final void updateColors() {
    }
}
