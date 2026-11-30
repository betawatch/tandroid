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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l7b extends FrameLayout implements qrb {
    public final TextView E;
    public final TextView F;
    public final zn8 G;
    public final ImageView H;
    public AnimatorSet I;
    public final byte a;
    public final q49 b;
    public final TextView c;
    public final de0 d;
    public final yg2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: Multi-variable type inference failed */
    public l7b(Context context, int i) {
        super(context);
        this.w = new Rect();
        this.a = i;
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.setAspectFit(true);
        de0Var.setLayerNum(1);
        boolean z = xd6.a0;
        addView(de0Var, rwe.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 13.0f, 9.0f, z ? 13.0f : 0.0f, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i2 = xrb.Mi;
                hf0 f0 = xrb.f0(xrb.w0(null, i2, false), 1, -1);
                rsb M = vsb.M(i2);
                imageView.setBackground(f0);
                vsb.j(imageView, f0, null, M, null);
            }
            if (i == 1) {
                int i3 = xrb.Li;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                vsb.s(imageView, i3, null, mode);
                imageView.setImageResource(R.drawable.msg_actions);
                imageView.setContentDescription(xd6.M0(2131754834, null));
                addView(imageView, rwe.e(40, 40, (xd6.a0 ? 3 : 5) | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(R.drawable.list_reorder);
                vsb.s(imageView2, i3, null, mode);
                addView(imageView2, rwe.h(58.0f, 58.0f, 8388613));
                yg2 yg2Var = new yg2(21, null, context);
                this.e = yg2Var;
                yg2Var.b(-1, xrb.d6, xrb.k7);
                yg2Var.setDrawUnchecked(false);
                yg2Var.setDrawBackgroundAsArc(3);
                addView(yg2Var, rwe.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                vsb.s(imageView, xrb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.floating_check);
                boolean z2 = xd6.a0;
                addView(imageView, rwe.d(40, 40.0f, (z2 ? 3 : 5) | 48, z2 ? 10 : 0, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        textView.setText(xd6.M0(2131754479, null));
        vsb.X(textView, xrb.Ji, null);
        int i4 = xrb.Fi;
        int w0 = xrb.w0(null, i4, false);
        int i5 = xrb.Hi;
        hf0 d = prb.d(w0, xrb.w0(null, i5, false), 14.0f);
        rsb M2 = vsb.M(i4);
        rsb M3 = vsb.M(i5);
        textView.setBackground(d);
        vsb.j(textView, d, M2, M3, null);
        textView.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
        textView.setGravity(17);
        byte b = 15;
        textView.setOnClickListener(new x00(this, b));
        frameLayout.addView(textView, rwe.h(-2.0f, 28.0f, (xd6.a0 ? 3 : 5) | 16));
        c3f.a(textView);
        TextView textView2 = new TextView(context);
        this.F = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o());
        textView2.setText(xd6.M0(2131744504, null));
        vsb.X(textView2, xrb.Ii, null);
        hf0 d2 = prb.d(0, xrb.w0(null, i4, false) & 452984831, 14.0f);
        rsb g = vsb.g(i4, 26);
        textView2.setBackground(d2);
        vsb.j(textView2, d2, null, g, null);
        textView2.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new x00(this, b));
        frameLayout.addView(textView2, rwe.i(-2.0f, 32.0f, (xd6.a0 ? 3 : 5) | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        c3f.a(textView2);
        zn8 zn8Var = new zn8(hl.M(4.0f), null, context, false);
        this.G = zn8Var;
        zn8Var.setIcon(R.raw.unlock_icon);
        zn8Var.b(xd6.M0(2131743523, null), new x00(this, b), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zn8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = hl.M(1.0f);
            marginLayoutParams.topMargin = hl.M(1.0f);
            int M4 = hl.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) zn8Var.getTextView().getLayoutParams()).leftMargin = hl.M(3.0f);
            zn8Var.getChildAt(0).setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.y.addView(this.G, rwe.h(-2.0f, 28.0f, (xd6.a0 ? 3 : 5) | 16));
        c3f.a(this.G);
        this.y.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        addView(this.y, rwe.d(-2, -1.0f, xd6.a0 ? 3 : 5, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new iwa(this, (byte) 9));
        q49 q49Var = new q49(context, (byte) 4);
        this.b = q49Var;
        lq7.i(q49Var);
        vsb.X(q49Var, xrb.G6, null);
        q49Var.setTextSize(1, 16.0f);
        q49Var.setTypeface(hl.o());
        q49Var.setLines(1);
        q49Var.setMaxLines(1);
        q49Var.setSingleLine(true);
        q49Var.setEllipsize(TextUtils.TruncateAt.END);
        q49Var.setGravity(rwe.y());
        addView(q49Var, rwe.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        vsb.X(textView3, xrb.z6, null);
        tn8.w(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(rwe.y());
        addView(textView3, rwe.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.msg_close);
            imageView3.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
            vsb.s(imageView3, xrb.y6, null, PorterDuff.Mode.SRC_IN);
            int i6 = xrb.i6;
            hf0 f02 = xrb.f0(xrb.w0(null, i6, false), 1, -1);
            rsb M5 = vsb.M(i6);
            imageView3.setBackground(f02);
            vsb.j(imageView3, f02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = xd6.a0;
            addView(imageView3, rwe.d(-2, -2.0f, (z3 ? 3 : 5) | 16, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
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

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.m6));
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
                imageView.animate().setListener(new j7b(this, z, (byte) 0)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
                frameLayout.animate().setListener(new j7b(this, z, (byte) 1)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
            v43 v43Var = rt3.a;
            duration.setInterpolator(v43Var).withEndAction(new Runnable(this) { // from class: i7b
                public final /* synthetic */ l7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    boolean z2 = z;
                    l7b l7bVar = this.b;
                    switch (b4) {
                        case 0:
                            if (!z2) {
                                l7bVar.n.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (z2) {
                                l7bVar.y.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (z2) {
                                l7bVar.h.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(v43Var).withEndAction(new Runnable(this) { // from class: i7b
                    public final /* synthetic */ l7b b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        boolean z2 = z;
                        l7b l7bVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    l7bVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    l7bVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    l7bVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            } else {
                ImageView imageView2 = this.h;
                imageView2.setVisibility(0);
                imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(v43Var).withEndAction(new Runnable(this) { // from class: i7b
                    public final /* synthetic */ l7b b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        boolean z2 = z;
                        l7b l7bVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    l7bVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    l7bVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    l7bVar.h.setVisibility(8);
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
        de0 de0Var = this.d;
        de0Var.setVisibility(0);
        q49 q49Var = this.b;
        q49Var.setTranslationY(0.0f);
        q49Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            q49Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            de0Var.setAlpha(0.5f);
        } else {
            q49Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            de0Var.setAlpha(1.0f);
        }
        boolean z4 = tL_messages_stickerSet.set.emojis;
        this.x = z4;
        this.y.setVisibility(z4 ? 0 : 8);
        this.h.setVisibility(this.x ? 8 : 0);
        de0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        if (arrayList == null || arrayList.isEmpty()) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            textView.setText(xd6.G(0, tL_messages_stickerSet2.set.emojis ? "EmojiCount" : "Stickers", new Object[0]));
            de0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                wl.g(wec.t0).b(tL_messages_stickerSet2.set.thumb_document_id, new q67(this, (byte) 2));
            }
        } else {
            textView.setText(xd6.G(arrayList.size(), this.x ? "EmojiCount" : "Stickers", new Object[0]));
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
            oa6.e(1);
            TLObject x = zc4.x(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document2;
            }
            dkb d = yp3.d(tL_messages_stickerSet.set.thumbs, xrb.a7, 1.0f, false);
            boolean z5 = x instanceof TLRPC.Document;
            mp5 c = z5 ? mp5.c(zc4.x(document2.thumbs, 90, false, null, false), document2) : mp5.k((TLRPC.PhotoSize) x, document2, tL_messages_stickerSet.set.thumb_version);
            String concat = "50_50".concat(!oa6.e(this.x ? 16388 : 1) ? "_firstframe" : "");
            if (z5 && (a77.K2(document2, true) || a77.M4(document2))) {
                if (d != null) {
                    de0Var.q(mp5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    de0Var.j(mp5.b(document2), concat, c, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (a77.B4(document2)) {
                    de0Var.setColorFilter(xrb.v3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (c == null || c.p != 1) {
                    de0Var.o(c, concat, "webp", d, tL_messages_stickerSet2);
                } else {
                    de0Var.o(c, concat, "tgs", d, tL_messages_stickerSet2);
                }
            }
        }
        if (this.s) {
            textView.setText((tL_messages_stickerSet2.set.emojis ? "t.me/addemoji/" : "t.me/addstickers/") + tL_messages_stickerSet2.set.short_name);
        }
    }

    public final void e(int i) {
        AnimatorSet animatorSet = this.I;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.I = null;
        }
        byte b = 15;
        zn8 zn8Var = this.G;
        if (i == 1) {
            zn8Var.b(xd6.M0(2131743523, null), new x00(this, b), false);
        } else if (i == 2) {
            zn8Var.b(xd6.M0(2131745801, null), new x00(this, b), false);
        }
        zn8Var.setEnabled(i == 1 || i == 2);
        boolean z = i == 3;
        TextView textView = this.E;
        textView.setEnabled(z);
        boolean z2 = i == 4;
        TextView textView2 = this.F;
        textView2.setEnabled(z2);
        zn8Var.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
        zn8Var.setScaleX((i == 1 || i == 2) ? 1.0f : 0.6f);
        zn8Var.setScaleY((i == 1 || i == 2) ? 1.0f : 0.6f);
        zn8Var.setVisibility((i == 1 || i == 2) ? 0 : 8);
        textView.setAlpha(i == 3 ? 1.0f : 0.0f);
        textView.setScaleX(i == 3 ? 1.0f : 0.6f);
        textView.setScaleY(i == 3 ? 1.0f : 0.6f);
        textView.setVisibility(i == 3 ? 0 : 8);
        textView2.setAlpha(i == 4 ? 1.0f : 0.0f);
        textView2.setScaleX(i == 4 ? 1.0f : 0.6f);
        textView2.setScaleY(i != 4 ? 0.6f : 1.0f);
        textView2.setVisibility(i != 4 ? 8 : 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hl.M(58.0f), TLObject.FLAG_30);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + hl.M(26.0f);
        boolean z3 = xd6.a0;
        TextView textView3 = this.c;
        q49 q49Var = this.b;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) q49Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
        } else {
            ((ViewGroup.MarginLayoutParams) q49Var.getLayoutParams()).rightMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
        }
    }

    public TLRPC.TL_messages_stickerSet getStickersSet() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(xd6.a0 ? 0.0f : hl.M(71.0f), getHeight() - 1, (getWidth() - getPaddingRight()) - (xd6.a0 ? hl.M(71.0f) : 0), getHeight() - 1, xrb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        yg2 yg2Var = this.e;
        if (yg2Var == null || !yg2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(58.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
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
        ImageView imageView = this.H;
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

    @Override // qrb
    public final void updateColors() {
    }
}
