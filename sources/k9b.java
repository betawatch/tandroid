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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class k9b extends FrameLayout implements ptb {
    public final TextView E;
    public final TextView F;
    public final up8 G;
    public final ImageView H;
    public AnimatorSet I;
    public final byte a;
    public final m69 b;
    public final TextView c;
    public final af0 d;
    public final di2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: Multi-variable type inference failed */
    public k9b(Context context, int i) {
        super(context);
        this.w = new Rect();
        this.a = i;
        af0 af0Var = new af0(context);
        this.d = af0Var;
        af0Var.setAspectFit(true);
        af0Var.setLayerNum(1);
        boolean z = pf6.a0;
        addView(af0Var, tye.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 13.0f, 9.0f, z ? 13.0f : 0.0f, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i2 = xtb.Mi;
                eg0 f0 = xtb.f0(xtb.w0(null, i2, false), 1, -1);
                rub M = vub.M(i2);
                imageView.setBackground(f0);
                vub.j(imageView, f0, null, M, null);
            }
            if (i == 1) {
                int i3 = xtb.Li;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                vub.s(imageView, i3, null, mode);
                imageView.setImageResource(R.drawable.msg_actions);
                imageView.setContentDescription(pf6.M0(2131754834, null));
                addView(imageView, tye.e(40, 40, (pf6.a0 ? 3 : 5) | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(R.drawable.list_reorder);
                vub.s(imageView2, i3, null, mode);
                addView(imageView2, tye.h(58.0f, 58.0f, 8388613));
                di2 di2Var = new di2(21, null, context);
                this.e = di2Var;
                di2Var.b(-1, xtb.d6, xtb.k7);
                di2Var.setDrawUnchecked(false);
                di2Var.setDrawBackgroundAsArc(3);
                addView(di2Var, tye.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                vub.s(imageView, xtb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.floating_check);
                boolean z2 = pf6.a0;
                addView(imageView, tye.d(40, 40.0f, (z2 ? 3 : 5) | 48, z2 ? 10 : 0, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setText(pf6.M0(2131754479, null));
        vub.X(textView, xtb.Ji, null);
        int i4 = xtb.Fi;
        int w0 = xtb.w0(null, i4, false);
        int i5 = xtb.Hi;
        eg0 d = otb.d(w0, xtb.w0(null, i5, false), 14.0f);
        rub M2 = vub.M(i4);
        rub M3 = vub.M(i5);
        textView.setBackground(d);
        vub.j(textView, d, M2, M3, null);
        textView.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        textView.setGravity(17);
        byte b = 15;
        textView.setOnClickListener(new v10(this, b));
        frameLayout.addView(textView, tye.h(-2.0f, 28.0f, (pf6.a0 ? 3 : 5) | 16));
        e5f.a(textView);
        TextView textView2 = new TextView(context);
        this.F = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setText(pf6.M0(2131744498, null));
        vub.X(textView2, xtb.Ii, null);
        eg0 d2 = otb.d(0, xtb.w0(null, i4, false) & 452984831, 14.0f);
        rub g = vub.g(i4, 26);
        textView2.setBackground(d2);
        vub.j(textView2, d2, null, g, null);
        textView2.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new v10(this, b));
        frameLayout.addView(textView2, tye.i(-2.0f, 32.0f, (pf6.a0 ? 3 : 5) | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        e5f.a(textView2);
        up8 up8Var = new up8(ol.M(4.0f), null, context, false);
        this.G = up8Var;
        up8Var.setIcon(R.raw.unlock_icon);
        up8Var.b(pf6.M0(2131743517, null), new v10(this, b), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) up8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = ol.M(1.0f);
            marginLayoutParams.topMargin = ol.M(1.0f);
            int M4 = ol.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) up8Var.getTextView().getLayoutParams()).leftMargin = ol.M(3.0f);
            up8Var.getChildAt(0).setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.y.addView(this.G, tye.h(-2.0f, 28.0f, (pf6.a0 ? 3 : 5) | 16));
        e5f.a(this.G);
        this.y.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
        addView(this.y, tye.d(-2, -1.0f, pf6.a0 ? 3 : 5, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new gya(this, (byte) 9));
        m69 m69Var = new m69(context, (byte) 4);
        this.b = m69Var;
        es7.i(m69Var);
        vub.X(m69Var, xtb.G6, null);
        m69Var.setTextSize(1, 16.0f);
        m69Var.setTypeface(ol.o());
        m69Var.setLines(1);
        m69Var.setMaxLines(1);
        m69Var.setSingleLine(true);
        m69Var.setEllipsize(TextUtils.TruncateAt.END);
        m69Var.setGravity(tye.y());
        addView(m69Var, tye.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        vub.X(textView3, xtb.z6, null);
        op8.w(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(tye.y());
        addView(textView3, tye.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.msg_close);
            imageView3.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
            vub.s(imageView3, xtb.y6, null, PorterDuff.Mode.SRC_IN);
            int i6 = xtb.i6;
            eg0 f02 = xtb.f0(xtb.w0(null, i6, false), 1, -1);
            rub M5 = vub.M(i6);
            imageView3.setBackground(f02);
            vub.j(imageView3, f02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = pf6.a0;
            addView(imageView3, tye.d(-2, -2.0f, (z3 ? 3 : 5) | 16, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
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

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.m6));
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
                imageView.animate().setListener(new i9b(this, z, (byte) 0)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
                frameLayout.animate().setListener(new i9b(this, z, (byte) 1)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
            j63 j63Var = fv3.a;
            duration.setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: h9b
                public final /* synthetic */ k9b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    boolean z2 = z;
                    k9b k9bVar = this.b;
                    switch (b4) {
                        case 0:
                            if (!z2) {
                                k9bVar.n.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (z2) {
                                k9bVar.y.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (z2) {
                                k9bVar.h.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: h9b
                    public final /* synthetic */ k9b b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        boolean z2 = z;
                        k9b k9bVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    k9bVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    k9bVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    k9bVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            } else {
                ImageView imageView2 = this.h;
                imageView2.setVisibility(0);
                imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: h9b
                    public final /* synthetic */ k9b b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        boolean z2 = z;
                        k9b k9bVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    k9bVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    k9bVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    k9bVar.h.setVisibility(8);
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
        af0 af0Var = this.d;
        af0Var.setVisibility(0);
        m69 m69Var = this.b;
        m69Var.setTranslationY(0.0f);
        m69Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            m69Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            af0Var.setAlpha(0.5f);
        } else {
            m69Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            af0Var.setAlpha(1.0f);
        }
        boolean z4 = tL_messages_stickerSet.set.emojis;
        this.x = z4;
        this.y.setVisibility(z4 ? 0 : 8);
        this.h.setVisibility(this.x ? 8 : 0);
        af0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        if (arrayList == null || arrayList.isEmpty()) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            textView.setText(pf6.G(0, tL_messages_stickerSet2.set.emojis ? "EmojiCount" : "Stickers", new Object[0]));
            af0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                dm.g(ygc.t0).b(tL_messages_stickerSet2.set.thumb_document_id, new j87(this, (byte) 2));
            }
        } else {
            textView.setText(pf6.G(arrayList.size(), this.x ? "EmojiCount" : "Stickers", new Object[0]));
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
            gc6.e(1);
            TLObject x = qe4.x(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document2;
            }
            cmb d = mr3.d(tL_messages_stickerSet.set.thumbs, xtb.a7, 1.0f, false);
            boolean z5 = x instanceof TLRPC.Document;
            dr5 c = z5 ? dr5.c(qe4.x(document2.thumbs, 90, false, null, false), document2) : dr5.k((TLRPC.PhotoSize) x, document2, tL_messages_stickerSet.set.thumb_version);
            String concat = "50_50".concat(!gc6.e(this.x ? 16388 : 1) ? "_firstframe" : "");
            if (z5 && (t87.K2(document2, true) || t87.M4(document2))) {
                if (d != null) {
                    af0Var.q(dr5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    af0Var.j(dr5.b(document2), concat, c, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (t87.B4(document2)) {
                    af0Var.setColorFilter(xtb.v3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (c == null || c.p != 1) {
                    af0Var.o(c, concat, "webp", d, tL_messages_stickerSet2);
                } else {
                    af0Var.o(c, concat, "tgs", d, tL_messages_stickerSet2);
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
        up8 up8Var = this.G;
        if (i == 1) {
            up8Var.b(pf6.M0(2131743517, null), new v10(this, b), false);
        } else if (i == 2) {
            up8Var.b(pf6.M0(2131745796, null), new v10(this, b), false);
        }
        up8Var.setEnabled(i == 1 || i == 2);
        boolean z = i == 3;
        TextView textView = this.E;
        textView.setEnabled(z);
        boolean z2 = i == 4;
        TextView textView2 = this.F;
        textView2.setEnabled(z2);
        up8Var.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
        up8Var.setScaleX((i == 1 || i == 2) ? 1.0f : 0.6f);
        up8Var.setScaleY((i == 1 || i == 2) ? 1.0f : 0.6f);
        up8Var.setVisibility((i == 1 || i == 2) ? 0 : 8);
        textView.setAlpha(i == 3 ? 1.0f : 0.0f);
        textView.setScaleX(i == 3 ? 1.0f : 0.6f);
        textView.setScaleY(i == 3 ? 1.0f : 0.6f);
        textView.setVisibility(i == 3 ? 0 : 8);
        textView2.setAlpha(i == 4 ? 1.0f : 0.0f);
        textView2.setScaleX(i == 4 ? 1.0f : 0.6f);
        textView2.setScaleY(i != 4 ? 0.6f : 1.0f);
        textView2.setVisibility(i != 4 ? 8 : 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ol.M(58.0f), TLObject.FLAG_30);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + ol.M(26.0f);
        boolean z3 = pf6.a0;
        TextView textView3 = this.c;
        m69 m69Var = this.b;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) m69Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
        } else {
            ((ViewGroup.MarginLayoutParams) m69Var.getLayoutParams()).rightMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
        }
    }

    public TLRPC.TL_messages_stickerSet getStickersSet() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(pf6.a0 ? 0.0f : ol.M(71.0f), getHeight() - 1, (getWidth() - getPaddingRight()) - (pf6.a0 ? ol.M(71.0f) : 0), getHeight() - 1, xtb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        di2 di2Var = this.e;
        if (di2Var == null || !di2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(58.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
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

    @Override // ptb
    public final void updateColors() {
    }
}
