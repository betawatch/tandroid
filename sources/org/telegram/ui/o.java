package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.IntEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import android.text.style.URLSpan;
import android.util.Property;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Stack;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o extends bu5 implements r18 {
    public static Paint A1;
    public static Paint B1;
    public static Paint C1;
    public static Paint D1;
    public static Paint E1;
    public static Paint G1;
    public static TextPaint l1;
    public static TextPaint m1;
    public static TextPaint n1;
    public static TextPaint o1;
    public static TextPaint p1;
    public static TextPaint q1;
    public static TextPaint r1;
    public static TextPaint s1;
    public static Paint t1;
    public static Paint u1;
    public static Paint v1;
    public static Paint w1;
    public static Paint x1;
    public static Paint y1;
    public static Paint z1;
    public final Paint A0;
    public final Paint B0;
    public final Paint C0;
    public boolean D0;
    public final Paint E0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout F0;
    public TextView G0;
    public Rect H0;
    public vjd I0;
    public vjd J0;
    public int K0;
    public int L0;
    public int M0;
    public final boolean N;
    public int N0;
    public final rx O;
    public boolean O0;
    public Activity P;
    public zw P0;
    public org.telegram.ui.ActionBar.e Q;
    public zw Q0;
    public final ArrayList R;
    public uu R0;
    public View S;
    public int S0;
    public FrameLayout T;
    public k4c T0;
    public TextureView U;
    public k4c U0;
    public iy V;
    public qt8 V0;
    public WebChromeClient.CustomViewCallback W;
    public final ro W0;
    public WindowInsets X;
    public final ld[] X0;
    public boolean Y;
    public boolean Y0;
    public boolean Z;
    public ae6 Z0;
    public boolean a0;
    public ir7 a1;
    public int b0;
    public int b1;
    public int c0;
    public ValueAnimator c1;
    public byte d0;
    public float d1;
    public Runnable e0;
    public final gm e1;
    public long f0;
    public final gm f1;
    public final DecelerateInterpolator g0;
    public final ArrayList h0;
    public WindowManager.LayoutParams i0;
    public ArticleViewer$WindowView j0;
    public a k0;
    public vu l0;
    public ib m0;
    public zt n0;
    public jz0 o0;
    public Paint p0;
    public Drawable q0;
    public Paint r0;
    public boolean s0;
    public float t0;
    public b6 u0;
    public ImageView v0;
    public ImageView w0;
    public ko x0;
    public m[] y0;
    public AnimatorSet z0;
    public static final HashSet g1 = new HashSet();
    public static volatile o h1 = null;
    public static final b i1 = new b("innerTranslationX", (byte) 0);
    public static final TextPaint j1 = new TextPaint(1);
    public static final mx k1 = new mx();
    public static final WeakHashMap F1 = new WeakHashMap();

    public o(org.telegram.ui.ActionBar.e eVar) {
        this.R = new ArrayList();
        this.c0 = 1;
        this.g0 = new DecelerateInterpolator(1.5f);
        this.h0 = new ArrayList();
        this.A0 = new Paint();
        this.B0 = new Paint();
        this.C0 = new Paint();
        this.E0 = new Paint();
        this.O0 = false;
        this.P0 = null;
        this.Q0 = null;
        this.W0 = new ro(new int[]{v18.r, v18.s});
        this.X0 = new ld[2];
        this.b1 = -1;
        zt ztVar = new zt(this, (byte) 1);
        i83 i83Var = i83.h;
        this.e1 = new gm(ztVar, 320L, i83Var);
        this.f1 = new gm(new zt(this, (byte) 4), 320L, i83Var);
        this.N = true;
        this.O = new rx(this, eVar);
        W(eVar.getParentActivity(), eVar);
    }

    public static int A(TL_iv.RichText richText) {
        if (richText instanceof TL_iv.textFixed) {
            return A(richText.parentRichText) | 4;
        }
        if (richText instanceof TL_iv.textItalic) {
            return A(richText.parentRichText) | 2;
        }
        if (richText instanceof TL_iv.textBold) {
            return A(richText.parentRichText) | 1;
        }
        if (richText instanceof TL_iv.textUnderline) {
            return A(richText.parentRichText) | 16;
        }
        if (richText instanceof TL_iv.textStrike) {
            return A(richText.parentRichText) | 32;
        }
        if (richText instanceof TL_iv.textEmail) {
            return A(richText.parentRichText) | 8;
        }
        if (richText instanceof TL_iv.textPhone) {
            return A(richText.parentRichText) | 8;
        }
        if (richText instanceof TL_iv.textUrl) {
            long j = ((TL_iv.textUrl) richText).webpage_id;
            TL_iv.RichText richText2 = richText.parentRichText;
            return j != 0 ? A(richText2) | 512 : A(richText2) | 8;
        }
        if (richText instanceof TL_iv.textSubscript) {
            return A(richText.parentRichText) | 128;
        }
        if (richText instanceof TL_iv.textSuperscript) {
            return A(richText.parentRichText) | 256;
        }
        if (richText instanceof TL_iv.textMarked) {
            return A(richText.parentRichText) | 64;
        }
        if (richText != null) {
            return A(richText.parentRichText);
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x038a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TextPaint B(bu5 bu5Var, TL_iv.RichText richText, TL_iv.RichText richText2, TL_iv.PageBlock pageBlock) {
        int i;
        int i2;
        int v0;
        SparseArray sparseArray;
        int M;
        int v02;
        int M2;
        int M3;
        int M4;
        int M5;
        int i3;
        int M6;
        int i4;
        int M7;
        int A = A(richText2);
        int M8 = cm.M(14.0f);
        ((o) bu5Var).getClass();
        mx mxVar = k1;
        mxVar.getClass();
        SparseArray sparseArray2 = mxVar.x;
        SparseArray sparseArray3 = mxVar.w;
        SparseArray sparseArray4 = mxVar.t;
        SparseArray sparseArray5 = mxVar.c;
        SparseArray sparseArray6 = mxVar.b;
        int M9 = cm.M(hwa.V0 - 16);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            TL_iv.RichText richText3 = ((TL_iv.pageBlockPhoto) pageBlock).caption.text;
            if (richText3 == richText2 || richText3 == richText) {
                M7 = cm.M(14.0f);
                sparseArray5 = sparseArray6;
            } else {
                M7 = cm.M(12.0f);
            }
            M8 = M7;
            v0 = j6c.v0(null, j6c.s6, false);
        } else if (pageBlock instanceof TL_iv.pageBlockMap) {
            TL_iv.RichText richText4 = ((TL_iv.pageBlockMap) pageBlock).caption.text;
            if (richText4 == richText2 || richText4 == richText) {
                M6 = cm.M(14.0f);
                sparseArray5 = sparseArray6;
            } else {
                M6 = cm.M(12.0f);
            }
            M8 = M6;
            v0 = j6c.v0(null, j6c.s6, false);
        } else {
            if (pageBlock instanceof TL_iv.pageBlockTitle) {
                sparseArray = mxVar.d;
                M8 = cm.M(23.0f);
                i2 = j6c.v0(null, j6c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockKicker) {
                sparseArray = mxVar.e;
                M8 = cm.M(14.0f);
                i2 = j6c.v0(null, j6c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
                sparseArray = mxVar.o;
                M8 = cm.M(14.0f);
                i2 = j6c.v0(null, j6c.s6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockFooter) {
                sparseArray = mxVar.p;
                M8 = cm.M(14.0f);
                i2 = j6c.v0(null, j6c.s6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockSubtitle) {
                sparseArray = mxVar.g;
                M8 = cm.M(20.0f);
                i2 = j6c.v0(null, j6c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                sparseArray = mxVar.f;
                M8 = cm.M(20.0f);
                i2 = j6c.v0(null, j6c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                sparseArray = mxVar.h;
                M8 = cm.M(17.0f);
                i2 = j6c.v0(null, j6c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                sparseArray = mxVar.i;
                M8 = cm.M(18.0f);
                i2 = j6c.v0(null, j6c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                sparseArray = mxVar.j;
                M8 = cm.M(16.0f);
                i2 = j6c.v0(null, j6c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                sparseArray = mxVar.k;
                M8 = cm.M(15.0f);
                i2 = j6c.v0(null, j6c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                sparseArray = mxVar.l;
                M8 = cm.M(14.0f);
                i2 = j6c.v0(null, j6c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                sparseArray = mxVar.m;
                M8 = cm.M(13.0f);
                i2 = j6c.v0(null, j6c.A6, false);
            } else {
                if (!(pageBlock instanceof TL_iv.pageBlockHeading6)) {
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                        if (pageblockblockquote.text == richText) {
                            M8 = cm.M(15.0f);
                            i3 = j6c.v0(null, j6c.A6, false);
                        } else if (pageblockblockquote.caption == richText) {
                            M8 = cm.M(14.0f);
                            i3 = j6c.v0(null, j6c.s6, false);
                            sparseArray4 = sparseArray6;
                        } else {
                            sparseArray4 = null;
                            i3 = -65536;
                        }
                        i2 = i3;
                        sparseArray5 = sparseArray4;
                        i = 0;
                    } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                        if (pageblockpullquote.text == richText) {
                            M8 = cm.M(15.0f);
                            i3 = j6c.v0(null, j6c.A6, false);
                        } else if (pageblockpullquote.caption == richText) {
                            M8 = cm.M(14.0f);
                            i3 = j6c.v0(null, j6c.s6, false);
                            sparseArray4 = sparseArray6;
                        } else {
                            i3 = -65536;
                            sparseArray4 = null;
                        }
                        i2 = i3;
                        sparseArray5 = sparseArray4;
                        i = 0;
                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                        int i5 = pageblockpreformatted.codeLength;
                        if (i5 < 0) {
                            i5 = rx6.o(pageblockpreformatted.text).length();
                            pageblockpreformatted.codeLength = i5;
                        }
                        int i6 = i5 > 500 ? 3 : i5 > 220 ? 2 : i5 > 80 ? 1 : 0;
                        SparseArray sparseArray7 = mxVar.s;
                        M8 = cm.M(14 - i6);
                        A |= 4;
                        i = i6 << 16;
                        sparseArray5 = sparseArray7;
                        i2 = j6c.v0(null, j6c.A6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        sparseArray = mxVar.q;
                        M8 = cm.M(16.0f);
                        i2 = j6c.v0(null, j6c.A6, false);
                    } else if (I(pageBlock)) {
                        sparseArray = mxVar.r;
                        M8 = cm.M(16.0f);
                        i2 = j6c.v0(null, j6c.A6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockEmbed) {
                        TL_iv.RichText richText5 = ((TL_iv.pageBlockEmbed) pageBlock).caption.text;
                        if (richText5 == richText2 || richText5 == richText) {
                            M5 = cm.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M5 = cm.M(12.0f);
                        }
                        M8 = M5;
                        v0 = j6c.v0(null, j6c.s6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.RichText richText6 = ((TL_iv.pageBlockSlideshow) pageBlock).caption.text;
                        if (richText6 == richText2 || richText6 == richText) {
                            M4 = cm.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M4 = cm.M(12.0f);
                        }
                        M8 = M4;
                        v0 = j6c.v0(null, j6c.s6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                        TL_iv.RichText richText7 = ((TL_iv.pageBlockCollage) pageBlock).caption.text;
                        if (richText7 == richText2 || richText7 == richText) {
                            M3 = cm.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M3 = cm.M(12.0f);
                        }
                        M8 = M3;
                        v0 = j6c.v0(null, j6c.s6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockEmbedPost) {
                        TL_iv.PageCaption pageCaption = ((TL_iv.pageBlockEmbedPost) pageBlock).caption;
                        if (richText2 == pageCaption.text) {
                            M8 = cm.M(14.0f);
                            v0 = j6c.v0(null, j6c.s6, false);
                            sparseArray5 = sparseArray6;
                        } else if (richText2 == pageCaption.credit) {
                            M8 = cm.M(12.0f);
                            v0 = j6c.v0(null, j6c.s6, false);
                        } else if (richText2 != null) {
                            sparseArray5 = mxVar.u;
                            M8 = cm.M(14.0f);
                            v0 = j6c.v0(null, j6c.A6, false);
                        } else {
                            v0 = -65536;
                            sparseArray5 = null;
                        }
                    } else {
                        if (pageBlock instanceof TL_iv.pageBlockVideo) {
                            if (richText2 == ((TL_iv.pageBlockVideo) pageBlock).caption.text) {
                                M2 = cm.M(14.0f);
                                sparseArray2 = sparseArray3;
                            } else {
                                M2 = cm.M(12.0f);
                            }
                            M8 = M2;
                            v02 = j6c.v0(null, j6c.A6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                            if (richText2 == ((TL_iv.pageBlockAudio) pageBlock).caption.text) {
                                M = cm.M(14.0f);
                                sparseArray2 = sparseArray3;
                            } else {
                                M = cm.M(12.0f);
                            }
                            M8 = M;
                            v02 = j6c.v0(null, j6c.A6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
                            sparseArray = mxVar.y;
                            M8 = cm.M(15.0f);
                            i2 = j6c.v0(null, j6c.s6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                            sparseArray = mxVar.z;
                            M8 = cm.M(15.0f);
                            i2 = j6c.v0(null, j6c.A6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                            sparseArray5 = mxVar.A;
                            M8 = cm.M(15.0f);
                            v0 = j6c.v0(null, j6c.A6, false);
                        } else {
                            i = 0;
                            i2 = -65536;
                            sparseArray5 = null;
                        }
                        i2 = v02;
                        sparseArray5 = sparseArray2;
                        i = 0;
                    }
                    i4 = A & 256;
                    if (i4 == 0 || (A & 128) != 0) {
                        M8 -= cm.M(4.0f);
                    }
                    if (sparseArray5 == null) {
                        if (mxVar.a == null) {
                            TextPaint textPaint = new TextPaint(1);
                            mxVar.a = textPaint;
                            textPaint.setColor(-65536);
                        }
                        mxVar.a.setTextSize(cm.M(14.0f));
                        return mxVar.a;
                    }
                    int i7 = i | A;
                    TextPaint textPaint2 = (TextPaint) sparseArray5.get(i7);
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint(1);
                        if ((A & 4) != 0) {
                            textPaint2.setTypeface(cm.q1("fonts/rmono.ttf"));
                        } else if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
                            textPaint2.setTypeface(cm.o());
                        } else if (bu5Var.a == 1 || (pageBlock instanceof TL_iv.pageBlockTitle) || (pageBlock instanceof TL_iv.pageBlockKicker) || (pageBlock instanceof TL_iv.pageBlockHeader) || (pageBlock instanceof TL_iv.pageBlockSubtitle) || (pageBlock instanceof TL_iv.pageBlockSubheader) || H(pageBlock)) {
                            if ((pageBlock instanceof TL_iv.pageBlockTitle) || (pageBlock instanceof TL_iv.pageBlockHeader) || (pageBlock instanceof TL_iv.pageBlockSubtitle) || (pageBlock instanceof TL_iv.pageBlockSubheader) || H(pageBlock)) {
                                textPaint2.setTypeface(cm.q1("fonts/mw_bold.ttf"));
                            } else if ((A & 1) != 0) {
                                if ((A & 2) != 0) {
                                    textPaint2.setTypeface(Typeface.create("serif", 3));
                                } else {
                                    textPaint2.setTypeface(Typeface.create("serif", 1));
                                }
                            } else if ((A & 2) != 0) {
                                textPaint2.setTypeface(Typeface.create("serif", 2));
                            } else {
                                textPaint2.setTypeface(Typeface.create("serif", 0));
                            }
                        } else if ((A & 1) != 0) {
                            if ((A & 2) != 0) {
                                textPaint2.setTypeface(cm.q1("fonts/rmediumitalic.ttf"));
                            } else {
                                textPaint2.setTypeface(cm.q1("fonts/rmedium.ttf"));
                            }
                        } else if ((A & 2) != 0) {
                            textPaint2.setTypeface(cm.q1("fonts/ritalic.ttf"));
                        }
                        if ((A & 32) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags() | 16);
                        }
                        if ((A & 16) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags() | 8);
                        }
                        if ((A & 8) != 0 || (A & 512) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags());
                            i2 = j6c.v0(null, j6c.D6, false);
                        }
                        if (i4 != 0) {
                            textPaint2.baselineShift -= cm.M(6.0f);
                        } else if ((A & 128) != 0) {
                            textPaint2.baselineShift = cm.M(2.0f) + textPaint2.baselineShift;
                        }
                        textPaint2.setColor(i2);
                        sparseArray5.put(i7, textPaint2);
                    }
                    textPaint2.setTextSize(M8 + M9);
                    return textPaint2;
                }
                sparseArray = mxVar.n;
                M8 = cm.M(12.0f);
                i2 = j6c.v0(null, j6c.A6, false);
            }
            sparseArray5 = sparseArray;
            i = 0;
            i4 = A & 256;
            if (i4 == 0) {
            }
            M8 -= cm.M(4.0f);
            if (sparseArray5 == null) {
            }
        }
        i2 = v0;
        i = 0;
        i4 = A & 256;
        if (i4 == 0) {
        }
        M8 -= cm.M(4.0f);
        if (sparseArray5 == null) {
        }
    }

    public static String C(TL_iv.RichText richText) {
        if (richText instanceof TL_iv.textFixed) {
            return C(((TL_iv.textFixed) richText).text);
        }
        if (richText instanceof TL_iv.textItalic) {
            return C(((TL_iv.textItalic) richText).text);
        }
        if (richText instanceof TL_iv.textBold) {
            return C(((TL_iv.textBold) richText).text);
        }
        if (richText instanceof TL_iv.textUnderline) {
            return C(((TL_iv.textUnderline) richText).text);
        }
        if (richText instanceof TL_iv.textStrike) {
            return C(((TL_iv.textStrike) richText).text);
        }
        if (richText instanceof TL_iv.textEmail) {
            return ((TL_iv.textEmail) richText).email;
        }
        if (richText instanceof TL_iv.textUrl) {
            return ((TL_iv.textUrl) richText).url;
        }
        if (richText instanceof TL_iv.textPhone) {
            return ((TL_iv.textPhone) richText).phone;
        }
        return null;
    }

    public static boolean F() {
        return h1 != null;
    }

    public static boolean H(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6);
    }

    public static boolean I(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof ux) || (pageBlock instanceof wx);
    }

    public static /* synthetic */ WindowInsets J(WindowInsets windowInsets) {
        return Build.VERSION.SDK_INT >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets();
    }

    public static boolean M(sx sxVar) {
        boolean z;
        TL_iv.PageBlock w = w(sxVar.a);
        if (w instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                return true;
            }
        } else if (w instanceof sx) {
            sx sxVar2 = (sx) w;
            TL_iv.PageBlock w2 = w(sxVar2.b);
            if (w2 instanceof TL_iv.pageBlockDetails) {
                TL_iv.pageBlockDetails pageblockdetails2 = (TL_iv.pageBlockDetails) w2;
                if (!pageblockdetails2.open) {
                    pageblockdetails2.open = true;
                    z = true;
                    if (!M(sxVar2) || z) {
                        return true;
                    }
                }
            }
            z = false;
            if (!M(sxVar2)) {
            }
            return true;
        }
        return false;
    }

    public static void R(bu5 bu5Var) {
        if (bu5Var.b == null && bu5Var.f == null) {
            return;
        }
        View view = bu5Var.f;
        bu5Var.c.e(true);
        bu5Var.b = null;
        bu5Var.d = null;
        bu5Var.f = null;
        if (view != null) {
            view.invalidate();
        }
    }

    public static void c(String str, int i, FrameLayout frameLayout, rx rxVar, f6c f6cVar) {
        String r = nx0.r(str);
        long e = ztc.h(i).e();
        noa.B(i).q0(loa.a(e, r));
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
        tL_message.peer_id = tL_peerUser;
        tL_peerUser.user_id = e;
        TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
        tL_message.from_id = tL_peerUser2;
        tL_peerUser2.user_id = e;
        tL_message.message = r;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
        tL_message.media = tL_messageMediaWebPage;
        tL_messageMediaWebPage.webpage = new TLRPC.TL_webPage();
        TLRPC.WebPage webPage = tL_message.media.webpage;
        webPage.url = r;
        webPage.display_url = r;
        v18.f(i).k(v18.J1, new ug7(i, tL_message, false, false));
        new d51(frameLayout, f6cVar).Q(R.raw.saved_messages, 36, cm.Q2(on6.M0(2131742359, null), -1, 0, new ju((Object) rxVar, e, (byte) 0), null)).k(true);
    }

    public static void e0(bu5 bu5Var) {
        TextPaint textPaint = r1;
        if (textPaint != null) {
            textPaint.setColor(j6c.v0(null, j6c.A6, false));
        }
        TextPaint textPaint2 = s1;
        if (textPaint2 != null) {
            textPaint2.setColor(j6c.v0(null, j6c.A6, false));
        }
        TextPaint textPaint3 = l1;
        if (textPaint3 != null) {
            textPaint3.setColor(j6c.v0(null, j6c.A6, false));
        }
        TextPaint textPaint4 = n1;
        if (textPaint4 != null) {
            textPaint4.setColor(j6c.v0(null, j6c.A6, false));
        }
        TextPaint textPaint5 = o1;
        if (textPaint5 != null) {
            textPaint5.setColor(-1);
        }
        TextPaint textPaint6 = p1;
        if (textPaint6 != null) {
            textPaint6.setColor(j6c.v0(null, j6c.A6, false));
        }
        TextPaint textPaint7 = q1;
        if (textPaint7 != null) {
            textPaint7.setColor(j6c.v0(null, j6c.s6, false));
        }
        TextPaint textPaint8 = m1;
        if (textPaint8 != null) {
            textPaint8.setColor(j6c.v0(null, j6c.s6, false));
        }
        o(bu5Var, true);
        mx mxVar = k1;
        mx.a(bu5Var, mxVar.d);
        mx.a(bu5Var, mxVar.e);
        mx.a(bu5Var, mxVar.g);
        mx.a(bu5Var, mxVar.f);
        mx.a(bu5Var, mxVar.h);
        mx.a(bu5Var, mxVar.i);
        mx.a(bu5Var, mxVar.j);
        mx.a(bu5Var, mxVar.k);
        mx.a(bu5Var, mxVar.l);
        mx.a(bu5Var, mxVar.m);
        mx.a(bu5Var, mxVar.n);
        mx.a(bu5Var, mxVar.t);
        mx.a(bu5Var, mxVar.s);
        mx.a(bu5Var, mxVar.q);
        mx.a(bu5Var, mxVar.r);
        mx.a(bu5Var, mxVar.u);
        mx.a(bu5Var, mxVar.w);
        mx.a(bu5Var, mxVar.x);
        mx.a(bu5Var, mxVar.b);
        mx.a(bu5Var, mxVar.c);
        mx.a(bu5Var, mxVar.o);
        mx.a(bu5Var, mxVar.p);
        mx.a(bu5Var, mxVar.v);
        mx.a(bu5Var, mxVar.y);
        mx.a(bu5Var, mxVar.z);
        mx.a(bu5Var, mxVar.A);
    }

    public static SpannableStringBuilder f(int i, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
        }
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) on6.M0(i, null));
        return spannableStringBuilder;
    }

    public static CharSequence g(bu5 bu5Var, dy dyVar, ax axVar) {
        StaticLayout staticLayout;
        if (axVar == null || (staticLayout = axVar.d) == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = axVar.H;
        if (spannableStringBuilder != null) {
            return spannableStringBuilder;
        }
        CharSequence text = staticLayout.getText();
        if (!(text instanceof Spannable)) {
            return text;
        }
        Spannable spannable = (Spannable) text;
        y3c[] y3cVarArr = (y3c[]) spannable.getSpans(0, spannable.length(), y3c.class);
        CharSequence charSequence = text;
        if (y3cVarArr != null) {
            charSequence = text;
            if (y3cVarArr.length != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannable);
                for (y3c y3cVar : y3cVarArr) {
                    int spanStart = spannableStringBuilder2.getSpanStart(y3cVar);
                    int spanEnd = spannableStringBuilder2.getSpanEnd(y3cVar);
                    if (spanStart >= 0 && spanEnd > spanStart) {
                        spannableStringBuilder2.setSpan(new pl(bu5Var, dyVar, y3cVar, (byte) 1), spanStart, spanEnd, 33);
                    }
                }
                axVar.H = spannableStringBuilder2;
                charSequence = spannableStringBuilder2;
            }
        }
        return charSequence;
    }

    public static TL_iv.PageBlock h0(TL_iv.PageBlock pageBlock, sx sxVar) {
        if (pageBlock instanceof ux) {
            ux uxVar = (ux) pageBlock;
            ux uxVar2 = new ux();
            uxVar2.a = uxVar.a;
            uxVar2.b = uxVar.b;
            uxVar2.c = uxVar.c;
            uxVar2.d = h0(uxVar.d, sxVar);
            return uxVar2;
        }
        if (!(pageBlock instanceof wx)) {
            return sxVar;
        }
        wx wxVar = (wx) pageBlock;
        wx wxVar2 = new wx();
        wxVar2.a = wxVar.a;
        wxVar2.b = wxVar.b;
        wxVar2.c = wxVar.c;
        wxVar2.d = h0(wxVar.d, sxVar);
        return wxVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0248, code lost:
    
        if (r0.isShowing() == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017a, code lost:
    
        r17 = new android.graphics.Path();
        r0 = r29.M;
        r5 = r0.size();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0186, code lost:
    
        if (r7 >= r5) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0188, code lost:
    
        r8 = r0.get(r7);
        r7 = r7 + 1;
        r8 = ((b7b) r8).getBounds();
        r17.addRect(r8.left, r8.top, r8.right, r8.bottom, android.graphics.Path.Direction.CW);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01b2, code lost:
    
        r17.computeBounds(new android.graphics.RectF(), false);
        r0 = (float) java.lang.Math.sqrt((r0.height() * r0.height()) + (r0.width() * r0.width()));
        ((b7b) r29.M.get(0)).q = new lu(r28, r29);
        r3 = r29.M;
        r5 = r3.size();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ed, code lost:
    
        if (r7 >= r5) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01ef, code lost:
    
        r8 = r3.get(r7);
        r7 = r7 + 1;
        ((b7b) r8).j(r6, r4, r0, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01fd, code lost:
    
        r28.invalidate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0204, code lost:
    
        if (r28.getParent() == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0206, code lost:
    
        r28.getParent().requestDisallowInterceptTouchEvent(true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean i(bu5 bu5Var, dy dyVar, MotionEvent motionEvent, View view, ax axVar, int i, int i2) {
        k4c k4cVar;
        o oVar;
        Object obj;
        o oVar2;
        byte b;
        k4c k4cVar2;
        b5c[] b5cVarArr;
        boolean z = ((o) bu5Var).z0 == null;
        ji6 ji6Var = bu5Var.c;
        if (!z || view == null) {
            return false;
        }
        o oVar3 = (o) bu5Var;
        if (view.getTag() == null || view.getTag() != "bottomSheet" || (k4cVar = oVar3.U0) == null) {
            k4cVar = oVar3.T0;
        }
        if (k4cVar != null && !k4cVar.e0(view)) {
            return false;
        }
        bu5Var.f = view;
        if (axVar != null) {
            StaticLayout staticLayout = axVar.d;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (motionEvent.getAction() == 0) {
                int lineCount = staticLayout.getLineCount();
                float f = 2.1474836E9f;
                float f2 = 0.0f;
                for (int i3 = 0; i3 < lineCount; i3++) {
                    f2 = Math.max(staticLayout.getLineWidth(i3), f2);
                    f = Math.min(staticLayout.getLineLeft(i3), f);
                }
                float f3 = x;
                float f4 = i + f;
                if (f3 >= f4 && f3 <= f4 + f2 && y >= i2 && y <= staticLayout.getHeight() + i2) {
                    bu5Var.d = axVar;
                    bu5Var.e = i2;
                    if (staticLayout.getText() instanceof Spannable) {
                        int i4 = x - i;
                        int i5 = y - i2;
                        try {
                            int lineForVertical = staticLayout.getLineForVertical(i5);
                            float f5 = i4;
                            int offsetForHorizontal = staticLayout.getOffsetForHorizontal(lineForVertical, f5);
                            float lineLeft = staticLayout.getLineLeft(lineForVertical);
                            if (lineLeft <= f5 && lineLeft + staticLayout.getLineWidth(lineForVertical) >= f5) {
                                Spannable spannable = (Spannable) staticLayout.getText();
                                y3c[] y3cVarArr = (y3c[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, y3c.class);
                                if (y3cVarArr == null || y3cVarArr.length <= 0) {
                                    oVar = oVar3;
                                    obj = "bottomSheet";
                                } else {
                                    y3c y3cVar = y3cVarArr[0];
                                    int spanStart = spannable.getSpanStart(y3cVar);
                                    oVar = oVar3;
                                    obj = "bottomSheet";
                                    int spanEnd = spannable.getSpanEnd(y3cVar);
                                    int i6 = 1;
                                    while (i6 < y3cVarArr.length) {
                                        try {
                                            y3c y3cVar2 = y3cVarArr[i6];
                                            y3c[] y3cVarArr2 = y3cVarArr;
                                            int spanStart2 = spannable.getSpanStart(y3cVar2);
                                            int i7 = i6;
                                            int spanEnd2 = spannable.getSpanEnd(y3cVar2);
                                            if (spanStart > spanStart2 || spanEnd2 > spanEnd) {
                                                spanStart = spanStart2;
                                                y3cVar = y3cVar2;
                                                spanEnd = spanEnd2;
                                            }
                                            i6 = i7 + 1;
                                            y3cVarArr = y3cVarArr2;
                                        } catch (Exception e) {
                                            e = e;
                                            pj4.g(e, true);
                                            if (motionEvent.getAction() == 0) {
                                            }
                                            b = 1;
                                            if (motionEvent.getAction() != 0) {
                                            }
                                            if (view instanceof nv) {
                                            }
                                        }
                                    }
                                    ni6 ni6Var = bu5Var.b;
                                    if (ni6Var != null) {
                                        if (ni6Var.i != y3cVar) {
                                            ji6Var.l(ni6Var, true);
                                        }
                                    }
                                    ni6 ni6Var2 = new ni6(y3cVar, null, f3, y, 0);
                                    bu5Var.b = ni6Var2;
                                    ni6Var2.d(j6c.v0(null, j6c.E6, false) & 872415231);
                                    ji6Var.a(bu5Var.b, bu5Var.d);
                                    try {
                                        ci6 b2 = bu5Var.b.b();
                                        b2.d(staticLayout, spanStart, 0.0f);
                                        TextPaint textPaint = y3cVar.a;
                                        int i8 = textPaint != null ? textPaint.baselineShift : 0;
                                        b2.o = i8 != 0 ? i8 + cm.M(i8 > 0 ? 5.0f : -2.0f) : 0;
                                        staticLayout.getSelectionPath(spanStart, spanEnd, b2);
                                        view.invalidate();
                                    } catch (Exception e2) {
                                        pj4.g(e2, true);
                                    }
                                }
                                ArrayList arrayList = axVar.M;
                                if (arrayList != null && !arrayList.isEmpty() && (b5cVarArr = (b5c[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, b5c.class)) != null) {
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= b5cVarArr.length) {
                                            break;
                                        }
                                        if (b5cVarArr[i9].b()) {
                                            break;
                                        }
                                        i9++;
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            oVar = oVar3;
                            obj = "bottomSheet";
                        }
                    }
                }
            } else {
                oVar = oVar3;
                obj = "bottomSheet";
                if (motionEvent.getAction() == 1) {
                    ni6 ni6Var3 = bu5Var.b;
                    if (ni6Var3 != null) {
                        bu5Var.a(dyVar, (y3c) ni6Var3.i);
                        R(bu5Var);
                    }
                } else if (motionEvent.getAction() == 3) {
                    o8 o8Var = bu5Var.L;
                    if (o8Var != null) {
                    }
                    R(bu5Var);
                }
            }
            if (motionEvent.getAction() == 0) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                oVar2 = oVar;
                if (!oVar2.O0) {
                    b = 1;
                    oVar2.O0 = true;
                    if (oVar2.Q0 == null) {
                        oVar2.Q0 = new zw(oVar2, b);
                    }
                    if (view.getTag() == null || view.getTag() != obj || (k4cVar2 = oVar2.U0) == null) {
                        oVar2.T0.j0(view, (int) x2, (int) y2);
                    } else {
                        k4cVar2.j0(view, (int) x2, (int) y2);
                    }
                    oVar2.j0.postDelayed(oVar2.Q0, ViewConfiguration.getTapTimeout());
                    if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                        oVar2.h();
                    }
                    if (view instanceof nv) {
                        if (bu5Var.d != null) {
                            return b;
                        }
                        return false;
                    }
                    if (bu5Var.b != null) {
                        return b;
                    }
                    return false;
                }
            } else {
                oVar2 = oVar;
            }
            b = 1;
            if (motionEvent.getAction() != 0) {
                oVar2.h();
            }
            if (view instanceof nv) {
            }
        }
        oVar = oVar3;
        obj = "bottomSheet";
        if (motionEvent.getAction() == 0) {
        }
        b = 1;
        if (motionEvent.getAction() != 0) {
        }
        if (view instanceof nv) {
        }
    }

    public static ax m(bu5 bu5Var, View view, CharSequence charSequence, TL_iv.RichText richText, int i, int i2, TL_iv.PageBlock pageBlock, dy dyVar) {
        return n(bu5Var, view, charSequence, richText, i, i2, pageBlock, Layout.Alignment.ALIGN_NORMAL, 0, dyVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:51|(3:52|53|(3:57|(3:(2:61|62)(2:64|65)|63|58)|66))|68|(2:69|70)|(11:74|75|76|(5:79|(1:81)(1:91)|(3:(1:84)(1:88)|85|86)(2:89|90)|87|77)|92|93|94|95|(7:99|100|101|(5:104|(1:106)(1:116)|(3:(1:109)(1:113)|110|111)(2:114|115)|112|102)|117|118|119)|152|119)|157|94|95|(8:97|99|100|101|(1:102)|117|118|119)|152|119) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x039a A[Catch: Exception -> 0x03d0, TryCatch #0 {Exception -> 0x03d0, blocks: (B:101:0x0394, B:102:0x0397, B:104:0x039a, B:106:0x03af, B:110:0x03bc, B:112:0x03c4, B:118:0x03cc), top: B:100:0x0394 }] */
    /* JADX WARN: Type inference failed for: r10v13, types: [android.text.Spanned, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.graphics.Path, ci6] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.text.Layout, android.text.StaticLayout] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r9v11, types: [android.graphics.Path, ci6] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ax n(bu5 bu5Var, View view, CharSequence charSequence, TL_iv.RichText richText, int i, int i2, TL_iv.PageBlock pageBlock, Layout.Alignment alignment, int i3, dy dyVar) {
        bu5 bu5Var2;
        CharSequence z;
        TL_iv.RichText richText2;
        TL_iv.PageBlock pageBlock2;
        TextPaint B;
        ?? r4;
        int i4;
        CharSequence charSequence2;
        StaticLayout staticLayout;
        ?? r12;
        ci6 ci6Var;
        ci6 ci6Var2;
        View view2;
        TL_iv.RichText richText3;
        TL_iv.PageBlock pageBlock3;
        int i5;
        int i6;
        ?? r13;
        ?? r9;
        w3c[] w3cVarArr;
        int i7;
        c4c[] c4cVarArr;
        dy dyVar2;
        if (charSequence != null || (richText != null && !(richText instanceof TL_iv.textEmpty))) {
            int M = i < 0 ? cm.M(10.0f) : i;
            if (charSequence != null) {
                bu5Var2 = bu5Var;
                richText2 = richText;
                z = charSequence;
                pageBlock2 = pageBlock;
            } else {
                bu5Var2 = bu5Var;
                z = z(bu5Var2, dyVar != null ? dyVar.I : null, view, richText, richText, pageBlock, M);
                richText2 = richText;
                pageBlock2 = pageBlock;
            }
            if (!TextUtils.isEmpty(z)) {
                int M2 = cm.M(hwa.V0 - 16);
                if ((pageBlock2 instanceof TL_iv.pageBlockEmbedPost) && richText2 == null) {
                    if (((TL_iv.pageBlockEmbedPost) pageBlock2).author == charSequence) {
                        if (l1 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            l1 = textPaint;
                            ((o) bu5Var2).getClass();
                            textPaint.setColor(j6c.v0(null, j6c.A6, false));
                        }
                        l1.setTextSize(cm.M(15.0f) + M2);
                        B = l1;
                    } else {
                        if (m1 == null) {
                            TextPaint textPaint2 = new TextPaint(1);
                            m1 = textPaint2;
                            ((o) bu5Var2).getClass();
                            textPaint2.setColor(j6c.v0(null, j6c.s6, false));
                        }
                        m1.setTextSize(cm.M(14.0f) + M2);
                        B = m1;
                    }
                } else if (pageBlock2 instanceof TL_iv.pageBlockChannel) {
                    if (n1 == null) {
                        TextPaint textPaint3 = new TextPaint(1);
                        n1 = textPaint3;
                        TextPaint g = cyb.g(textPaint3, 1);
                        o1 = g;
                        g.setTypeface(cm.o());
                    }
                    TextPaint textPaint4 = n1;
                    ((o) bu5Var2).getClass();
                    textPaint4.setColor(j6c.v0(null, j6c.A6, false));
                    n1.setTextSize(cm.M(15.0f));
                    o1.setColor(-1);
                    o1.setTextSize(cm.M(15.0f));
                    B = (dyVar == null || dyVar.J == null) ? n1 : o1;
                } else if (pageBlock2 instanceof yx) {
                    yx yxVar = (yx) pageBlock2;
                    if (charSequence == yxVar.a.articles.get(yxVar.b).title) {
                        if (p1 == null) {
                            TextPaint textPaint5 = new TextPaint(1);
                            p1 = textPaint5;
                            textPaint5.setTypeface(cm.o());
                        }
                        TextPaint textPaint6 = p1;
                        ((o) bu5Var2).getClass();
                        textPaint6.setColor(j6c.v0(null, j6c.A6, false));
                        p1.setTextSize(cm.M(15.0f) + M2);
                        B = p1;
                    } else {
                        TextPaint textPaint7 = q1;
                        if (textPaint7 == null) {
                            textPaint7 = new TextPaint(1);
                            q1 = textPaint7;
                        }
                        ((o) bu5Var2).getClass();
                        textPaint7.setColor(j6c.v0(null, j6c.s6, false));
                        q1.setTextSize(cm.M(14.0f) + M2);
                        B = q1;
                    }
                } else if (!I(pageBlock2) || charSequence == null) {
                    B = B(bu5Var2, richText2, richText2, pageBlock2);
                } else {
                    if (r1 == null) {
                        TextPaint textPaint8 = new TextPaint(1);
                        r1 = textPaint8;
                        ((o) bu5Var2).getClass();
                        textPaint8.setColor(j6c.v0(null, j6c.A6, false));
                    }
                    if (s1 == null) {
                        TextPaint textPaint9 = new TextPaint(1);
                        s1 = textPaint9;
                        ((o) bu5Var2).getClass();
                        textPaint9.setColor(j6c.v0(null, j6c.A6, false));
                    }
                    r1.setTextSize(cm.M(19.0f) + M2);
                    s1.setTextSize(cm.M(16.0f) + M2);
                    B = (!(pageBlock2 instanceof ux) || ((ux) pageBlock2).c.a.ordered) ? s1 : r1;
                }
                CharSequence m = m14.m(z, B.getFontMetricsInt(), false, null, 2);
                if (i3 == 0) {
                    TextPaint textPaint10 = B;
                    r4 = 0;
                    i4 = 1;
                    if (m.charAt(m.length() - 1) == '\n') {
                        m = m.subSequence(0, m.length() - 1);
                    }
                    if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                        charSequence2 = m;
                        staticLayout = new StaticLayout(charSequence2, textPaint10, M, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    } else {
                        charSequence2 = m;
                        staticLayout = new StaticLayout(charSequence2, textPaint10, M, alignment, 1.0f, cm.M(4.0f), false);
                    }
                    r12 = staticLayout;
                    m = charSequence2;
                } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                    i4 = 1;
                    TextPaint textPaint11 = B;
                    r4 = 0;
                    r12 = gib.c(m, textPaint11, M, Layout.Alignment.ALIGN_CENTER, 0.0f, TextUtils.TruncateAt.END, M, i3, true);
                } else {
                    TextPaint textPaint12 = B;
                    r4 = 0;
                    i4 = 1;
                    r12 = gib.c(m, textPaint12, M, alignment, cm.M(4.0f), TextUtils.TruncateAt.END, M, i3, true);
                }
                if (r12 != 0) {
                    CharSequence text = r12.getText();
                    if (i2 >= 0 && !bu5Var2.I.isEmpty() && bu5Var2.J != null && (dyVar2 = ((o) bu5Var2).y0[r4].c) != null) {
                        String lowerCase = m.toString().toLowerCase();
                        int i8 = r4;
                        while (true) {
                            int indexOf = lowerCase.indexOf(bu5Var2.J, i8);
                            if (indexOf < 0) {
                                break;
                            }
                            int length = bu5Var2.J.length() + indexOf;
                            if (indexOf == 0 || cm.L1(lowerCase.charAt(indexOf - 1))) {
                                dyVar2.H.put(bu5Var2.J + pageBlock2 + richText2 + indexOf, Integer.valueOf(r12.getLineTop(r12.getLineForOffset(indexOf)) + i2));
                            }
                            i8 = length;
                        }
                    }
                    boolean z2 = text instanceof Spanned;
                    if (z2) {
                        ?? r10 = (Spanned) text;
                        try {
                            rk[] rkVarArr = (rk[]) r10.getSpans(r4, r10.length(), rk.class);
                            int lineCount = r12.getLineCount();
                            if (rkVarArr != null && rkVarArr.length > 0) {
                                for (int i9 = r4; i9 < rkVarArr.length; i9++) {
                                    if (lineCount <= i4) {
                                        dyVar.n.put(rkVarArr[i9].a, Integer.valueOf(i2));
                                    } else {
                                        HashMap hashMap = dyVar.n;
                                        rk rkVar = rkVarArr[i9];
                                        hashMap.put(rkVar.a, Integer.valueOf(i2 + r12.getLineTop(r12.getLineForOffset(r10.getSpanStart(rkVar)))));
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                        try {
                            c4cVarArr = (c4c[]) r10.getSpans(r4, r10.length(), c4c.class);
                        } catch (Exception unused2) {
                        }
                        if (c4cVarArr != null && c4cVarArr.length > 0) {
                            r13 = new ci6(i4);
                            try {
                                r13.n = r4;
                                for (int i10 = r4; i10 < c4cVarArr.length; i10++) {
                                    int spanStart = r10.getSpanStart(c4cVarArr[i10]);
                                    int spanEnd = r10.getSpanEnd(c4cVarArr[i10]);
                                    r13.d(r12, spanStart, 0.0f);
                                    TextPaint textPaint13 = c4cVarArr[i10].a;
                                    int i11 = textPaint13 != null ? textPaint13.baselineShift : r4;
                                    r13.o = i11 != 0 ? i11 + cm.M(i11 > 0 ? 5.0f : -2.0f) : r4;
                                    r12.getSelectionPath(spanStart, spanEnd, r13);
                                }
                                r13.n = i4;
                            } catch (Exception unused3) {
                            }
                            w3cVarArr = (w3c[]) r10.getSpans(r4, r10.length(), w3c.class);
                            if (w3cVarArr != null && w3cVarArr.length > 0) {
                                r9 = new ci6(i4);
                                try {
                                    r9.n = r4;
                                    for (i7 = r4; i7 < w3cVarArr.length; i7++) {
                                        int spanStart2 = r10.getSpanStart(w3cVarArr[i7]);
                                        int spanEnd2 = r10.getSpanEnd(w3cVarArr[i7]);
                                        r9.d(r12, spanStart2, 0.0f);
                                        TextPaint textPaint14 = w3cVarArr[i7].a;
                                        int i12 = textPaint14 != null ? textPaint14.baselineShift : 0;
                                        r9.o = i12 != 0 ? i12 + cm.M(i12 > 0 ? 5.0f : -2.0f) : 0;
                                        r12.getSelectionPath(spanStart2, spanEnd2, r9);
                                    }
                                    r9.n = i4;
                                } catch (Exception unused4) {
                                }
                                ci6Var = r9;
                                ci6Var2 = r13;
                            }
                            r9 = 0;
                            ci6Var = r9;
                            ci6Var2 = r13;
                        }
                        r13 = 0;
                        w3cVarArr = (w3c[]) r10.getSpans(r4, r10.length(), w3c.class);
                        if (w3cVarArr != null) {
                            r9 = new ci6(i4);
                            r9.n = r4;
                            while (i7 < w3cVarArr.length) {
                            }
                            r9.n = i4;
                            ci6Var = r9;
                            ci6Var2 = r13;
                        }
                        r9 = 0;
                        ci6Var = r9;
                        ci6Var2 = r13;
                    } else {
                        ci6Var = null;
                        ci6Var2 = null;
                    }
                    ax axVar = new ax(bu5Var2);
                    axVar.d = r12;
                    axVar.e = ci6Var2;
                    axVar.f = ci6Var;
                    axVar.n = pageBlock2;
                    axVar.r = richText2;
                    axVar.N = new Stack();
                    axVar.M = new ArrayList();
                    axVar.O = new AtomicReference();
                    if (z2) {
                        richText3 = richText;
                        pageBlock3 = pageBlock;
                        i5 = i4;
                        i6 = 0;
                        view2 = view;
                        b7b.a(view2, r12, -1, -1, (Spanned) text, axVar.N, axVar.M, null);
                    } else {
                        view2 = view;
                        richText3 = richText2;
                        pageBlock3 = pageBlock2;
                        i5 = i4;
                        i6 = 0;
                    }
                    if (view2 != null) {
                        WeakHashMap weakHashMap = F1;
                        ArrayList arrayList = (ArrayList) weakHashMap.get(view2);
                        if (arrayList != null) {
                            int i13 = i6;
                            while (i13 < arrayList.size()) {
                                ax axVar2 = (ax) arrayList.get(i13);
                                if (axVar2.n != pageBlock3 || (richText3 != null && axVar2.r == richText3)) {
                                    axVar2.h(view2);
                                    arrayList.remove(i13);
                                    i13--;
                                }
                                i13 += i5;
                            }
                        }
                        if (richText3 != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                weakHashMap.put(view2, arrayList);
                            }
                            arrayList.add(axVar);
                        }
                        if (view2.isAttachedToWindow()) {
                            axVar.k(view2);
                        }
                    }
                    return axVar;
                }
            }
        }
        return null;
    }

    public static void o(bu5 bu5Var, boolean z) {
        if (v1 == null) {
            v1 = new Paint();
            u1 = new Paint();
            Paint paint = new Paint(1);
            x1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            x1.setStrokeWidth(cm.M(1.0f));
            Paint paint2 = new Paint();
            y1 = paint2;
            paint2.setStyle(style);
            y1.setStrokeWidth(cm.M(1.0f) / 2.0f);
            z1 = new Paint();
            A1 = new Paint();
            B1 = new Paint();
            C1 = new Paint(1);
            D1 = new Paint(1);
            t1 = new Paint();
            w1 = new Paint();
            E1 = new Paint(1);
        } else if (!z) {
            return;
        }
        int v0 = j6c.v0(null, j6c.X5, false);
        D1.setColor(y40.A((float) Color.blue(v0), 0.0722f, (((float) Color.green(v0)) * 0.7152f) + (((float) Color.red(v0)) * 0.2126f), 255.0f) <= 0.705f ? -3041234 : -6551);
        Paint paint3 = C1;
        int i = j6c.E6;
        paint3.setColor(j6c.v0(null, i, false) & 872415231);
        C1.setPathEffect(ci6.c());
        B1.setColor(j6c.v0(null, i, false) & 872415231);
        B1.setPathEffect(ci6.c());
        Paint paint4 = y1;
        int i2 = j6c.e6;
        paint4.setColor(j6c.v0(null, i2, false));
        x1.setColor(j6c.v0(null, i2, false));
        t1.setColor(251658240);
        w1.setColor(j6c.v0(null, j6c.X6, false));
        E1.setColor(j6c.v0(null, i, false) & 872415231);
        E1.setPathEffect(ci6.c());
        int v02 = j6c.v0(null, j6c.G6, false);
        int red = Color.red(v02);
        int green = Color.green(v02);
        int blue = Color.blue(v02);
        A1.setColor(Color.argb(20, red, green, blue));
        z1.setColor(Color.argb(34, red, green, blue));
        int v03 = j6c.v0(null, i, false);
        u1.setColor(Color.argb(20, Color.red(v03), Color.green(v03), Color.blue(v03)));
        v1.setColor(j6c.v0(null, j6c.Fd, false));
    }

    public static void r(Canvas canvas, bu5 bu5Var, TL_iv.PageBlock pageBlock, int i) {
        if (pageBlock == null || bu5Var == null || v1 == null) {
            return;
        }
        int i2 = 0;
        int M = i - (pageBlock.bottom ? cm.M(6.0f) : 0);
        int i3 = pageBlock.quoteLevels;
        if (i3 == 0) {
            if (pageBlock.level > 0) {
                canvas.drawRect(cm.M(18.0f), 0.0f, cm.M(2.0f) + r0, M, v1);
                return;
            }
            return;
        }
        while (i3 != 0) {
            if ((i3 & 1) != 0) {
                canvas.drawRect(cm.M((i2 * 14) + 18), 0.0f, cm.M(2.0f) + r0, M, v1);
            }
            i3 >>>= 1;
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (r0 != null) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void s(bu5 bu5Var, Canvas canvas, j4c j4cVar, int i) {
        k4c k4cVar;
        View view = (View) j4cVar;
        o oVar = (o) bu5Var;
        if (view != null) {
            oVar.getClass();
            if (view.getTag() != null) {
                if (view.getTag() == "bottomSheet") {
                    k4cVar = oVar.U0;
                }
            }
        }
        k4cVar = oVar.T0;
        if (k4cVar != null) {
            k4cVar.Y(canvas, j4cVar, i);
        }
    }

    public static TL_iv.RichText t(int i, TL_iv.PageBlock pageBlock) {
        if (i == 2) {
            TL_iv.RichText t = t(0, pageBlock);
            if (t instanceof TL_iv.textEmpty) {
                t = null;
            }
            TL_iv.RichText t2 = t(1, pageBlock);
            if (t2 instanceof TL_iv.textEmpty) {
                t2 = null;
            }
            if (t != null) {
                if (t2 == null) {
                    return t;
                }
                TL_iv.textPlain textplain = new TL_iv.textPlain();
                textplain.text = " ";
                TL_iv.textConcat textconcat = new TL_iv.textConcat();
                textconcat.texts.add(t);
                textconcat.texts.add(textplain);
                textconcat.texts.add(t2);
                return textconcat;
            }
            if (t2 != null) {
                return t2;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockEmbedPost) {
            TL_iv.pageBlockEmbedPost pageblockembedpost = (TL_iv.pageBlockEmbedPost) pageBlock;
            if (i == 0) {
                return pageblockembedpost.caption.text;
            }
            if (i == 1) {
                return pageblockembedpost.caption.credit;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
            if (i == 0) {
                return pageblockslideshow.caption.text;
            }
            if (i == 1) {
                return pageblockslideshow.caption.credit;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
            if (i == 0) {
                return pageblockphoto.caption.text;
            }
            if (i == 1) {
                return pageblockphoto.caption.credit;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
            TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
            if (i == 0) {
                return pageblockcollage.caption.text;
            }
            if (i == 1) {
                return pageblockcollage.caption.credit;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockEmbed) {
            TL_iv.pageBlockEmbed pageblockembed = (TL_iv.pageBlockEmbed) pageBlock;
            if (i == 0) {
                return pageblockembed.caption.text;
            }
            if (i == 1) {
                return pageblockembed.caption.credit;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return ((TL_iv.pageBlockBlockquote) pageBlock).caption;
            }
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                if (i == 0) {
                    return pageblockvideo.caption.text;
                }
                if (i == 1) {
                    return pageblockvideo.caption.credit;
                }
            } else {
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return ((TL_iv.pageBlockPullquote) pageBlock).caption;
                }
                if (pageBlock instanceof TL_iv.pageBlockAudio) {
                    TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                    if (i == 0) {
                        return pageblockaudio.caption.text;
                    }
                    if (i == 1) {
                        return pageblockaudio.caption.credit;
                    }
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockCover) {
                        return t(i, ((TL_iv.pageBlockCover) pageBlock).cover);
                    }
                    if (pageBlock instanceof TL_iv.pageBlockMap) {
                        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                        if (i == 0) {
                            return pageblockmap.caption.text;
                        }
                        if (i == 1) {
                            return pageblockmap.caption.credit;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static o u() {
        o oVar;
        o oVar2 = h1;
        if (oVar2 != null) {
            return oVar2;
        }
        synchronized (o.class) {
            oVar = h1;
            if (oVar == null) {
                oVar = new o();
                h1 = oVar;
            }
        }
        return oVar;
    }

    public static View v(View view) {
        lm9 lm9Var;
        if (!(view instanceof wv)) {
            return (!(view instanceof zv) || (lm9Var = ((zv) view).d) == null) ? view : v(lm9Var.a);
        }
        lm9 lm9Var2 = ((wv) view).d;
        return lm9Var2 != null ? v(lm9Var2.a) : view;
    }

    public static TL_iv.PageBlock w(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof ux) {
            TL_iv.PageBlock pageBlock2 = ((ux) pageBlock).d;
            return pageBlock2 != null ? w(pageBlock2) : pageBlock2;
        }
        if (!(pageBlock instanceof wx)) {
            return pageBlock;
        }
        TL_iv.PageBlock pageBlock3 = ((wx) pageBlock).d;
        return pageBlock3 != null ? w(pageBlock3) : pageBlock3;
    }

    public static TL_iv.RichText x(TL_iv.RichText richText) {
        if (richText == null) {
            return null;
        }
        if (richText instanceof TL_iv.textFixed) {
            return x(((TL_iv.textFixed) richText).text);
        }
        if (richText instanceof TL_iv.textItalic) {
            return x(((TL_iv.textItalic) richText).text);
        }
        if (richText instanceof TL_iv.textBold) {
            return x(((TL_iv.textBold) richText).text);
        }
        if (richText instanceof TL_iv.textUnderline) {
            return x(((TL_iv.textUnderline) richText).text);
        }
        if (richText instanceof TL_iv.textStrike) {
            return x(((TL_iv.textStrike) richText).text);
        }
        if (richText instanceof TL_iv.textEmail) {
            return x(((TL_iv.textEmail) richText).text);
        }
        if (richText instanceof TL_iv.textUrl) {
            return x(((TL_iv.textUrl) richText).text);
        }
        if (!(richText instanceof TL_iv.textAnchor)) {
            return richText instanceof TL_iv.textSubscript ? x(((TL_iv.textSubscript) richText).text) : richText instanceof TL_iv.textSuperscript ? x(((TL_iv.textSuperscript) richText).text) : richText instanceof TL_iv.textMarked ? x(((TL_iv.textMarked) richText).text) : richText instanceof TL_iv.textPhone ? x(((TL_iv.textPhone) richText).text) : richText instanceof TL_iv.textSpoiler ? x(((TL_iv.textSpoiler) richText).text) : richText;
        }
        x(((TL_iv.textAnchor) richText).text);
        return richText;
    }

    public static CharSequence y(TL_iv.RichText richText) {
        if (richText == null) {
            return "";
        }
        if (richText instanceof TL_iv.textFixed) {
            return y(((TL_iv.textFixed) richText).text);
        }
        if (richText instanceof TL_iv.textItalic) {
            return y(((TL_iv.textItalic) richText).text);
        }
        if (richText instanceof TL_iv.textBold) {
            return y(((TL_iv.textBold) richText).text);
        }
        if (richText instanceof TL_iv.textUnderline) {
            return y(((TL_iv.textUnderline) richText).text);
        }
        if (richText instanceof TL_iv.textStrike) {
            return y(((TL_iv.textStrike) richText).text);
        }
        if (richText instanceof TL_iv.textEmail) {
            return y(((TL_iv.textEmail) richText).text);
        }
        if (richText instanceof TL_iv.textUrl) {
            return y(((TL_iv.textUrl) richText).text);
        }
        if (richText instanceof TL_iv.textPlain) {
            return ((TL_iv.textPlain) richText).text;
        }
        if (richText instanceof TL_iv.textAnchor) {
            return y(((TL_iv.textAnchor) richText).text);
        }
        if (richText instanceof TL_iv.textEmpty) {
            return "";
        }
        if (!(richText instanceof TL_iv.textConcat)) {
            return richText instanceof TL_iv.textSubscript ? y(((TL_iv.textSubscript) richText).text) : richText instanceof TL_iv.textSuperscript ? y(((TL_iv.textSuperscript) richText).text) : richText instanceof TL_iv.textMarked ? y(((TL_iv.textMarked) richText).text) : richText instanceof TL_iv.textPhone ? y(((TL_iv.textPhone) richText).text) : "";
        }
        StringBuilder sb = new StringBuilder();
        int size = richText.texts.size();
        for (int i = 0; i < size; i++) {
            sb.append(y(richText.texts.get(i)));
        }
        return sb;
    }

    public static CharSequence z(bu5 bu5Var, TLRPC.WebPage webPage, View view, TL_iv.RichText richText, TL_iv.RichText richText2, TL_iv.PageBlock pageBlock, int i) {
        TextPaint B;
        if (richText2 == null) {
            return null;
        }
        if (richText2 instanceof TL_iv.textFixed) {
            return z(bu5Var, webPage, view, richText, ((TL_iv.textFixed) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textItalic) {
            return z(bu5Var, webPage, view, richText, ((TL_iv.textItalic) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textBold) {
            return z(bu5Var, webPage, view, richText, ((TL_iv.textBold) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textUnderline) {
            return z(bu5Var, webPage, view, richText, ((TL_iv.textUnderline) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textStrike) {
            return z(bu5Var, webPage, view, richText, ((TL_iv.textStrike) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textEmail) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z(bu5Var, webPage, view, richText, ((TL_iv.textEmail) richText2).text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class);
            if (spannableStringBuilder.length() != 0) {
                spannableStringBuilder.setSpan(new y3c((metricAffectingSpanArr == null || metricAffectingSpanArr.length == 0) ? B(bu5Var, richText, richText2, pageBlock) : null, "mailto:" + C(richText2)), 0, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = 0;
        if (richText2 instanceof TL_iv.textUrl) {
            TL_iv.textUrl texturl = (TL_iv.textUrl) richText2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z(bu5Var, webPage, view, richText, texturl.text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr2 = (MetricAffectingSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), MetricAffectingSpan.class);
            B = (metricAffectingSpanArr2 == null || metricAffectingSpanArr2.length == 0) ? B(bu5Var, richText, richText2, pageBlock) : null;
            Object c4cVar = texturl.webpage_id != 0 ? new c4c(B, C(richText2)) : new y3c(B, C(richText2));
            if (spannableStringBuilder2.length() != 0) {
                spannableStringBuilder2.setSpan(c4cVar, 0, spannableStringBuilder2.length(), 33);
            }
            return spannableStringBuilder2;
        }
        if (richText2 instanceof TL_iv.textPlain) {
            return ((TL_iv.textPlain) richText2).text;
        }
        if (richText2 instanceof TL_iv.textAnchor) {
            TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText2;
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(z(bu5Var, webPage, view, richText, textanchor.text, pageBlock, i));
            String str = textanchor.name;
            rk rkVar = new rk();
            rkVar.a = str.toLowerCase();
            spannableStringBuilder3.setSpan(rkVar, 0, spannableStringBuilder3.length(), 17);
            return spannableStringBuilder3;
        }
        if (!(richText2 instanceof TL_iv.textEmpty)) {
            char c = '\n';
            int i2 = 1;
            if (richText2 instanceof TL_iv.textConcat) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                int size = richText2.texts.size();
                int i3 = 0;
                while (i3 < size) {
                    TL_iv.RichText richText3 = richText2.texts.get(i3);
                    TL_iv.RichText x = x(richText3);
                    int i4 = (i < 0 || !(richText3 instanceof TL_iv.textUrl) || ((TL_iv.textUrl) richText3).webpage_id == j) ? 0 : i2;
                    if (i4 != 0 && spannableStringBuilder4.length() != 0 && spannableStringBuilder4.charAt(spannableStringBuilder4.length() - i2) != c) {
                        spannableStringBuilder4.append((CharSequence) " ");
                        spannableStringBuilder4.setSpan(new m4c(), spannableStringBuilder4.length() - i2, spannableStringBuilder4.length(), 33);
                    }
                    int i5 = i3;
                    int i6 = i2;
                    CharSequence z = z(bu5Var, webPage, view, richText, richText3, pageBlock, i);
                    int A = A(x);
                    int length = spannableStringBuilder4.length();
                    spannableStringBuilder4.append(z);
                    if (A != 0 && !(z instanceof SpannableStringBuilder)) {
                        if ((A & 8) != 0 || (A & 512) != 0) {
                            String C = C(richText3);
                            if (C == null) {
                                C = C(richText);
                            }
                            Object c4cVar2 = (A & 512) != 0 ? new c4c(B(bu5Var, richText, x, pageBlock), C) : new y3c(B(bu5Var, richText, x, pageBlock), C);
                            if (length != spannableStringBuilder4.length()) {
                                spannableStringBuilder4.setSpan(c4cVar2, length, spannableStringBuilder4.length(), 33);
                            }
                        } else if (length != spannableStringBuilder4.length()) {
                            TextPaint B2 = B(bu5Var, richText, x, pageBlock);
                            x3c x3cVar = new x3c();
                            x3cVar.a = B2;
                            spannableStringBuilder4.setSpan(x3cVar, length, spannableStringBuilder4.length(), 33);
                        }
                    }
                    if (i4 != 0 && i5 != size - 1) {
                        spannableStringBuilder4.append((CharSequence) " ");
                        spannableStringBuilder4.setSpan(new m4c(), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    i3 = i5 + 1;
                    i2 = i6;
                    c = '\n';
                    j = 0;
                }
                return spannableStringBuilder4;
            }
            if (richText2 instanceof TL_iv.textSubscript) {
                return z(bu5Var, webPage, view, richText, ((TL_iv.textSubscript) richText2).text, pageBlock, i);
            }
            if (richText2 instanceof TL_iv.textSuperscript) {
                return z(bu5Var, webPage, view, richText, ((TL_iv.textSuperscript) richText2).text, pageBlock, i);
            }
            if (richText2 instanceof TL_iv.textMarked) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(z(bu5Var, webPage, view, richText, ((TL_iv.textMarked) richText2).text, pageBlock, i));
                MetricAffectingSpan[] metricAffectingSpanArr3 = (MetricAffectingSpan[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), MetricAffectingSpan.class);
                if (spannableStringBuilder5.length() != 0) {
                    B = (metricAffectingSpanArr3 == null || metricAffectingSpanArr3.length == 0) ? B(bu5Var, richText, richText2, pageBlock) : null;
                    w3c w3cVar = new w3c();
                    w3cVar.a = B;
                    spannableStringBuilder5.setSpan(w3cVar, 0, spannableStringBuilder5.length(), 33);
                }
                return spannableStringBuilder5;
            }
            if (richText2 instanceof TL_iv.textSpoiler) {
                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(z(bu5Var, webPage, view, richText, ((TL_iv.textSpoiler) richText2).text, pageBlock, i));
                if (spannableStringBuilder6.length() != 0) {
                    a5c a5cVar = new a5c();
                    a5cVar.a |= 256;
                    spannableStringBuilder6.setSpan(new b5c(a5cVar, 0), 0, spannableStringBuilder6.length(), 33);
                }
                return spannableStringBuilder6;
            }
            if (richText2 instanceof TL_iv.textPhone) {
                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(z(bu5Var, webPage, view, richText, ((TL_iv.textPhone) richText2).text, pageBlock, i));
                MetricAffectingSpan[] metricAffectingSpanArr4 = (MetricAffectingSpan[]) spannableStringBuilder7.getSpans(0, spannableStringBuilder7.length(), MetricAffectingSpan.class);
                if (spannableStringBuilder7.length() != 0) {
                    spannableStringBuilder7.setSpan(new y3c((metricAffectingSpanArr4 == null || metricAffectingSpanArr4.length == 0) ? B(bu5Var, richText, richText2, pageBlock) : null, "tel:" + C(richText2)), 0, spannableStringBuilder7.length(), 33);
                }
                return spannableStringBuilder7;
            }
            if (richText2 instanceof TL_iv.textImage) {
                TL_iv.textImage textimage = (TL_iv.textImage) richText2;
                TLRPC.Document a = cy.a(webPage, textimage.document_id);
                TLRPC.Photo e = cy.e(webPage, textimage.photo_id);
                if (a != null) {
                    SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("*");
                    int M = cm.M(textimage.w);
                    int M2 = cm.M(textimage.h);
                    int abs = Math.abs(i);
                    if (M > abs) {
                        M2 = (int) (M2 * (abs / M));
                        M = abs;
                    }
                    if (view != null) {
                        int i7 = j6c.X5;
                        ((o) bu5Var).getClass();
                        boolean z2 = cm.B(j6c.v0(null, i7, false)) <= 0.705f;
                        v3c v3cVar = new v3c();
                        Locale locale = Locale.US;
                        String str2 = M + "_" + M2 + "_i";
                        v3cVar.b = M;
                        v3cVar.c = M2;
                        boolean z3 = z2;
                        ImageReceiver imageReceiver = new ImageReceiver(view);
                        v3cVar.a = imageReceiver;
                        imageReceiver.N0 = true;
                        if (z3) {
                            imageReceiver.k1 = new wzb((byte) 25);
                        }
                        imageReceiver.Y(qy5.b(a), str2, qy5.c(kj4.x(a.thumbs, 90, false, null, false), a), str2, null, -1L, null, webPage, 1);
                        spannableStringBuilder8.setSpan(v3cVar, 0, spannableStringBuilder8.length(), 33);
                    }
                    return spannableStringBuilder8;
                }
                if (e instanceof ejd) {
                    ejd ejdVar = (ejd) e;
                    SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder("*");
                    int M3 = cm.M(textimage.w);
                    int M4 = cm.M(textimage.h);
                    int abs2 = Math.abs(i);
                    if (M3 > abs2) {
                        M4 = (int) (M4 * (abs2 / M3));
                        M3 = abs2;
                    }
                    if (view != null) {
                        v3c v3cVar2 = new v3c();
                        v3cVar2.b = M3;
                        v3cVar2.c = M4;
                        ImageReceiver imageReceiver2 = new ImageReceiver(view);
                        v3cVar2.a = imageReceiver2;
                        imageReceiver2.N0 = true;
                        fjd.g(ejdVar, imageReceiver2, new vc((byte) 10));
                        spannableStringBuilder9.setSpan(v3cVar2, 0, spannableStringBuilder9.length(), 33);
                    }
                    return spannableStringBuilder9;
                }
            } else {
                if (!(richText2 instanceof TL_iv.textMath)) {
                    return "not supported " + richText2;
                }
                TL_iv.textMath textmath = (TL_iv.textMath) richText2;
                if (textmath.bitmap == null && !textmath.tried) {
                    textmath.tried = true;
                    lb6 a2 = lb6.a(textmath.source, cm.M(20.0f), true);
                    if (a2 != null) {
                        textmath.w = a2.b;
                        textmath.h = a2.c;
                        textmath.depth = a2.d;
                        textmath.bitmap = a2.a;
                    }
                }
                if (textmath.bitmap != null) {
                    SpannableStringBuilder spannableStringBuilder10 = new SpannableStringBuilder("￼");
                    Bitmap bitmap = textmath.bitmap;
                    int i8 = textmath.w;
                    int i9 = textmath.h;
                    int i10 = j6c.A6;
                    ((o) bu5Var).getClass();
                    spannableStringBuilder10.setSpan(new v3c(view, bitmap, i8, i9, j6c.v0(null, i10, false), textmath.depth), 0, spannableStringBuilder10.length(), 33);
                    String str3 = textmath.source;
                    if (str3 != null && !str3.isEmpty()) {
                        spannableStringBuilder10.setSpan(new p4c(textmath.source), 0, spannableStringBuilder10.length(), 33);
                    }
                    return spannableStringBuilder10;
                }
                String str4 = textmath.source;
                if (str4 != null) {
                    return str4;
                }
            }
        }
        return "";
    }

    public final void D() {
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.j0;
        rx rxVar = this.O;
        boolean z = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            float width = rxVar != null ? rxVar.M * rxVar.c.getWidth() : this.k0.getX();
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = r0.getMeasuredWidth() - width;
            if (rxVar != null) {
                animatorSet.playTogether(rxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, (Property<a, Float>) View.TRANSLATION_X, r0.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, r0.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / r0.getMeasuredWidth()) * measuredWidth), v18.Y3));
            animatorSet.setInterpolator(i83.h);
            animatorSet.addListener(new d(this));
            animatorSet.start();
            this.Y0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        articleViewer$WindowView.e = true;
        articleViewer$WindowView.h = this.N0;
        this.y0[1].setVisibility(0);
        this.y0[1].setAlpha(1.0f);
        this.y0[1].setTranslationX(0.0f);
        this.y0[0].setBackgroundColor(rxVar == null ? 0 : this.p0.getColor());
        c0(-1, arrayList.get(arrayList.size() - 2), true);
        m mVar = this.y0[0];
        mVar.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        mVar.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y0[0], (Property<m, Float>) View.TRANSLATION_X, mVar.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(i83.h);
        animatorSet2.addListener(new e(this));
        animatorSet2.start();
        vu vuVar = this.l0;
        m mVar2 = this.y0[0];
        vuVar.setMenuColors((mVar2 == null || !hwa.r0) ? j6c.v0(null, j6c.yl, false) : mVar2.getBackgroundColor());
        vu vuVar2 = this.l0;
        m mVar3 = this.y0[0];
        vuVar2.d((mVar3 == null || !hwa.r0) ? j6c.v0(null, j6c.yl, false) : mVar3.getActionBarColor(), true);
        vu vuVar3 = this.l0;
        m mVar4 = this.y0[0];
        vuVar3.setIsTonsite(mVar4 != null && mVar4.d());
        vu vuVar4 = this.l0;
        m mVar5 = this.y0[0];
        if (mVar5 != null && mVar5.c()) {
            z = true;
        }
        vuVar4.setIsLocal(z);
        this.Y0 = true;
    }

    public final void E(int i) {
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.j0;
        rx rxVar = this.O;
        boolean z = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            float width = rxVar != null ? rxVar.M * rxVar.c.getWidth() : this.k0.getX();
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = r9.getMeasuredWidth() - width;
            if (rxVar != null) {
                animatorSet.playTogether(rxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, (Property<a, Float>) View.TRANSLATION_X, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, r9.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / r9.getMeasuredWidth()) * measuredWidth), v18.Y3));
            animatorSet.setInterpolator(i83.h);
            animatorSet.addListener(new f(this));
            animatorSet.start();
            this.Y0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        this.y0[1].setVisibility(0);
        this.y0[1].setAlpha(1.0f);
        this.y0[1].setTranslationX(0.0f);
        this.y0[0].setBackgroundColor(rxVar == null ? 0 : this.p0.getColor());
        c0(-1, arrayList.get(i), true);
        m mVar = this.y0[0];
        mVar.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        mVar.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y0[0], (Property<m, Float>) View.TRANSLATION_X, mVar.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(i83.h);
        animatorSet2.addListener(new g(this, i));
        animatorSet2.start();
        vu vuVar = this.l0;
        m mVar2 = this.y0[0];
        vuVar.setMenuColors((mVar2 == null || !hwa.r0) ? j6c.v0(null, j6c.yl, false) : mVar2.getBackgroundColor());
        vu vuVar2 = this.l0;
        m mVar3 = this.y0[0];
        vuVar2.d((mVar3 == null || !hwa.r0) ? j6c.v0(null, j6c.yl, false) : mVar3.getActionBarColor(), true);
        vu vuVar3 = this.l0;
        m mVar4 = this.y0[0];
        vuVar3.setIsTonsite(mVar4 != null && mVar4.d());
        vu vuVar4 = this.l0;
        m mVar5 = this.y0[0];
        if (mVar5 != null && mVar5.c()) {
            z = true;
        }
        vuVar4.setIsLocal(z);
        this.Y0 = true;
    }

    public final boolean G() {
        ArrayList arrayList = this.h0;
        return arrayList.size() > 0 && (arrayList.get(0) instanceof TLRPC.WebPage);
    }

    public final void K() {
        this.Z = false;
        int i = 0;
        while (true) {
            m[] mVarArr = this.y0;
            if (i < mVarArr.length) {
                mVarArr[i].a();
                i++;
            } else {
                try {
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
        this.P.getWindow().clearFlags(128);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.R;
            if (i2 >= arrayList.size()) {
                this.k0.post(new zt(this, (byte) 11));
                v18.f(this.b0).k(v18.f1, new Object[0]);
                return;
            } else {
                ((j) arrayList.get(i2)).a(false);
                i2++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v43, types: [org.telegram.tgnet.TLRPC$WebPage] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Object, org.telegram.ui.o] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean, int] */
    public final boolean L(ug7 ug7Var, TLRPC.TL_webPage tL_webPage, String str, String str2) {
        TLRPC.TL_webPage tL_webPage2;
        boolean z;
        int lastIndexOf;
        String substring;
        boolean z2;
        ?? r5;
        TL_iv.Page page;
        if (this.P == null) {
            return false;
        }
        rx rxVar = this.O;
        if (rxVar == null && this.Z) {
            return false;
        }
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && (eVar.getParentLayout() instanceof ActionBarLayout)) {
            cm.w1((ActionBarLayout) this.Q.getParentLayout());
        }
        if (ug7Var != null) {
            tL_webPage2 = tL_webPage == null ? ug7Var.k.media.webpage : tL_webPage;
            z = (tL_webPage2 == null || (page = tL_webPage2.cached_page) == null || page.local == null) ? false : true;
            for (int i = 0; i < ug7Var.k.entities.size(); i++) {
                TLRPC.MessageEntity messageEntity = ug7Var.k.entities.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                    try {
                        String str3 = ug7Var.k.message;
                        int i2 = messageEntity.offset;
                        ?? lowerCase = str3.substring(i2, messageEntity.length + i2).toLowerCase();
                        ?? lowerCase2 = !TextUtils.isEmpty(tL_webPage2.cached_page.url) ? tL_webPage2.cached_page.url.toLowerCase() : tL_webPage2.url.toLowerCase();
                        if (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase)) {
                            int lastIndexOf2 = lowerCase.lastIndexOf(35);
                            if (lastIndexOf2 == -1) {
                                break;
                            }
                            substring = lowerCase.substring(lastIndexOf2 + 1);
                            break;
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
            }
            substring = null;
        } else if (str == null || (lastIndexOf = str.lastIndexOf(35)) == -1) {
            tL_webPage2 = tL_webPage;
            z = false;
            substring = null;
        } else {
            substring = str.substring(lastIndexOf + 1);
            tL_webPage2 = tL_webPage;
            z = false;
        }
        ArrayList arrayList = this.h0;
        if (rxVar == null || arrayList.isEmpty()) {
            z2 = z;
            r5 = 0;
        } else {
            z2 = z;
            r5 = 1;
        }
        if (r5 == 0) {
            arrayList.clear();
            this.k0.setTranslationX(0.0f);
            if (rxVar != null) {
                rxVar.M = 0.0f;
                rxVar.c.invalidate();
                rxVar.u();
                rxVar.r();
            }
            this.k0.setTranslationY(0.0f);
            this.y0[0].setTranslationY(0.0f);
            this.y0[0].setTranslationX(0.0f);
            this.y0[1].setTranslationX(0.0f);
            this.y0[0].setAlpha(1.0f);
            this.j0.setInnerTranslationX(0.0f);
            this.y0[0].f();
            V(cm.M(56.0f));
        }
        if (rxVar != null && nx0.U0) {
            rxVar.a.d();
        }
        if (tL_webPage2 != null) {
            boolean e2 = e(tL_webPage2, substring, r5);
            if (!z2) {
                String str4 = (e2 || substring == null) ? null : substring;
                TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                tL_messages_getWebPage.url = tL_webPage2.url;
                TL_iv.Page page2 = tL_webPage2.cached_page;
                if ((page2 instanceof TL_iv.TL_pagePart_layer82) || page2.part) {
                    tL_messages_getWebPage.hash = 0;
                } else {
                    tL_messages_getWebPage.hash = tL_webPage2.hash;
                }
                int i3 = ug7Var != null ? ug7Var.K1 : ztc.w0;
                ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getWebPage, new nu((o) this, i3, tL_webPage2, ug7Var, (boolean) r5, str4));
            }
        } else {
            d(r5, str2);
        }
        vu vuVar = this.l0;
        if (vuVar != null && r5 == 0) {
            vuVar.setIsLocal(this.y0[0].c());
        }
        this.X = null;
        if (rxVar != null) {
            if (r5 == 0) {
                cm.E2(this.j0);
                rxVar.d = this.j0;
                rxVar.A();
                rxVar.c.addView(this.j0, zdf.c(-1.0f, -1));
            }
        } else if (this.Z) {
            this.i0.flags &= -17;
            ((WindowManager) this.P.getSystemService("window")).updateViewLayout(this.j0, this.i0);
        } else {
            WindowManager windowManager = (WindowManager) this.P.getSystemService("window");
            if (this.a0) {
                try {
                    windowManager.removeView(this.j0);
                } catch (Exception unused) {
                }
            }
            try {
                WindowManager.LayoutParams layoutParams = this.i0;
                layoutParams.flags = -2013200384;
                if (Build.VERSION.SDK_INT >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                this.j0.setFocusable(false);
                this.k0.setFocusable(false);
                windowManager.addView(this.j0, this.i0);
            } catch (Exception e3) {
                pj4.g(e3, true);
                return false;
            }
        }
        this.Z = true;
        this.d0 = (byte) 1;
        if (r5 == 0) {
            if (rxVar == null) {
                this.j0.setAlpha(0.0f);
                this.k0.setAlpha(0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, (Property<ArticleViewer$WindowView, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.k0, (Property<a, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.j0, (Property<ArticleViewer$WindowView, Float>) View.TRANSLATION_X, cm.M(56.0f), 0.0f));
                this.e0 = new zt(this, (byte) 9);
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(this.g0);
                animatorSet.addListener(new zu(this));
                this.f0 = System.currentTimeMillis();
                cm.f3(new fi2(this, animatorSet, (byte) 27));
            } else if (r5 != 0) {
                rxVar.a.e();
            } else if (!rxVar.h) {
                rxVar.q(rxVar.b);
                rxVar.o();
            }
        }
        this.k0.setLayerType(2, null);
        return true;
    }

    public final void N(long j, TLRPC.User user) {
        if (user == null || !(this.P instanceof LaunchActivity)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putString("botUser", "webpage" + j);
        ((LaunchActivity) this.P).u0(new zw1(bundle), false, true);
        l(false, true);
    }

    public final void O(String str, String str2, uu uuVar) {
        Activity activity = this.P;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        m mVar = this.y0[0];
        if (mVar == null || !mVar.c()) {
            P(str, str2, uuVar);
            return;
        }
        String M0 = on6.M0(2131747388, null);
        int indexOf = M0.indexOf("%");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(M0, str));
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new URLSpan(str), indexOf, str.length() + indexOf, 33);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, this.P);
        String M02 = on6.M0(2131747385, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M02;
        eeVar.X = spannableStringBuilder;
        eeVar.l0 = false;
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(on6.M0(2131747423, null), new ou((Object) this, (Object) str, (Object) str2, (Object) uuVar, (byte) 0));
        alertDialog$Builder.o();
    }

    public final void P(String str, String str2, uu uuVar) {
        rx rxVar;
        uu uuVar2 = this.R0;
        if (uuVar2 != null) {
            uuVar2.a(false);
        }
        this.R0 = uuVar;
        if (this.K0 != 0) {
            ConnectionsManager.getInstance(this.b0).cancelRequest(this.K0, false);
            this.K0 = 0;
        }
        boolean[] zArr = new boolean[1];
        if (l21.n(this.P, str, false)) {
            if (!this.h0.isEmpty() || (rxVar = this.O) == null) {
                return;
            }
            rxVar.a(false);
            return;
        }
        pu puVar = new pu(this, str, zArr, uuVar);
        int i = this.M0 + 1;
        this.M0 = i;
        Z(true);
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = str;
        tL_messages_getWebPage.hash = 0;
        this.K0 = ConnectionsManager.getInstance(this.b0).sendRequest(tL_messages_getWebPage, new qu(this, i, uuVar, str2, puVar, tL_messages_getWebPage));
        if (uuVar != null) {
            uuVar.b = new ir7((Object) this, i, (Object) uuVar, (byte) 5);
            uuVar.d();
        }
    }

    public final void Q() {
        TextView textView = this.G0;
        if (textView != null) {
            int i = j6c.c6;
            w2a c0 = j6c.c0(j6c.v0(null, i, false), 2, -1);
            i7c M = m7c.M(i);
            textView.setBackground(c0);
            m7c.j(textView, c0, null, M, null);
            m7c.X(this.G0, j6c.y8, null);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.F0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            m7c.h(j6c.A8, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
        ImageView imageView = this.v0;
        if (imageView != null) {
            m7c.s(imageView, j6c.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.v0;
            int i2 = j6c.t8;
            m7c.R(imageView2, j6c.c0(j6c.v0(null, i2, false), 1, -1), null, m7c.M(i2), null);
        }
        ImageView imageView3 = this.w0;
        if (imageView3 != null) {
            m7c.s(imageView3, j6c.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView4 = this.w0;
            int i3 = j6c.t8;
            m7c.R(imageView4, j6c.c0(j6c.v0(null, i3, false), 1, -1), null, m7c.M(i3), null);
        }
        ko koVar = this.x0;
        if (koVar != null) {
            m7c.U(koVar, j6c.A6, null);
        }
        vu vuVar = this.l0;
        if (vuVar != null) {
            m mVar = this.y0[0];
            vuVar.setMenuColors((mVar == null || !hwa.r0) ? j6c.v0(null, j6c.yl, false) : mVar.getBackgroundColor());
            vu vuVar2 = this.l0;
            m mVar2 = this.y0[0];
            vuVar2.d((mVar2 == null || !hwa.r0) ? j6c.v0(null, j6c.yl, false) : mVar2.getActionBarColor(), true);
        }
        this.p0.setColor(j6c.v0(null, j6c.yl, false));
    }

    public final void S() {
        int K0;
        m mVar = this.y0[0];
        if (mVar.c.I == null || (K0 = mVar.d.K0()) == -1) {
            return;
        }
        View m = this.y0[0].d.m(K0);
        int top = m != null ? m.getTop() : 0;
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).edit();
        String str = "article" + this.y0[0].c.I.id;
        SharedPreferences.Editor putInt = edit.putInt(str, K0).putInt(str.concat("o"), top);
        String concat = str.concat("r");
        Point point = cm.q;
        putInt.putBoolean(concat, point.x > point.y).commit();
    }

    public final boolean T(String str, boolean z) {
        byte b = 0;
        Integer num = 0;
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase();
            Integer num2 = (Integer) this.y0[0].c.h.get(lowerCase);
            if (num2 != null) {
                TL_iv.textAnchor textanchor = (TL_iv.textAnchor) this.y0[0].c.r.get(lowerCase);
                byte b2 = 1;
                if (textanchor != null) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    boolean isEmpty = TextUtils.isEmpty(this.y0[0].c.I.cached_page.url);
                    m[] mVarArr = this.y0;
                    pageblockparagraph.text = fjd.d(textanchor.text, !isEmpty ? mVarArr[0].c.I.cached_page.url.toLowerCase() : mVarArr[0].c.I.url.toLowerCase(), lowerCase);
                    this.y0[0].c.getClass();
                    int I = dy.I(pageblockparagraph);
                    co9 x = this.y0[0].c.x(null, I);
                    View view = x.a;
                    this.y0[0].c.H(I, x, pageblockparagraph, 0, 0, false);
                    jz0 i = wz8.i(this.P, false, 1, null);
                    i.w0 = false;
                    i.x0 = false;
                    LinearLayout linearLayout = new LinearLayout(this.P);
                    linearLayout.setOrientation(1);
                    k4c k4cVar = new k4c();
                    this.U0 = k4cVar;
                    k4cVar.Q(linearLayout);
                    this.U0.D = new xu(this, b2);
                    ac acVar = new ac(this.P, (byte) 11);
                    acVar.setTextSize(1, 16.0f);
                    acVar.setTypeface(cm.o());
                    acVar.setText(on6.M0(2131748877, null));
                    acVar.setGravity((this.y0[0].c.K ? 5 : 3) | 16);
                    acVar.setTextColor(j6c.v0(null, j6c.A6, false));
                    acVar.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
                    linearLayout.addView(acVar, new LinearLayout.LayoutParams(-1, cm.M(48.0f) + 1));
                    view.setTag("bottomSheet");
                    linearLayout.addView(view, zdf.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                    v4c m = this.U0.m(this.P);
                    gfa gfaVar = new gfa(this, this.P, linearLayout, b2);
                    i.A0 = new su(this, b);
                    gfaVar.addView(linearLayout, -1, -2);
                    gfaVar.addView(m, -1, -2);
                    i.Q = gfaVar;
                    if (this.T0.w()) {
                        this.T0.e(false);
                    }
                    this.M = i;
                    Y(i);
                    return true;
                }
                if (num2.intValue() >= 0 && num2.intValue() < this.y0[0].c.e.size()) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) this.y0[0].c.e.get(num2.intValue());
                    TL_iv.PageBlock w = w(pageBlock);
                    if ((w instanceof sx) && M((sx) w)) {
                        this.y0[0].c.M();
                        this.y0[0].c.f();
                    }
                    int indexOf = this.y0[0].c.d.indexOf(pageBlock);
                    if (indexOf != -1) {
                        num2 = Integer.valueOf(indexOf);
                    }
                    Integer num3 = (Integer) this.y0[0].c.n.get(lowerCase);
                    if (num3 != null) {
                        if (num3.intValue() == -1) {
                            this.y0[0].c.getClass();
                            int I2 = dy.I(pageBlock);
                            co9 x2 = this.y0[0].c.x(null, I2);
                            this.y0[0].c.H(I2, x2, pageBlock, 0, 0, false);
                            x2.a.measure(View.MeasureSpec.makeMeasureSpec(this.y0[0].b.getMeasuredWidth(), TLObject.FLAG_30), 0);
                            Integer num4 = (Integer) this.y0[0].c.n.get(lowerCase);
                            if (num4.intValue() != -1) {
                                num = num4;
                            }
                        } else {
                            num = num3;
                        }
                    }
                    if (this.y0[0].c.M) {
                        num2 = Integer.valueOf(num2.intValue() + 1);
                    }
                    if (!z) {
                        this.y0[0].d.g1(num2.intValue(), (-cm.M(56.0f)) - num.intValue());
                        return true;
                    }
                    tu tuVar = new tu(this.y0[0].getContext());
                    tuVar.a = num2.intValue();
                    tuVar.s = (-cm.M(56.0f)) - num.intValue();
                    this.y0[0].d.v0(tuVar);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(int i) {
        int size;
        int i2;
        TL_iv.PageBlock pageBlock;
        sx sxVar;
        TL_iv.PageBlock pageBlock2;
        if (i < 0 || i >= this.I.size()) {
            f0();
            return;
        }
        this.K = i;
        f0();
        nx nxVar = (nx) this.I.get(i);
        TL_iv.PageBlock w = w(nxVar.c);
        int size2 = this.y0[0].c.e.size();
        for (int i3 = 0; i3 < size2; i3++) {
            TL_iv.PageBlock pageBlock3 = (TL_iv.PageBlock) this.y0[0].c.e.get(i3);
            if ((pageBlock3 instanceof sx) && ((pageBlock2 = (sxVar = (sx) pageBlock3).b) == nxVar.c || pageBlock2 == w)) {
                if (M(sxVar)) {
                    this.y0[0].c.M();
                    this.y0[0].c.f();
                }
                size = this.y0[0].c.d.size();
                i2 = 0;
                while (true) {
                    if (i2 < size) {
                        i2 = -1;
                        break;
                    }
                    TL_iv.PageBlock pageBlock4 = (TL_iv.PageBlock) this.y0[0].c.d.get(i2);
                    TL_iv.PageBlock pageBlock5 = nxVar.c;
                    if (pageBlock4 == pageBlock5 || pageBlock4 == w || ((pageBlock4 instanceof sx) && ((pageBlock = ((sx) pageBlock4).b) == pageBlock5 || pageBlock == w))) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    return;
                }
                if ((w instanceof sx) && M((sx) w)) {
                    this.y0[0].c.M();
                    this.y0[0].c.f();
                }
                String str = this.J + nxVar.c + nxVar.b + nxVar.a;
                Integer num = (Integer) this.y0[0].c.H.get(str);
                if (num == null) {
                    dy dyVar = this.y0[0].c;
                    TL_iv.PageBlock pageBlock6 = nxVar.c;
                    dyVar.getClass();
                    int I = dy.I(pageBlock6);
                    co9 x = this.y0[0].c.x(null, I);
                    this.y0[0].c.H(I, x, nxVar.c, 0, 0, false);
                    x.a.measure(View.MeasureSpec.makeMeasureSpec(this.y0[0].b.getMeasuredWidth(), TLObject.FLAG_30), 0);
                    num = (Integer) this.y0[0].c.H.get(str);
                    if (num == null) {
                        num = 0;
                    }
                }
                yu yuVar = new yu(this.y0[0].getContext());
                if (this.y0[0].c.M) {
                    i2++;
                }
                yuVar.a = i2;
                yuVar.s = -(cm.M(100.0f) + ((this.N0 - cm.M(56.0f)) - num.intValue()));
                yuVar.t = 1.2f;
                this.y0[0].d.v0(yuVar);
                this.y0[0].b.m1();
                return;
            }
        }
        size = this.y0[0].c.d.size();
        i2 = 0;
        while (true) {
            if (i2 < size) {
            }
            i2++;
        }
        if (i2 != -1) {
        }
    }

    public final void V(int i) {
        vu vuVar = this.l0;
        if (vuVar == null || vuVar.a0 || vuVar.d0) {
            return;
        }
        int j = Utilities.j(i, cm.M(56.0f), cm.M(24.0f));
        this.N0 = j;
        this.l0.setHeight(j);
        this.T0.x = this.N0;
        int i2 = 0;
        while (true) {
            m[] mVarArr = this.y0;
            if (i2 >= mVarArr.length) {
                return;
            }
            mVarArr[i2].b.setTopGlowOffset(this.N0);
            i2++;
        }
    }

    public final void W(Activity activity, org.telegram.ui.ActionBar.e eVar) {
        rx rxVar;
        ae6 ae6Var = this.Z0;
        if (ae6Var != null) {
            ae6Var.a();
            this.Z0 = null;
        }
        this.Z0 = LaunchActivity.c0();
        this.Q = eVar;
        int currentAccount = !(eVar instanceof m84) ? eVar.getCurrentAccount() : ztc.w0;
        this.b0 = currentAccount;
        v18.f(currentAccount).b(this, v18.g2);
        v18.f(this.b0).b(this, v18.h2);
        v18.f(this.b0).b(this, v18.i2);
        v18.f(this.b0).b(this, v18.j2);
        v18.f(this.b0).b(this, v18.n4);
        Activity activity2 = this.P;
        if (activity2 == activity || !(activity2 == null || !this.N || (rxVar = this.O) == null || rxVar.e == null)) {
            e0(this);
            Q();
            return;
        }
        this.P = activity;
        byte b = 0;
        this.a = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).getInt("font_type", 0);
        o(this, false);
        this.p0 = new Paint();
        this.q0 = activity.getResources().getDrawable(R.drawable.layer_shadow);
        this.r0 = new Paint();
        ArticleViewer$WindowView articleViewer$WindowView = new ArticleViewer$WindowView(this, activity);
        this.j0 = articleViewer$WindowView;
        articleViewer$WindowView.setWillNotDraw(false);
        byte b2 = 1;
        this.j0.setClipChildren(true);
        this.j0.setFocusable(false);
        a aVar = new a(this, activity);
        this.k0 = aVar;
        this.j0.addView(aVar, zdf.e(-1, -1, 51));
        if (this.O == null) {
            this.j0.setFitsSystemWindows(true);
            this.k0.setOnApplyWindowInsetsListener(new vt(b));
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.T = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        this.T.setVisibility(4);
        this.j0.addView(this.T, zdf.c(-1.0f, -1));
        iy iyVar = new iy(activity);
        this.V = iyVar;
        iyVar.setVisibility(0);
        this.V.setBackgroundColor(-16777216);
        byte b3 = 17;
        this.T.addView(this.V, zdf.e(-1, -1, 17));
        this.U = new TextureView(activity);
        byte b4 = 2;
        this.y0 = new m[2];
        int i = 0;
        while (true) {
            m[] mVarArr = this.y0;
            byte b5 = 14;
            if (i >= mVarArr.length) {
                break;
            }
            m mVar = new m(this, activity);
            mVarArr[i] = mVar;
            mVar.setVisibility(i == 0 ? 0 : 8);
            this.k0.addView(mVar, zdf.d(-1, -1.0f, v18.D1, 0.0f, 0.0f, 0.0f, 0.0f));
            mVar.b.setOnItemLongClickListener(new yt(this));
            mVar.b.setOnItemClickListener(new n(this, mVar, b5));
            i++;
        }
        this.k0.addView(new FrameLayout(activity), zdf.d(-1, -1.0f, v18.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.A0.setColor(-16777216);
        this.B0.setColor(-16777216);
        this.E0.setColor(-14408666);
        this.C0.setColor(-16777216);
        vu vuVar = new vu(this, activity);
        this.l0 = vuVar;
        vuVar.i0 = this.O != null;
        this.k0.addView(vuVar, zdf.e(-1, -2, 48));
        this.l0.setOnClickListener(new s(this, activity, b3));
        this.l0.f0.addTextChangedListener(new d7(this, b2));
        ib ibVar = new ib(activity);
        this.m0 = ibVar;
        ibVar.setOpenProgress(0.0f);
        byte b6 = 3;
        this.m0.x.l(new x(this, b6));
        this.k0.addView(this.m0, zdf.c(-1.0f, -1));
        this.n0 = new zt(this, b);
        this.l0.P.setOnClickListener(new xt(this, b4));
        this.l0.P.setOnLongClickListener(new au(this, b));
        this.l0.setMenuListener(new x0(this, activity, b4));
        this.l0.S.setOnClickListener(new xt(this, b6));
        b6 b6Var = new b6(this.P, b2);
        this.u0 = b6Var;
        b6Var.setOnTouchListener(new s8((byte) 14));
        this.u0.setWillNotDraw(false);
        this.u0.setTranslationY(cm.M(51.0f));
        this.u0.setVisibility(4);
        this.u0.setFocusable(true);
        this.u0.setFocusableInTouchMode(true);
        this.u0.setClickable(true);
        this.u0.setPadding(0, cm.M(3.0f), 0, 0);
        this.k0.addView(this.u0, zdf.e(-1, 51, 80));
        new k96(this.j0, false, new wt(this, b));
        ImageView imageView = new ImageView(this.P);
        this.v0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.v0.setImageResource(R.drawable.msg_go_up);
        ImageView imageView2 = this.v0;
        int i2 = j6c.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView2, i2, null, mode);
        ImageView imageView3 = this.v0;
        int i3 = j6c.t8;
        m7c.R(imageView3, j6c.c0(j6c.v0(null, i3, false), 1, -1), null, m7c.M(i3), null);
        this.u0.addView(this.v0, zdf.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
        this.v0.setOnClickListener(new xt(this, b));
        this.v0.setContentDescription(on6.M0(2131754774, null));
        ImageView imageView4 = new ImageView(this.P);
        this.w0 = imageView4;
        imageView4.setScaleType(scaleType);
        this.w0.setImageResource(R.drawable.msg_go_down);
        m7c.s(this.w0, i2, null, mode);
        m7c.R(this.w0, j6c.c0(j6c.v0(null, i3, false), 1, -1), null, m7c.M(i3), null);
        this.u0.addView(this.w0, zdf.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w0.setOnClickListener(new xt(this, b2));
        this.w0.setContentDescription(on6.M0(2131754773, null));
        ko koVar = new ko(this.P, true, true, true);
        this.x0 = koVar;
        koVar.setScaleProperty(0.6f);
        this.x0.b(0.4f, 350L, i83.h);
        m7c.U(this.x0, i2, null);
        this.x0.setTextSize(cm.M(15.0f));
        this.x0.setTypeface(cm.o());
        this.x0.setGravity(3);
        this.x0.getDrawable().N = cm.q.x;
        this.u0.addView(this.x0, zdf.d(-2, -2.0f, 19, 18.0f, 0.0f, 108.0f, 0.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.i0 = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 98;
        layoutParams.softInputMode = 48;
        layoutParams.flags = 131072;
        int v0 = this.O == null ? j6c.v0(null, j6c.U6, true) : j6c.v0(null, j6c.U6, false);
        int i4 = (cm.B(v0) < 0.721f || Build.VERSION.SDK_INT < 26) ? 1792 : 1808;
        this.C0.setColor(v0);
        this.D0 = true;
        WindowManager.LayoutParams layoutParams2 = this.i0;
        layoutParams2.systemUiVisibility = i4;
        layoutParams2.flags |= -2147417856;
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams2.layoutInDisplayCutoutMode = 1;
        }
        k4c k4cVar = new k4c();
        this.T0 = k4cVar;
        k4cVar.Q(this.y0[0].b);
        if (ep7.s1(this.b0).o4.s()) {
            this.T0.k0 = new yt(this);
        }
        k4c k4cVar2 = this.T0;
        k4cVar2.z0 = this.y0[0].d;
        k4cVar2.D = new xu(this, b);
        this.k0.addView(k4cVar2.m(activity));
        a aVar2 = this.k0;
        qt8 qt8Var = new qt8(aVar2, aVar2);
        this.V0 = qt8Var;
        qt8Var.F = new yt(this);
        qt8Var.E = new sud((Object) this, (byte) 6);
        this.p0.setColor(j6c.v0(null, j6c.yl, false));
        e0(this);
    }

    public final void X(String str) {
        String str2;
        if (this.P == null) {
            return;
        }
        jz0 jz0Var = this.M;
        if (jz0Var != null) {
            jz0Var.dismiss();
            this.M = null;
        }
        byte b = 1;
        jz0 i = wz8.i(this.P, false, 1, null);
        try {
            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e) {
            pj4.g(e, true);
            str2 = str;
        }
        i.R = str2;
        i.S = false;
        i.T = true;
        CharSequence[] charSequenceArr = {on6.M0(2131747423, null), on6.M0(2131751726, null)};
        ji jiVar = new ji(this, str, b);
        i.O = charSequenceArr;
        i.N = jiVar;
        i.J0 = new ku(this, b);
        Y(i);
    }

    public final void Y(jz0 jz0Var) {
        if (this.P != null) {
            try {
                jz0 jz0Var2 = this.o0;
                if (jz0Var2 != null) {
                    jz0Var2.dismiss();
                    this.o0 = null;
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            try {
                this.o0 = jz0Var;
                jz0Var.setCanceledOnTouchOutside(true);
                this.o0.setOnDismissListener(new ku(this, (byte) 0));
                jz0Var.show();
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
    }

    public final void Z(boolean z) {
        cm.r(this.n0);
        vu vuVar = this.l0;
        if (!z) {
            vuVar.h0.a(true, 1.0f);
            return;
        }
        vuVar.h0.a(false, 0.0f);
        this.l0.h0.a(true, 0.3f);
        cm.g3(this.n0, 100L);
    }

    @Override // bu5
    public final void a(dy dyVar, y3c y3cVar) {
        String str;
        String str2;
        ni6 ni6Var;
        if (y3cVar == null || (str = y3cVar.b) == null) {
            return;
        }
        jz0 jz0Var = this.M;
        uu uuVar = null;
        if (jz0Var != null) {
            jz0Var.dismiss();
            this.M = null;
        }
        int lastIndexOf = str.lastIndexOf(35);
        boolean z = false;
        if (lastIndexOf != -1) {
            boolean isEmpty = TextUtils.isEmpty(dyVar.I.cached_page.url);
            TLRPC.WebPage webPage = dyVar.I;
            String lowerCase = !isEmpty ? webPage.cached_page.url.toLowerCase() : webPage.url.toLowerCase();
            try {
                str2 = URLDecoder.decode(str.substring(lastIndexOf + 1), "UTF-8");
            } catch (Exception unused) {
                str2 = "";
            }
            if (lastIndexOf == 0 || str.toLowerCase().contains(lowerCase)) {
                z = true;
                T(str2, true);
            }
        } else {
            str2 = null;
        }
        if (z) {
            return;
        }
        ax axVar = this.d;
        if (axVar != null && (ni6Var = this.b) != null) {
            uuVar = new uu(this, axVar, ni6Var);
        }
        O(str, str2, uuVar);
    }

    public final void a0() {
        LaunchActivity launchActivity;
        FrameLayout frameLayout;
        if (!this.a0 || (launchActivity = LaunchActivity.L1) == null || launchActivity.isFinishing()) {
            return;
        }
        boolean e = this.y0[0].e();
        m[] mVarArr = this.y0;
        if (!e) {
            m mVar = mVarArr[0];
            TLRPC.WebPage webPage = mVar.c.I;
            frameLayout = mVar;
            if (webPage == null) {
                return;
            }
        } else if (mVarArr[0].getWebView() == null) {
            return;
        } else {
            frameLayout = this.y0[0].f;
        }
        new d51(frameLayout, null).G(R.raw.chats_infotip, 4, cm.Q2(on6.M0(2131752849, null), -1, 0, new zt(this, (byte) 8), null)).k(true);
    }

    @Override // bu5
    public final boolean b(dy dyVar, TL_iv.PageBlock pageBlock) {
        int indexOf;
        List list;
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (!(pageBlock instanceof TL_iv.pageBlockVideo) || cy.g(dyVar.I, pageBlock)) {
                ArrayList arrayList = new ArrayList(dyVar.f);
                indexOf = dyVar.f.indexOf(pageBlock);
                list = arrayList;
            } else {
                list = Collections.singletonList(pageBlock);
                indexOf = 0;
            }
            PhotoViewer q0 = PhotoViewer.q0();
            q0.T1(null, this.Q, null);
            if (q0.m1(null, null, null, null, null, null, null, indexOf, new dx(this, list), null, 0L, 0L, 0L, true, new kx(this, dyVar.I, list), null)) {
                k();
                return true;
            }
        }
        return false;
    }

    public final void b0(boolean z) {
        this.u0.setVisibility(0);
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d1, z ? 1.0f : 0.0f);
        this.c1 = ofFloat;
        ofFloat.addUpdateListener(new hu(this, (byte) 1));
        this.c1.addListener(new a8((byte) 2, (Object) this, z));
        this.c1.setDuration(320L);
        this.c1.setInterpolator(i83.h);
        this.c1.start();
    }

    public final void c0(int i, Object obj, boolean z) {
        if (obj != null) {
            if ((!(obj instanceof TLRPC.WebPage) || ((TLRPC.WebPage) obj).cached_page == null) && !(obj instanceof yw)) {
                return;
            }
            if (!z && i != 0) {
                m[] mVarArr = this.y0;
                m mVar = mVarArr[1];
                mVarArr[1] = mVarArr[0];
                mVarArr[0] = mVar;
                this.l0.i();
                this.e1.a(this.y0[0].getBackgroundColor(), true);
                this.f1.a(this.y0[1].getBackgroundColor(), true);
                rx rxVar = this.O;
                if (rxVar != null) {
                    rxVar.z();
                }
                int indexOfChild = this.k0.indexOfChild(this.y0[0]);
                int indexOfChild2 = this.k0.indexOfChild(this.y0[1]);
                if (i == 1) {
                    if (indexOfChild < indexOfChild2) {
                        this.k0.removeView(this.y0[0]);
                        this.k0.addView(this.y0[0], indexOfChild2);
                    }
                } else if (indexOfChild2 < indexOfChild) {
                    this.k0.removeView(this.y0[0]);
                    this.k0.addView(this.y0[0], indexOfChild);
                }
                this.z0 = new AnimatorSet();
                this.y0[0].setVisibility(0);
                int i2 = i == 1 ? 0 : 1;
                this.y0[i2].setBackgroundColor(this.O == null ? 0 : this.p0.getColor());
                this.y0[i2].setLayerType(2, null);
                if (i == 1) {
                    m mVar2 = this.y0[0];
                    Point point = cm.q;
                    mVar2.setTranslationX(point.x);
                    this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[0], (Property<m, Float>) View.TRANSLATION_X, point.x, 0.0f));
                } else if (i == -1) {
                    this.y0[0].setTranslationX(0.0f);
                    this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[1], (Property<m, Float>) View.TRANSLATION_X, 0.0f, cm.q.x));
                }
                this.z0.setDuration(320L);
                this.z0.setInterpolator(i83.h);
                this.z0.addListener(new c(this, i2));
                this.j0.f = true;
                vu vuVar = this.l0;
                m mVar3 = this.y0[0];
                vuVar.setMenuColors((mVar3 == null || !hwa.r0) ? j6c.v0(null, j6c.yl, false) : mVar3.getBackgroundColor());
                vu vuVar2 = this.l0;
                m mVar4 = this.y0[0];
                vuVar2.d((mVar4 == null || !hwa.r0) ? j6c.v0(null, j6c.yl, false) : mVar4.getActionBarColor(), true);
                vu vuVar3 = this.l0;
                m mVar5 = this.y0[0];
                vuVar3.setIsTonsite(mVar5 != null && mVar5.d());
                vu vuVar4 = this.l0;
                m mVar6 = this.y0[0];
                vuVar4.setIsLocal(mVar6 != null && mVar6.c());
                AnimatorSet animatorSet = this.z0;
                Objects.requireNonNull(animatorSet);
                cm.f3(new bu(animatorSet, (byte) 0));
            }
            if (!z) {
                this.T0.e(true);
            }
            dy dyVar = this.y0[z ? 1 : 0].c;
            if (z) {
                obj = y40.g(2, this.h0);
            }
            this.y0[z ? 1 : 0].a();
            if (obj instanceof TLRPC.WebPage) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj;
                this.y0[z ? 1 : 0].setWeb(null);
                this.y0[z ? 1 : 0].setType(0);
                TL_iv.Page page = webPage.cached_page;
                dyVar.K = page.rtl;
                dyVar.I = webPage;
                int size = page.blocks.size();
                int i3 = 0;
                while (i3 < size) {
                    TL_iv.PageBlock pageBlock = webPage.cached_page.blocks.get(i3);
                    if (i3 == 0) {
                        pageBlock.first = true;
                        if (pageBlock instanceof TL_iv.pageBlockCover) {
                            TL_iv.pageBlockCover pageblockcover = (TL_iv.pageBlockCover) pageBlock;
                            TL_iv.RichText t = t(0, pageblockcover);
                            TL_iv.RichText t2 = t(1, pageblockcover);
                            if (((t != null && !(t instanceof TL_iv.textEmpty)) || (t2 != null && !(t2 instanceof TL_iv.textEmpty))) && size > 1) {
                                TL_iv.PageBlock pageBlock2 = webPage.cached_page.blocks.get(1);
                                if (pageBlock2 instanceof TL_iv.pageBlockChannel) {
                                    dyVar.J = (TL_iv.pageBlockChannel) pageBlock2;
                                }
                            }
                        }
                    } else if (i3 == 1 && dyVar.J != null) {
                        i3++;
                    }
                    dyVar.F(dyVar, pageBlock, 0, 0, i3 == size + (-1) ? i3 : 0);
                    i3++;
                }
                dyVar.f();
                if (this.h0.size() == 1 || i == -1) {
                    SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("articles", 0);
                    String str = "article" + webPage.id;
                    int i4 = sharedPreferences.getInt(str, -1);
                    boolean z2 = sharedPreferences.getBoolean(str.concat("r"), true);
                    Point point2 = cm.q;
                    int i5 = z2 == (point2.x <= point2.y ? 0 : 1) ? sharedPreferences.getInt(str.concat("o"), 0) - this.y0[z ? 1 : 0].b.getPaddingTop() : cm.M(10.0f);
                    if (i4 != -1) {
                        this.y0[z ? 1 : 0].d.g1(i4, i5);
                    }
                } else {
                    ug6 ug6Var = this.y0[z ? 1 : 0].d;
                    rx rxVar2 = this.O;
                    ug6Var.g1(rxVar2 == null ? 0 : 1, rxVar2 != null ? cm.M(32.0f) : 0);
                }
            } else if (obj instanceof yw) {
                this.y0[z ? 1 : 0].setType(1);
                this.y0[z ? 1 : 0].f();
                this.y0[z ? 1 : 0].setWeb((yw) obj);
            }
            if (!z) {
                j(null);
            }
            g0(false);
            d0();
        }
    }

    public final void d(int i, String str) {
        S();
        yw ywVar = new yw();
        ywVar.x = str;
        this.h0.add(ywVar);
        this.l0.h(false);
        c0(i, ywVar, false);
    }

    public final void d0() {
        m[] mVarArr;
        m mVar;
        if (this.l0 == null || (mVar = (mVarArr = this.y0)[0]) == null || mVarArr[1] == null) {
            return;
        }
        float translationX = mVar.getVisibility() != 0 ? 0.0f : 1.0f - (this.y0[0].getTranslationX() / this.y0[0].getWidth());
        float f = 1.0f - translationX;
        vu vuVar = this.l0;
        vuVar.d[0] = this.y0[0].getProgress();
        vuVar.invalidate();
        vu vuVar2 = this.l0;
        vuVar2.d[1] = this.y0[1].getProgress();
        vuVar2.invalidate();
        this.l0.setTransitionProgress(f);
        vu vuVar3 = this.l0;
        if (!vuVar3.d0 && !vuVar3.a0) {
            ArticleViewer$WindowView articleViewer$WindowView = this.j0;
            if (articleViewer$WindowView.e || articleViewer$WindowView.f) {
                boolean G = G();
                ArrayList arrayList = this.h0;
                if (G || arrayList.size() > 1) {
                    float U1 = cm.U1((this.y0[0].s || arrayList.size() > 1) ? 1.0f : 0.0f, (this.y0[1].s || arrayList.size() > 2) ? 1.0f : 0.0f, f);
                    this.l0.Q.c(false, 1.0f - U1);
                    this.l0.T.a();
                    this.l0.setBackButtonCached(U1 > 0.5f);
                } else {
                    this.l0.T.a();
                    this.l0.setBackButtonCached(false);
                }
                this.l0.setHasForward(this.y0[0].w);
                this.l0.setIsLocal(this.y0[0].c());
                this.l0.setIsLoaded(this.y0[0].getWebView() != null && this.y0[0].getWebView().b);
            }
        }
        vu vuVar4 = this.l0;
        int actionBarColor = this.y0[0].getActionBarColor();
        ArticleViewer$WindowView articleViewer$WindowView2 = this.j0;
        vuVar4.b(0, this.e1.a(actionBarColor, articleViewer$WindowView2.e || articleViewer$WindowView2.f));
        vu vuVar5 = this.l0;
        int actionBarColor2 = this.y0[1].getActionBarColor();
        ArticleViewer$WindowView articleViewer$WindowView3 = this.j0;
        vuVar5.b(1, this.f1.a(actionBarColor2, articleViewer$WindowView3.e || articleViewer$WindowView3.f));
        this.l0.d(lq2.f(f, this.y0[0].getActionBarColor(), this.y0[1].getActionBarColor()), false);
        vu vuVar6 = this.l0;
        m[] mVarArr2 = this.y0;
        vuVar6.setMenuType((translationX > 0.5f ? mVarArr2[0] : mVarArr2[1]).a);
        rx rxVar = this.O;
        if (rxVar != null) {
            rxVar.c.invalidate();
            return;
        }
        ArticleViewer$WindowView articleViewer$WindowView4 = this.j0;
        if (articleViewer$WindowView4 != null) {
            articleViewer$WindowView4.invalidate();
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        av avVar;
        ug7 messageObject;
        if (i == v18.j2) {
            if (this.y0 == null) {
                return;
            }
            int i3 = 0;
            while (true) {
                m[] mVarArr = this.y0;
                if (i3 >= mVarArr.length) {
                    return;
                }
                int childCount = mVarArr[i3].b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.y0[i3].b.getChildAt(i4);
                    if (childAt instanceof av) {
                        ((av) childAt).a(true);
                    }
                }
                i3++;
            }
        } else if (i == v18.h2 || i == v18.i2) {
            if (this.y0 == null) {
                return;
            }
            int i5 = 0;
            while (true) {
                m[] mVarArr2 = this.y0;
                if (i5 >= mVarArr2.length) {
                    return;
                }
                int childCount2 = mVarArr2[i5].b.getChildCount();
                for (int i6 = 0; i6 < childCount2; i6++) {
                    View childAt2 = this.y0[i5].b.getChildAt(i6);
                    if (childAt2 instanceof av) {
                        av avVar2 = (av) childAt2;
                        if (avVar2.getMessageObject() != null) {
                            avVar2.a(true);
                        }
                    }
                }
                i5++;
            }
        } else if (i == v18.g2) {
            Integer num = (Integer) objArr[0];
            if (this.y0 == null) {
                return;
            }
            int i7 = 0;
            while (true) {
                m[] mVarArr3 = this.y0;
                if (i7 >= mVarArr3.length) {
                    return;
                }
                int childCount3 = mVarArr3[i7].b.getChildCount();
                int i8 = 0;
                while (true) {
                    if (i8 < childCount3) {
                        View childAt3 = this.y0[i7].b.getChildAt(i8);
                        if ((childAt3 instanceof av) && (messageObject = (avVar = (av) childAt3).getMessageObject()) != null && messageObject.f1() == num.intValue()) {
                            ug7 ug7Var = MediaController.x().y0;
                            if (ug7Var != null) {
                                messageObject.b0 = ug7Var.b0;
                                messageObject.i0 = ug7Var.i0;
                                messageObject.j0 = ug7Var.j0;
                                avVar.b();
                            }
                        } else {
                            i8++;
                        }
                    }
                }
                i7++;
            }
        } else {
            if (i != v18.n4 || this.y0 == null) {
                return;
            }
            int i9 = 0;
            while (true) {
                m[] mVarArr4 = this.y0;
                if (i9 >= mVarArr4.length) {
                    return;
                }
                int childCount4 = mVarArr4[i9].b.getChildCount();
                for (int i10 = 0; i10 < childCount4; i10++) {
                    View childAt4 = this.y0[i9].b.getChildAt(i10);
                    if (childAt4 instanceof tw) {
                        ((tw) childAt4).e.invalidate();
                    } else {
                        childAt4.invalidate();
                    }
                }
                i9++;
            }
        }
    }

    public final boolean e(TLRPC.WebPage webPage, String str, int i) {
        S();
        this.h0.add(webPage);
        this.l0.h(false);
        c0(i, webPage, false);
        return T(str, false);
    }

    public final void f0() {
        int i;
        int size;
        if (this.y0[0].e()) {
            i = this.y0[0].getWebView() == null ? 0 : this.y0[0].getWebView().getSearchIndex();
            size = this.y0[0].getWebView() == null ? 0 : this.y0[0].getWebView().getSearchCount();
        } else {
            i = this.K;
            size = this.I.size();
        }
        this.v0.setEnabled(size > 0 && i != 0);
        this.w0.setEnabled(size > 0 && i != size + (-1));
        ImageView imageView = this.v0;
        imageView.setAlpha(imageView.isEnabled() ? 1.0f : 0.5f);
        ImageView imageView2 = this.w0;
        imageView2.setAlpha(imageView2.isEnabled() ? 1.0f : 0.5f);
        this.x0.a();
        if (size < 0) {
            this.x0.setText("");
            return;
        }
        ko koVar = this.x0;
        if (size == 0) {
            koVar.setText(on6.M0(2131747777, null));
        } else if (size == 1) {
            koVar.setText(on6.M0(2131747433, null));
        } else {
            koVar.setText(String.format(on6.J0(size, "CountOfResults"), Integer.valueOf(i + 1), Integer.valueOf(size)));
        }
    }

    public final void g0(boolean z) {
        boolean z2 = false;
        this.l0.g(0, this.y0[0].getTitle(), z);
        this.l0.f(0, this.y0[0].getSubtitle());
        this.l0.e(0, this.y0[0].e() && this.y0[0].getWebView() != null && this.y0[0].getWebView().I);
        this.l0.g(1, this.y0[1].getTitle(), z);
        this.l0.f(1, this.y0[1].getSubtitle());
        vu vuVar = this.l0;
        if (this.y0[1].e() && this.y0[1].getWebView() != null && this.y0[1].getWebView().I) {
            z2 = true;
        }
        vuVar.e(1, z2);
    }

    public final void h() {
        this.O0 = false;
        zw zwVar = this.P0;
        if (zwVar != null) {
            this.j0.removeCallbacks(zwVar);
            this.P0 = null;
        }
        zw zwVar2 = this.Q0;
        if (zwVar2 != null) {
            this.j0.removeCallbacks(zwVar2);
            this.Q0 = null;
        }
    }

    public final void j(eu euVar) {
        if (this.N0 == cm.M(56.0f)) {
            if (euVar != null) {
                euVar.run();
                return;
            }
            return;
        }
        ValueAnimator duration = ValueAnimator.ofObject(new IntEvaluator(), Integer.valueOf(this.N0), Integer.valueOf(cm.M(56.0f))).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new hu(this, (byte) 0));
        duration.addListener(new g0(euVar, (byte) 11));
        if (euVar != null) {
            duration.setDuration(duration.getDuration() / 2);
        }
        duration.start();
    }

    public final void k() {
        ww wwVar;
        gx gxVar = this.y0[0].b;
        if (gxVar == null || !this.a0) {
            return;
        }
        float measuredHeight = gxVar.getMeasuredHeight() / 2.0f;
        float f = 0.0f;
        ww wwVar2 = null;
        for (int i = 0; i < gxVar.getChildCount(); i++) {
            View childAt = gxVar.getChildAt(i);
            if (childAt instanceof ww) {
                float measuredHeight2 = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop();
                if (wwVar2 == null || Math.abs(measuredHeight - measuredHeight2) < Math.abs(measuredHeight - f)) {
                    wwVar2 = (ww) childAt;
                    f = measuredHeight2;
                }
            }
        }
        boolean z = PhotoViewer.q0().f;
        if (z || ((wwVar = this.y) != null && wwVar != wwVar2 && this.x != null)) {
            VideoPlayerHolderBase videoPlayerHolderBase = this.x;
            if (videoPlayerHolderBase != null) {
                ww wwVar3 = this.y;
                long j = wwVar3.P.video_id;
                xw a = xw.a(videoPlayerHolderBase, wwVar3);
                wwVar3.c(a);
                this.H.k(j, a);
                ww wwVar4 = this.y;
                xw xwVar = wwVar4.Q;
                if (xwVar != null) {
                    Bitmap bitmap = xwVar.b;
                    if (bitmap != null) {
                        wwVar4.e.e0(bitmap);
                    }
                    this.y.e(false);
                }
                this.x.release(null);
            }
            this.x = null;
            this.y = null;
        }
        if (z || wwVar2 == null) {
            return;
        }
        int i2 = ww.c0;
        bu5 bu5Var = wwVar2.a;
        if (wwVar2.S != null && bu5Var.x == null) {
            bu5Var.x = new vw(wwVar2).with(wwVar2.n);
            TLRPC.Document document = wwVar2.S;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                if (document.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i3);
                    wwVar2.h.a(tL_documentAttributeVideo.w / tL_documentAttributeVideo.h, 0);
                }
            }
            TLRPC.WebPage webPage = wwVar2.b.I;
            Uri d = webPage != null ? xk4.d(((o) bu5Var).b0, webPage, document) : null;
            if (d != null) {
                VideoPlayerHolderBase videoPlayerHolderBase2 = bu5Var.x;
                xw xwVar2 = wwVar2.Q;
                videoPlayerHolderBase2.seekTo(xwVar2 == null ? 0L : xwVar2.a);
                bu5Var.x.preparePlayer(d, true, 1.0f);
                bu5Var.x.play();
            }
        }
        this.y = wwVar2;
    }

    public final void l(boolean z, boolean z2) {
        if (this.P == null || this.Y0 || !this.Z) {
            return;
        }
        int i = 0;
        if (this.d0 != 0 && Math.abs(this.f0 - System.currentTimeMillis()) >= 500) {
            Runnable runnable = this.e0;
            if (runnable != null) {
                runnable.run();
                this.e0 = null;
            }
            this.d0 = (byte) 0;
        }
        if (this.d0 != 0) {
            return;
        }
        rx rxVar = this.O;
        if (rxVar != null) {
            rxVar.a(false);
            return;
        }
        if (this.T.getVisibility() == 0) {
            if (this.S != null) {
                this.T.setVisibility(4);
                this.W.onCustomViewHidden();
                this.T.removeView(this.S);
                this.S = null;
            } else {
                vjd vjdVar = this.J0;
                if (vjdVar != null && vjdVar.a0) {
                    vjdVar.a0 = false;
                    vjdVar.m();
                    vjdVar.l(false);
                }
            }
            if (!z2) {
                return;
            }
        }
        if (this.T0.w()) {
            this.T0.e(false);
            return;
        }
        vu vuVar = this.l0;
        if (vuVar.a0) {
            vuVar.h(false);
            return;
        }
        if (vuVar.d0) {
            vuVar.k(false);
            return;
        }
        if (this.K0 != 0) {
            ConnectionsManager.getInstance(this.b0).cancelRequest(this.K0, true);
            this.K0 = 0;
            Z(false);
        }
        if (this.L0 != 0) {
            ConnectionsManager.getInstance(this.b0).cancelRequest(this.L0, true);
            this.L0 = 0;
            Z(false);
        }
        S();
        if (z && !z2) {
            ArrayList arrayList = this.h0;
            if (arrayList.size() >= 2) {
                Object n = nk4.n(1, arrayList);
                if (n instanceof yw) {
                    ((yw) n).a();
                }
                if (n instanceof TLRPC.WebPage) {
                    fjd.o((TLRPC.WebPage) n);
                }
                c0(-1, arrayList.get(arrayList.size() - 1), false);
                return;
            }
        }
        v18.f(this.b0).n(this, v18.g2);
        v18.f(this.b0).n(this, v18.h2);
        v18.f(this.b0).n(this, v18.i2);
        v18.f(this.b0).n(this, v18.j2);
        v18.f(this.b0).n(this, v18.n4);
        ae6 ae6Var = this.Z0;
        if (ae6Var != null) {
            ae6Var.a();
            this.Z0 = null;
        }
        this.Q = null;
        try {
            jz0 jz0Var = this.o0;
            if (jz0Var != null) {
                jz0Var.dismiss();
                this.o0 = null;
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ArticleViewer$WindowView articleViewer$WindowView = this.j0;
        Property property = View.ALPHA;
        animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, (Property<ArticleViewer$WindowView, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.k0, (Property<a, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.j0, (Property<ArticleViewer$WindowView, Float>) View.TRANSLATION_X, 0.0f, cm.M(56.0f)));
        this.d0 = (byte) 2;
        this.e0 = new zt(this, (byte) 6);
        animatorSet.setDuration(150L);
        animatorSet.setInterpolator(this.g0);
        animatorSet.addListener(new g0(this, (byte) 12));
        this.f0 = System.currentTimeMillis();
        this.k0.setLayerType(2, null);
        animatorSet.start();
        while (true) {
            cu6 cu6Var = this.H;
            if (i >= cu6Var.m()) {
                cu6Var.b();
                return;
            }
            xw xwVar = (xw) cu6Var.n(i);
            Bitmap bitmap = xwVar.b;
            if (bitmap != null) {
                bitmap.recycle();
                xwVar.b = null;
            }
            i++;
        }
    }

    public final void p() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h0;
            if (i >= arrayList.size()) {
                arrayList.clear();
                q();
                return;
            }
            Object obj = arrayList.get(i);
            if (obj instanceof yw) {
                m mVar = this.y0[0];
                if (mVar != null && mVar.O == obj) {
                    ((yw) obj).c(mVar);
                }
                m mVar2 = this.y0[1];
                if (mVar2 != null && mVar2.O == obj) {
                    ((yw) obj).c(mVar2);
                }
                ((yw) obj).a();
            } else if (obj instanceof TLRPC.WebPage) {
                fjd.o((TLRPC.WebPage) obj);
            }
            i++;
        }
    }

    public final void q() {
        ArticleViewer$WindowView articleViewer$WindowView;
        ArrayList arrayList;
        if (this.P == null || (articleViewer$WindowView = this.j0) == null) {
            return;
        }
        if (this.O == null) {
            try {
                if (articleViewer$WindowView.getParent() != null) {
                    ((WindowManager) this.P.getSystemService("window")).removeViewImmediate(this.j0);
                }
                this.j0 = null;
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        int i = 0;
        while (true) {
            int size = this.R.size();
            arrayList = this.R;
            if (i >= size) {
                break;
            }
            ((j) arrayList.get(i)).a(true);
            i++;
        }
        arrayList.clear();
        try {
            this.P.getWindow().clearFlags(128);
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
        this.P = null;
        this.Q = null;
        h1 = null;
    }

    public o() {
        this.R = new ArrayList();
        this.c0 = 1;
        this.g0 = new DecelerateInterpolator(1.5f);
        this.h0 = new ArrayList();
        this.A0 = new Paint();
        this.B0 = new Paint();
        this.C0 = new Paint();
        this.E0 = new Paint();
        this.O0 = false;
        this.P0 = null;
        this.Q0 = null;
        this.W0 = new ro(new int[]{v18.r, v18.s});
        this.X0 = new ld[2];
        this.b1 = -1;
        zt ztVar = new zt(this, (byte) 1);
        i83 i83Var = i83.h;
        this.e1 = new gm(ztVar, 320L, i83Var);
        this.f1 = new gm(new zt(this, (byte) 4), 320L, i83Var);
        this.N = false;
        this.O = null;
    }
}
