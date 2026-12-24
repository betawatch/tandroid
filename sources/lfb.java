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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lfb extends FrameLayout implements h0c {
    public final TextView E;
    public final TextView F;
    public final cv8 G;
    public final ImageView H;
    public AnimatorSet I;
    public final byte a;
    public final cc9 b;
    public final TextView c;
    public final mf0 d;
    public final yi2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: Multi-variable type inference failed */
    public lfb(Context context, int i) {
        super(context);
        this.w = new Rect();
        this.a = i;
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setAspectFit(true);
        mf0Var.setLayerNum(1);
        boolean z = wi6.a0;
        addView(mf0Var, o6f.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 13.0f, 9.0f, z ? 13.0f : 0.0f, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i2 = p0c.Ei;
                tx9 d0 = p0c.d0(p0c.v0(null, i2, false), 1, -1);
                n1c M = r1c.M(i2);
                imageView.setBackground(d0);
                r1c.j(imageView, d0, null, M, null);
            }
            if (i == 1) {
                int i3 = p0c.Di;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                r1c.s(imageView, i3, null, mode);
                imageView.setImageResource(R.drawable.msg_actions);
                imageView.setContentDescription(wi6.M0(2131754834, null));
                addView(imageView, o6f.e(40, 40, (wi6.a0 ? 3 : 5) | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(R.drawable.list_reorder);
                r1c.s(imageView2, i3, null, mode);
                addView(imageView2, o6f.h(58.0f, 58.0f, 8388613));
                yi2 yi2Var = new yi2(21, null, context);
                this.e = yi2Var;
                yi2Var.b(-1, p0c.X5, p0c.e7);
                yi2Var.setDrawUnchecked(false);
                yi2Var.setDrawBackgroundAsArc(3);
                addView(yi2Var, o6f.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                r1c.s(imageView, p0c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.floating_check);
                boolean z2 = wi6.a0;
                addView(imageView, o6f.d(40, 40.0f, (z2 ? 3 : 5) | 48, z2 ? 10 : 0, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setText(wi6.M0(2131754479, null));
        r1c.X(textView, p0c.Bi, null);
        int i4 = p0c.xi;
        int v0 = p0c.v0(null, i4, false);
        int i5 = p0c.zi;
        tx9 d = g0c.d(v0, p0c.v0(null, i5, false), 14.0f);
        n1c M2 = r1c.M(i4);
        n1c M3 = r1c.M(i5);
        textView.setBackground(d);
        r1c.j(textView, d, M2, M3, null);
        textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        textView.setGravity(17);
        textView.setOnClickListener(new f20(this, (byte) 16));
        frameLayout.addView(textView, o6f.h(-2.0f, 28.0f, (wi6.a0 ? 3 : 5) | 16));
        cdf.a(textView);
        TextView textView2 = new TextView(context);
        this.F = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(wi6.M0(2131744336, null));
        r1c.X(textView2, p0c.Ai, null);
        tx9 d2 = g0c.d(0, p0c.v0(null, i4, false) & 452984831, 14.0f);
        n1c g = r1c.g(i4, 26);
        textView2.setBackground(d2);
        r1c.j(textView2, d2, null, g, null);
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new f20(this, (byte) 16));
        frameLayout.addView(textView2, o6f.i(-2.0f, 32.0f, (wi6.a0 ? 3 : 5) | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        cdf.a(textView2);
        cv8 cv8Var = new cv8(bm.M(4.0f), null, context, false);
        this.G = cv8Var;
        cv8Var.setIcon(R.raw.unlock_icon);
        cv8Var.b(wi6.M0(2131743353, null), new f20(this, (byte) 16), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cv8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = bm.M(1.0f);
            marginLayoutParams.topMargin = bm.M(1.0f);
            int M4 = bm.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) cv8Var.getTextView().getLayoutParams()).leftMargin = bm.M(3.0f);
            cv8Var.getChildAt(0).setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.y.addView(this.G, o6f.h(-2.0f, 28.0f, (wi6.a0 ? 3 : 5) | 16));
        cdf.a(this.G);
        this.y.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        addView(this.y, o6f.d(-2, -1.0f, wi6.a0 ? 3 : 5, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new wsa(this, (byte) 16));
        cc9 cc9Var = new cc9(context, (byte) 4);
        this.b = cc9Var;
        xw7.i(cc9Var);
        r1c.X(cc9Var, p0c.A6, null);
        cc9Var.setTextSize(1, 16.0f);
        cc9Var.setTypeface(bm.o());
        cc9Var.setLines(1);
        cc9Var.setMaxLines(1);
        cc9Var.setSingleLine(true);
        cc9Var.setEllipsize(TextUtils.TruncateAt.END);
        cc9Var.setGravity(o6f.y());
        addView(cc9Var, o6f.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        r1c.X(textView3, p0c.t6, null);
        vu8.x(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(o6f.y());
        addView(textView3, o6f.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.msg_close);
            imageView3.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            r1c.s(imageView3, p0c.s6, null, PorterDuff.Mode.SRC_IN);
            int i6 = p0c.c6;
            tx9 d02 = p0c.d0(p0c.v0(null, i6, false), 1, -1);
            n1c M5 = r1c.M(i6);
            imageView3.setBackground(d02);
            r1c.j(imageView3, d02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = wi6.a0;
            addView(imageView3, o6f.d(-2, -2.0f, (z3 ? 3 : 5) | 16, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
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

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.g6));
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
                imageView.animate().setListener(new jfb(this, z, (byte) 0)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
                frameLayout.animate().setListener(new jfb(this, z, (byte) 1)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
            a73 a73Var = fw3.a;
            duration.setInterpolator(a73Var).withEndAction(new Runnable(this) { // from class: ifb
                public final /* synthetic */ lfb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    boolean z2 = z;
                    lfb lfbVar = this.b;
                    switch (b4) {
                        case 0:
                            if (!z2) {
                                lfbVar.n.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (z2) {
                                lfbVar.y.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (z2) {
                                lfbVar.h.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(a73Var).withEndAction(new Runnable(this) { // from class: ifb
                    public final /* synthetic */ lfb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        boolean z2 = z;
                        lfb lfbVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    lfbVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    lfbVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    lfbVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            } else {
                ImageView imageView2 = this.h;
                imageView2.setVisibility(0);
                imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(a73Var).withEndAction(new Runnable(this) { // from class: ifb
                    public final /* synthetic */ lfb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        boolean z2 = z;
                        lfb lfbVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    lfbVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    lfbVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    lfbVar.h.setVisibility(8);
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
        mf0 mf0Var = this.d;
        mf0Var.setVisibility(0);
        cc9 cc9Var = this.b;
        cc9Var.setTranslationY(0.0f);
        cc9Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            cc9Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            mf0Var.setAlpha(0.5f);
        } else {
            cc9Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            mf0Var.setAlpha(1.0f);
        }
        boolean z4 = tL_messages_stickerSet.set.emojis;
        this.x = z4;
        this.y.setVisibility(z4 ? 0 : 8);
        this.h.setVisibility(this.x ? 8 : 0);
        mf0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        if (arrayList == null || arrayList.isEmpty()) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            textView.setText(wi6.G(0, tL_messages_stickerSet2.set.emojis ? "EmojiCount" : "Stickers", new Object[0]));
            mf0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                qm.g(znc.t0).b(tL_messages_stickerSet2.set.thumb_document_id, new vb7(this, (byte) 2));
            }
        } else {
            textView.setText(wi6.G(arrayList.size(), this.x ? "EmojiCount" : "Stickers", new Object[0]));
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
            nf6.e(1);
            TLObject y = uf4.y(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document2;
            }
            tsb d = os3.d(tL_messages_stickerSet.set.thumbs, p0c.U6, 1.0f, false);
            boolean z5 = y instanceof TLRPC.Document;
            gu5 c = z5 ? gu5.c(uf4.y(document2.thumbs, 90, false, null, false), document2) : gu5.k((TLRPC.PhotoSize) y, document2, tL_messages_stickerSet.set.thumb_version);
            String concat = "50_50".concat(!nf6.e(this.x ? 16388 : 1) ? "_firstframe" : "");
            if (z5 && (fc7.Q2(document2, true) || fc7.X4(document2))) {
                if (d != null) {
                    mf0Var.q(gu5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    mf0Var.j(gu5.b(document2), concat, c, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (fc7.L4(document2)) {
                    mf0Var.setColorFilter(p0c.p3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (c == null || c.p != 1) {
                    mf0Var.o(c, concat, "webp", d, tL_messages_stickerSet2);
                } else {
                    mf0Var.o(c, concat, "tgs", d, tL_messages_stickerSet2);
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
        byte b = 16;
        cv8 cv8Var = this.G;
        if (i == 1) {
            cv8Var.b(wi6.M0(2131743353, null), new f20(this, b), false);
        } else if (i == 2) {
            cv8Var.b(wi6.M0(2131745671, null), new f20(this, b), false);
        }
        cv8Var.setEnabled(i == 1 || i == 2);
        boolean z = i == 3;
        TextView textView = this.E;
        textView.setEnabled(z);
        boolean z2 = i == 4;
        TextView textView2 = this.F;
        textView2.setEnabled(z2);
        cv8Var.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
        cv8Var.setScaleX((i == 1 || i == 2) ? 1.0f : 0.6f);
        cv8Var.setScaleY((i == 1 || i == 2) ? 1.0f : 0.6f);
        cv8Var.setVisibility((i == 1 || i == 2) ? 0 : 8);
        textView.setAlpha(i == 3 ? 1.0f : 0.0f);
        textView.setScaleX(i == 3 ? 1.0f : 0.6f);
        textView.setScaleY(i == 3 ? 1.0f : 0.6f);
        textView.setVisibility(i == 3 ? 0 : 8);
        textView2.setAlpha(i == 4 ? 1.0f : 0.0f);
        textView2.setScaleX(i == 4 ? 1.0f : 0.6f);
        textView2.setScaleY(i != 4 ? 0.6f : 1.0f);
        textView2.setVisibility(i != 4 ? 8 : 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), TLObject.FLAG_30);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + bm.M(26.0f);
        boolean z3 = wi6.a0;
        TextView textView3 = this.c;
        cc9 cc9Var = this.b;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) cc9Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
        } else {
            ((ViewGroup.MarginLayoutParams) cc9Var.getLayoutParams()).rightMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
        }
    }

    public TLRPC.TL_messages_stickerSet getStickersSet() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(wi6.a0 ? 0.0f : bm.M(71.0f), getHeight() - 1, (getWidth() - getPaddingRight()) - (wi6.a0 ? bm.M(71.0f) : 0), getHeight() - 1, p0c.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        yi2 yi2Var = this.e;
        if (yi2Var == null || !yi2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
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

    @Override // h0c
    public final void updateColors() {
    }
}
