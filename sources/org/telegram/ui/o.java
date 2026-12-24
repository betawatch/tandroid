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
import org.telegram.tlgen.TLMethod_messages_getWebPage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o extends iv5 implements f38 {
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
    public kmd I0;
    public kmd J0;
    public int K0;
    public int L0;
    public int M0;
    public final boolean N;
    public int N0;
    public final sy O;
    public boolean O0;
    public Activity P;
    public zx P0;
    public org.telegram.ui.ActionBar.e Q;
    public zx Q0;
    public final ArrayList R;
    public uv R0;
    public View S;
    public int S0;
    public FrameLayout T;
    public m6c T0;
    public TextureView U;
    public m6c U0;
    public iz V;
    public cv8 V0;
    public WebChromeClient.CustomViewCallback W;
    public final rp W0;
    public WindowInsets X;
    public final me[] X0;
    public boolean Y;
    public boolean Y0;
    public boolean Z;
    public jf6 Z0;
    public boolean a0;
    public us7 a1;
    public int b0;
    public int b1;
    public int c0;
    public ValueAnimator c1;
    public byte d0;
    public float d1;
    public Runnable e0;
    public final gn e1;
    public long f0;
    public final gn f1;
    public final DecelerateInterpolator g0;
    public final ArrayList h0;
    public WindowManager.LayoutParams i0;
    public ArticleViewer$WindowView j0;
    public a k0;
    public vv l0;
    public ib m0;
    public zu n0;
    public i01 o0;
    public Paint p0;
    public Drawable q0;
    public Paint r0;
    public boolean s0;
    public float t0;
    public b6 u0;
    public ImageView v0;
    public ImageView w0;
    public kp x0;
    public m[] y0;
    public AnimatorSet z0;
    public static final HashSet g1 = new HashSet();
    public static volatile o h1 = null;
    public static final b i1 = new b("innerTranslationX", (byte) 0);
    public static final TextPaint j1 = new TextPaint(1);
    public static final ny k1 = new ny();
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
        this.W0 = new rp(new int[]{j38.r, j38.s});
        this.X0 = new me[2];
        this.b1 = -1;
        zu zuVar = new zu(this, (byte) 1);
        m93 m93Var = m93.h;
        this.e1 = new gn(zuVar, 320L, m93Var);
        this.f1 = new gn(new zu(this, (byte) 4), 320L, m93Var);
        this.N = true;
        this.O = new sy(this, eVar);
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
    public static TextPaint B(iv5 iv5Var, TL_iv.RichText richText, TL_iv.RichText richText2, TL_iv.PageBlock pageBlock) {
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
        int M8 = cn.M(14.0f);
        ((o) iv5Var).getClass();
        ny nyVar = k1;
        nyVar.getClass();
        SparseArray sparseArray2 = nyVar.x;
        SparseArray sparseArray3 = nyVar.w;
        SparseArray sparseArray4 = nyVar.t;
        SparseArray sparseArray5 = nyVar.c;
        SparseArray sparseArray6 = nyVar.b;
        int M9 = cn.M(yxa.V0 - 16);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            TL_iv.RichText richText3 = ((TL_iv.pageBlockPhoto) pageBlock).caption.text;
            if (richText3 == richText2 || richText3 == richText) {
                M7 = cn.M(14.0f);
                sparseArray5 = sparseArray6;
            } else {
                M7 = cn.M(12.0f);
            }
            M8 = M7;
            v0 = l8c.v0(null, l8c.s6, false);
        } else if (pageBlock instanceof TL_iv.pageBlockMap) {
            TL_iv.RichText richText4 = ((TL_iv.pageBlockMap) pageBlock).caption.text;
            if (richText4 == richText2 || richText4 == richText) {
                M6 = cn.M(14.0f);
                sparseArray5 = sparseArray6;
            } else {
                M6 = cn.M(12.0f);
            }
            M8 = M6;
            v0 = l8c.v0(null, l8c.s6, false);
        } else {
            if (pageBlock instanceof TL_iv.pageBlockTitle) {
                sparseArray = nyVar.d;
                M8 = cn.M(23.0f);
                i2 = l8c.v0(null, l8c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockKicker) {
                sparseArray = nyVar.e;
                M8 = cn.M(14.0f);
                i2 = l8c.v0(null, l8c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
                sparseArray = nyVar.o;
                M8 = cn.M(14.0f);
                i2 = l8c.v0(null, l8c.s6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockFooter) {
                sparseArray = nyVar.p;
                M8 = cn.M(14.0f);
                i2 = l8c.v0(null, l8c.s6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockSubtitle) {
                sparseArray = nyVar.g;
                M8 = cn.M(20.0f);
                i2 = l8c.v0(null, l8c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                sparseArray = nyVar.f;
                M8 = cn.M(20.0f);
                i2 = l8c.v0(null, l8c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                sparseArray = nyVar.h;
                M8 = cn.M(17.0f);
                i2 = l8c.v0(null, l8c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                sparseArray = nyVar.i;
                M8 = cn.M(18.0f);
                i2 = l8c.v0(null, l8c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                sparseArray = nyVar.j;
                M8 = cn.M(16.0f);
                i2 = l8c.v0(null, l8c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                sparseArray = nyVar.k;
                M8 = cn.M(15.0f);
                i2 = l8c.v0(null, l8c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                sparseArray = nyVar.l;
                M8 = cn.M(14.0f);
                i2 = l8c.v0(null, l8c.A6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                sparseArray = nyVar.m;
                M8 = cn.M(13.0f);
                i2 = l8c.v0(null, l8c.A6, false);
            } else {
                if (!(pageBlock instanceof TL_iv.pageBlockHeading6)) {
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                        if (pageblockblockquote.text == richText) {
                            M8 = cn.M(15.0f);
                            i3 = l8c.v0(null, l8c.A6, false);
                        } else if (pageblockblockquote.caption == richText) {
                            M8 = cn.M(14.0f);
                            i3 = l8c.v0(null, l8c.s6, false);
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
                            M8 = cn.M(15.0f);
                            i3 = l8c.v0(null, l8c.A6, false);
                        } else if (pageblockpullquote.caption == richText) {
                            M8 = cn.M(14.0f);
                            i3 = l8c.v0(null, l8c.s6, false);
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
                            i5 = bz6.o(pageblockpreformatted.text).length();
                            pageblockpreformatted.codeLength = i5;
                        }
                        int i6 = i5 > 500 ? 3 : i5 > 220 ? 2 : i5 > 80 ? 1 : 0;
                        SparseArray sparseArray7 = nyVar.s;
                        M8 = cn.M(14 - i6);
                        A |= 4;
                        i = i6 << 16;
                        sparseArray5 = sparseArray7;
                        i2 = l8c.v0(null, l8c.A6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        sparseArray = nyVar.q;
                        M8 = cn.M(16.0f);
                        i2 = l8c.v0(null, l8c.A6, false);
                    } else if (I(pageBlock)) {
                        sparseArray = nyVar.r;
                        M8 = cn.M(16.0f);
                        i2 = l8c.v0(null, l8c.A6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockEmbed) {
                        TL_iv.RichText richText5 = ((TL_iv.pageBlockEmbed) pageBlock).caption.text;
                        if (richText5 == richText2 || richText5 == richText) {
                            M5 = cn.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M5 = cn.M(12.0f);
                        }
                        M8 = M5;
                        v0 = l8c.v0(null, l8c.s6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.RichText richText6 = ((TL_iv.pageBlockSlideshow) pageBlock).caption.text;
                        if (richText6 == richText2 || richText6 == richText) {
                            M4 = cn.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M4 = cn.M(12.0f);
                        }
                        M8 = M4;
                        v0 = l8c.v0(null, l8c.s6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                        TL_iv.RichText richText7 = ((TL_iv.pageBlockCollage) pageBlock).caption.text;
                        if (richText7 == richText2 || richText7 == richText) {
                            M3 = cn.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M3 = cn.M(12.0f);
                        }
                        M8 = M3;
                        v0 = l8c.v0(null, l8c.s6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockEmbedPost) {
                        TL_iv.PageCaption pageCaption = ((TL_iv.pageBlockEmbedPost) pageBlock).caption;
                        if (richText2 == pageCaption.text) {
                            M8 = cn.M(14.0f);
                            v0 = l8c.v0(null, l8c.s6, false);
                            sparseArray5 = sparseArray6;
                        } else if (richText2 == pageCaption.credit) {
                            M8 = cn.M(12.0f);
                            v0 = l8c.v0(null, l8c.s6, false);
                        } else if (richText2 != null) {
                            sparseArray5 = nyVar.u;
                            M8 = cn.M(14.0f);
                            v0 = l8c.v0(null, l8c.A6, false);
                        } else {
                            v0 = -65536;
                            sparseArray5 = null;
                        }
                    } else {
                        if (pageBlock instanceof TL_iv.pageBlockVideo) {
                            if (richText2 == ((TL_iv.pageBlockVideo) pageBlock).caption.text) {
                                M2 = cn.M(14.0f);
                                sparseArray2 = sparseArray3;
                            } else {
                                M2 = cn.M(12.0f);
                            }
                            M8 = M2;
                            v02 = l8c.v0(null, l8c.A6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                            if (richText2 == ((TL_iv.pageBlockAudio) pageBlock).caption.text) {
                                M = cn.M(14.0f);
                                sparseArray2 = sparseArray3;
                            } else {
                                M = cn.M(12.0f);
                            }
                            M8 = M;
                            v02 = l8c.v0(null, l8c.A6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
                            sparseArray = nyVar.y;
                            M8 = cn.M(15.0f);
                            i2 = l8c.v0(null, l8c.s6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                            sparseArray = nyVar.z;
                            M8 = cn.M(15.0f);
                            i2 = l8c.v0(null, l8c.A6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                            sparseArray5 = nyVar.A;
                            M8 = cn.M(15.0f);
                            v0 = l8c.v0(null, l8c.A6, false);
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
                        M8 -= cn.M(4.0f);
                    }
                    if (sparseArray5 == null) {
                        if (nyVar.a == null) {
                            TextPaint textPaint = new TextPaint(1);
                            nyVar.a = textPaint;
                            textPaint.setColor(-65536);
                        }
                        nyVar.a.setTextSize(cn.M(14.0f));
                        return nyVar.a;
                    }
                    int i7 = i | A;
                    TextPaint textPaint2 = (TextPaint) sparseArray5.get(i7);
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint(1);
                        if ((A & 4) != 0) {
                            textPaint2.setTypeface(cn.r1("fonts/rmono.ttf"));
                        } else if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
                            textPaint2.setTypeface(cn.o());
                        } else if (iv5Var.a == 1 || (pageBlock instanceof TL_iv.pageBlockTitle) || (pageBlock instanceof TL_iv.pageBlockKicker) || (pageBlock instanceof TL_iv.pageBlockHeader) || (pageBlock instanceof TL_iv.pageBlockSubtitle) || (pageBlock instanceof TL_iv.pageBlockSubheader) || H(pageBlock)) {
                            if ((pageBlock instanceof TL_iv.pageBlockTitle) || (pageBlock instanceof TL_iv.pageBlockHeader) || (pageBlock instanceof TL_iv.pageBlockSubtitle) || (pageBlock instanceof TL_iv.pageBlockSubheader) || H(pageBlock)) {
                                textPaint2.setTypeface(cn.r1("fonts/mw_bold.ttf"));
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
                                textPaint2.setTypeface(cn.r1("fonts/rmediumitalic.ttf"));
                            } else {
                                textPaint2.setTypeface(cn.r1("fonts/rmedium.ttf"));
                            }
                        } else if ((A & 2) != 0) {
                            textPaint2.setTypeface(cn.r1("fonts/ritalic.ttf"));
                        }
                        if ((A & 32) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags() | 16);
                        }
                        if ((A & 16) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags() | 8);
                        }
                        if ((A & 8) != 0 || (A & 512) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags());
                            i2 = l8c.v0(null, l8c.D6, false);
                        }
                        if (i4 != 0) {
                            textPaint2.baselineShift -= cn.M(6.0f);
                        } else if ((A & 128) != 0) {
                            textPaint2.baselineShift = cn.M(2.0f) + textPaint2.baselineShift;
                        }
                        textPaint2.setColor(i2);
                        sparseArray5.put(i7, textPaint2);
                    }
                    textPaint2.setTextSize(M8 + M9);
                    return textPaint2;
                }
                sparseArray = nyVar.n;
                M8 = cn.M(12.0f);
                i2 = l8c.v0(null, l8c.A6, false);
            }
            sparseArray5 = sparseArray;
            i = 0;
            i4 = A & 256;
            if (i4 == 0) {
            }
            M8 -= cn.M(4.0f);
            if (sparseArray5 == null) {
            }
        }
        i2 = v0;
        i = 0;
        i4 = A & 256;
        if (i4 == 0) {
        }
        M8 -= cn.M(4.0f);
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
        return (pageBlock instanceof vy) || (pageBlock instanceof xy);
    }

    public static /* synthetic */ WindowInsets J(WindowInsets windowInsets) {
        return Build.VERSION.SDK_INT >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets();
    }

    public static boolean M(ty tyVar) {
        boolean z;
        TL_iv.PageBlock w = w(tyVar.a);
        if (w instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                return true;
            }
        } else if (w instanceof ty) {
            ty tyVar2 = (ty) w;
            TL_iv.PageBlock w2 = w(tyVar2.b);
            if (w2 instanceof TL_iv.pageBlockDetails) {
                TL_iv.pageBlockDetails pageblockdetails2 = (TL_iv.pageBlockDetails) w2;
                if (!pageblockdetails2.open) {
                    pageblockdetails2.open = true;
                    z = true;
                    if (!M(tyVar2) || z) {
                        return true;
                    }
                }
            }
            z = false;
            if (!M(tyVar2)) {
            }
            return true;
        }
        return false;
    }

    public static void R(iv5 iv5Var) {
        if (iv5Var.b == null && iv5Var.f == null) {
            return;
        }
        View view = iv5Var.f;
        iv5Var.c.e(true);
        iv5Var.b = null;
        iv5Var.d = null;
        iv5Var.f = null;
        if (view != null) {
            view.invalidate();
        }
    }

    public static void c(String str, int i, FrameLayout frameLayout, sy syVar, h8c h8cVar) {
        String r = my0.r(str);
        long e = hwc.h(i).e();
        eqa.B(i).q0(cqa.a(e, r));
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
        j38.f(i).k(j38.J1, new fi7(i, tL_message, false, false));
        new d61(frameLayout, h8cVar).Q(R.raw.saved_messages, 36, cn.R2(xo6.M0(2131742283, null), -1, 0, new jv((Object) syVar, e, (byte) 0), null)).k(true);
    }

    public static void e0(iv5 iv5Var) {
        TextPaint textPaint = r1;
        if (textPaint != null) {
            textPaint.setColor(l8c.v0(null, l8c.A6, false));
        }
        TextPaint textPaint2 = s1;
        if (textPaint2 != null) {
            textPaint2.setColor(l8c.v0(null, l8c.A6, false));
        }
        TextPaint textPaint3 = l1;
        if (textPaint3 != null) {
            textPaint3.setColor(l8c.v0(null, l8c.A6, false));
        }
        TextPaint textPaint4 = n1;
        if (textPaint4 != null) {
            textPaint4.setColor(l8c.v0(null, l8c.A6, false));
        }
        TextPaint textPaint5 = o1;
        if (textPaint5 != null) {
            textPaint5.setColor(-1);
        }
        TextPaint textPaint6 = p1;
        if (textPaint6 != null) {
            textPaint6.setColor(l8c.v0(null, l8c.A6, false));
        }
        TextPaint textPaint7 = q1;
        if (textPaint7 != null) {
            textPaint7.setColor(l8c.v0(null, l8c.s6, false));
        }
        TextPaint textPaint8 = m1;
        if (textPaint8 != null) {
            textPaint8.setColor(l8c.v0(null, l8c.s6, false));
        }
        o(iv5Var, true);
        ny nyVar = k1;
        ny.a(iv5Var, nyVar.d);
        ny.a(iv5Var, nyVar.e);
        ny.a(iv5Var, nyVar.g);
        ny.a(iv5Var, nyVar.f);
        ny.a(iv5Var, nyVar.h);
        ny.a(iv5Var, nyVar.i);
        ny.a(iv5Var, nyVar.j);
        ny.a(iv5Var, nyVar.k);
        ny.a(iv5Var, nyVar.l);
        ny.a(iv5Var, nyVar.m);
        ny.a(iv5Var, nyVar.n);
        ny.a(iv5Var, nyVar.t);
        ny.a(iv5Var, nyVar.s);
        ny.a(iv5Var, nyVar.q);
        ny.a(iv5Var, nyVar.r);
        ny.a(iv5Var, nyVar.u);
        ny.a(iv5Var, nyVar.w);
        ny.a(iv5Var, nyVar.x);
        ny.a(iv5Var, nyVar.b);
        ny.a(iv5Var, nyVar.c);
        ny.a(iv5Var, nyVar.o);
        ny.a(iv5Var, nyVar.p);
        ny.a(iv5Var, nyVar.v);
        ny.a(iv5Var, nyVar.y);
        ny.a(iv5Var, nyVar.z);
        ny.a(iv5Var, nyVar.A);
    }

    public static SpannableStringBuilder f(int i, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
        }
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) xo6.M0(i, null));
        return spannableStringBuilder;
    }

    public static CharSequence g(iv5 iv5Var, dz dzVar, ay ayVar) {
        StaticLayout staticLayout;
        if (ayVar == null || (staticLayout = ayVar.d) == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = ayVar.H;
        if (spannableStringBuilder != null) {
            return spannableStringBuilder;
        }
        CharSequence text = staticLayout.getText();
        if (!(text instanceof Spannable)) {
            return text;
        }
        Spannable spannable = (Spannable) text;
        a6c[] a6cVarArr = (a6c[]) spannable.getSpans(0, spannable.length(), a6c.class);
        CharSequence charSequence = text;
        if (a6cVarArr != null) {
            charSequence = text;
            if (a6cVarArr.length != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannable);
                for (a6c a6cVar : a6cVarArr) {
                    int spanStart = spannableStringBuilder2.getSpanStart(a6cVar);
                    int spanEnd = spannableStringBuilder2.getSpanEnd(a6cVar);
                    if (spanStart >= 0 && spanEnd > spanStart) {
                        spannableStringBuilder2.setSpan(new pm(iv5Var, dzVar, a6cVar, (byte) 1), spanStart, spanEnd, 33);
                    }
                }
                ayVar.H = spannableStringBuilder2;
                charSequence = spannableStringBuilder2;
            }
        }
        return charSequence;
    }

    public static TL_iv.PageBlock h0(TL_iv.PageBlock pageBlock, ty tyVar) {
        if (pageBlock instanceof vy) {
            vy vyVar = (vy) pageBlock;
            vy vyVar2 = new vy();
            vyVar2.a = vyVar.a;
            vyVar2.b = vyVar.b;
            vyVar2.c = vyVar.c;
            vyVar2.d = h0(vyVar.d, tyVar);
            return vyVar2;
        }
        if (!(pageBlock instanceof xy)) {
            return tyVar;
        }
        xy xyVar = (xy) pageBlock;
        xy xyVar2 = new xy();
        xyVar2.a = xyVar.a;
        xyVar2.b = xyVar.b;
        xyVar2.c = xyVar.c;
        xyVar2.d = h0(xyVar.d, tyVar);
        return xyVar2;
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
        r8 = ((y8b) r8).getBounds();
        r17.addRect(r8.left, r8.top, r8.right, r8.bottom, android.graphics.Path.Direction.CW);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01b2, code lost:
    
        r17.computeBounds(new android.graphics.RectF(), false);
        r0 = (float) java.lang.Math.sqrt((r0.height() * r0.height()) + (r0.width() * r0.width()));
        ((y8b) r29.M.get(0)).q = new lv(r28, r29);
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
        ((y8b) r8).j(r6, r4, r0, false);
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
    public static boolean i(iv5 iv5Var, dz dzVar, MotionEvent motionEvent, View view, ay ayVar, int i, int i2) {
        m6c m6cVar;
        o oVar;
        Object obj;
        o oVar2;
        byte b;
        m6c m6cVar2;
        d7c[] d7cVarArr;
        boolean z = ((o) iv5Var).z0 == null;
        sj6 sj6Var = iv5Var.c;
        if (!z || view == null) {
            return false;
        }
        o oVar3 = (o) iv5Var;
        if (view.getTag() == null || view.getTag() != "bottomSheet" || (m6cVar = oVar3.U0) == null) {
            m6cVar = oVar3.T0;
        }
        if (m6cVar != null && !m6cVar.e0(view)) {
            return false;
        }
        iv5Var.f = view;
        if (ayVar != null) {
            StaticLayout staticLayout = ayVar.d;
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
                    iv5Var.d = ayVar;
                    iv5Var.e = i2;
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
                                a6c[] a6cVarArr = (a6c[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, a6c.class);
                                if (a6cVarArr == null || a6cVarArr.length <= 0) {
                                    oVar = oVar3;
                                    obj = "bottomSheet";
                                } else {
                                    a6c a6cVar = a6cVarArr[0];
                                    int spanStart = spannable.getSpanStart(a6cVar);
                                    oVar = oVar3;
                                    obj = "bottomSheet";
                                    int spanEnd = spannable.getSpanEnd(a6cVar);
                                    int i6 = 1;
                                    while (i6 < a6cVarArr.length) {
                                        try {
                                            a6c a6cVar2 = a6cVarArr[i6];
                                            a6c[] a6cVarArr2 = a6cVarArr;
                                            int spanStart2 = spannable.getSpanStart(a6cVar2);
                                            int i7 = i6;
                                            int spanEnd2 = spannable.getSpanEnd(a6cVar2);
                                            if (spanStart > spanStart2 || spanEnd2 > spanEnd) {
                                                spanStart = spanStart2;
                                                a6cVar = a6cVar2;
                                                spanEnd = spanEnd2;
                                            }
                                            i6 = i7 + 1;
                                            a6cVarArr = a6cVarArr2;
                                        } catch (Exception e) {
                                            e = e;
                                            tk4.g(e, true);
                                            if (motionEvent.getAction() == 0) {
                                            }
                                            b = 1;
                                            if (motionEvent.getAction() != 0) {
                                            }
                                            if (view instanceof nw) {
                                            }
                                        }
                                    }
                                    wj6 wj6Var = iv5Var.b;
                                    if (wj6Var != null) {
                                        if (wj6Var.i != a6cVar) {
                                            sj6Var.l(wj6Var, true);
                                        }
                                    }
                                    wj6 wj6Var2 = new wj6(a6cVar, null, f3, y, 0);
                                    iv5Var.b = wj6Var2;
                                    wj6Var2.d(l8c.v0(null, l8c.E6, false) & 872415231);
                                    sj6Var.a(iv5Var.b, iv5Var.d);
                                    try {
                                        lj6 b2 = iv5Var.b.b();
                                        b2.d(staticLayout, spanStart, 0.0f);
                                        TextPaint textPaint = a6cVar.a;
                                        int i8 = textPaint != null ? textPaint.baselineShift : 0;
                                        b2.o = i8 != 0 ? i8 + cn.M(i8 > 0 ? 5.0f : -2.0f) : 0;
                                        staticLayout.getSelectionPath(spanStart, spanEnd, b2);
                                        view.invalidate();
                                    } catch (Exception e2) {
                                        tk4.g(e2, true);
                                    }
                                }
                                ArrayList arrayList = ayVar.M;
                                if (arrayList != null && !arrayList.isEmpty() && (d7cVarArr = (d7c[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, d7c.class)) != null) {
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= d7cVarArr.length) {
                                            break;
                                        }
                                        if (d7cVarArr[i9].b()) {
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
                    wj6 wj6Var3 = iv5Var.b;
                    if (wj6Var3 != null) {
                        iv5Var.a(dzVar, (a6c) wj6Var3.i);
                        R(iv5Var);
                    }
                } else if (motionEvent.getAction() == 3) {
                    o8 o8Var = iv5Var.L;
                    if (o8Var != null) {
                    }
                    R(iv5Var);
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
                        oVar2.Q0 = new zx(oVar2, b);
                    }
                    if (view.getTag() == null || view.getTag() != obj || (m6cVar2 = oVar2.U0) == null) {
                        oVar2.T0.j0(view, (int) x2, (int) y2);
                    } else {
                        m6cVar2.j0(view, (int) x2, (int) y2);
                    }
                    oVar2.j0.postDelayed(oVar2.Q0, ViewConfiguration.getTapTimeout());
                    if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                        oVar2.h();
                    }
                    if (view instanceof nw) {
                        if (iv5Var.d != null) {
                            return b;
                        }
                        return false;
                    }
                    if (iv5Var.b != null) {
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
            if (view instanceof nw) {
            }
        }
        oVar = oVar3;
        obj = "bottomSheet";
        if (motionEvent.getAction() == 0) {
        }
        b = 1;
        if (motionEvent.getAction() != 0) {
        }
        if (view instanceof nw) {
        }
    }

    public static ay m(iv5 iv5Var, View view, CharSequence charSequence, TL_iv.RichText richText, int i, int i2, TL_iv.PageBlock pageBlock, dz dzVar) {
        return n(iv5Var, view, charSequence, richText, i, i2, pageBlock, Layout.Alignment.ALIGN_NORMAL, 0, dzVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:51|(3:52|53|(3:57|(3:(2:61|62)(2:64|65)|63|58)|66))|68|(2:69|70)|(11:74|75|76|(5:79|(1:81)(1:91)|(3:(1:84)(1:88)|85|86)(2:89|90)|87|77)|92|93|94|95|(7:99|100|101|(5:104|(1:106)(1:116)|(3:(1:109)(1:113)|110|111)(2:114|115)|112|102)|117|118|119)|152|119)|157|94|95|(8:97|99|100|101|(1:102)|117|118|119)|152|119) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x039a A[Catch: Exception -> 0x03d0, TryCatch #0 {Exception -> 0x03d0, blocks: (B:101:0x0394, B:102:0x0397, B:104:0x039a, B:106:0x03af, B:110:0x03bc, B:112:0x03c4, B:118:0x03cc), top: B:100:0x0394 }] */
    /* JADX WARN: Type inference failed for: r10v13, types: [android.text.Spanned, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.graphics.Path, lj6] */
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
    /* JADX WARN: Type inference failed for: r9v11, types: [android.graphics.Path, lj6] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ay n(iv5 iv5Var, View view, CharSequence charSequence, TL_iv.RichText richText, int i, int i2, TL_iv.PageBlock pageBlock, Layout.Alignment alignment, int i3, dz dzVar) {
        iv5 iv5Var2;
        CharSequence z;
        TL_iv.RichText richText2;
        TL_iv.PageBlock pageBlock2;
        TextPaint B;
        ?? r4;
        int i4;
        CharSequence charSequence2;
        StaticLayout staticLayout;
        ?? r12;
        lj6 lj6Var;
        lj6 lj6Var2;
        View view2;
        TL_iv.RichText richText3;
        TL_iv.PageBlock pageBlock3;
        int i5;
        int i6;
        ?? r13;
        ?? r9;
        y5c[] y5cVarArr;
        int i7;
        e6c[] e6cVarArr;
        dz dzVar2;
        if (charSequence != null || (richText != null && !(richText instanceof TL_iv.textEmpty))) {
            int M = i < 0 ? cn.M(10.0f) : i;
            if (charSequence != null) {
                iv5Var2 = iv5Var;
                richText2 = richText;
                z = charSequence;
                pageBlock2 = pageBlock;
            } else {
                iv5Var2 = iv5Var;
                z = z(iv5Var2, dzVar != null ? dzVar.I : null, view, richText, richText, pageBlock, M);
                richText2 = richText;
                pageBlock2 = pageBlock;
            }
            if (!TextUtils.isEmpty(z)) {
                int M2 = cn.M(yxa.V0 - 16);
                if ((pageBlock2 instanceof TL_iv.pageBlockEmbedPost) && richText2 == null) {
                    if (((TL_iv.pageBlockEmbedPost) pageBlock2).author == charSequence) {
                        if (l1 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            l1 = textPaint;
                            ((o) iv5Var2).getClass();
                            textPaint.setColor(l8c.v0(null, l8c.A6, false));
                        }
                        l1.setTextSize(cn.M(15.0f) + M2);
                        B = l1;
                    } else {
                        if (m1 == null) {
                            TextPaint textPaint2 = new TextPaint(1);
                            m1 = textPaint2;
                            ((o) iv5Var2).getClass();
                            textPaint2.setColor(l8c.v0(null, l8c.s6, false));
                        }
                        m1.setTextSize(cn.M(14.0f) + M2);
                        B = m1;
                    }
                } else if (pageBlock2 instanceof TL_iv.pageBlockChannel) {
                    if (n1 == null) {
                        TextPaint textPaint3 = new TextPaint(1);
                        n1 = textPaint3;
                        TextPaint h = xyb.h(textPaint3, 1);
                        o1 = h;
                        h.setTypeface(cn.o());
                    }
                    TextPaint textPaint4 = n1;
                    ((o) iv5Var2).getClass();
                    textPaint4.setColor(l8c.v0(null, l8c.A6, false));
                    n1.setTextSize(cn.M(15.0f));
                    o1.setColor(-1);
                    o1.setTextSize(cn.M(15.0f));
                    B = (dzVar == null || dzVar.J == null) ? n1 : o1;
                } else if (pageBlock2 instanceof zy) {
                    zy zyVar = (zy) pageBlock2;
                    if (charSequence == zyVar.a.articles.get(zyVar.b).title) {
                        if (p1 == null) {
                            TextPaint textPaint5 = new TextPaint(1);
                            p1 = textPaint5;
                            textPaint5.setTypeface(cn.o());
                        }
                        TextPaint textPaint6 = p1;
                        ((o) iv5Var2).getClass();
                        textPaint6.setColor(l8c.v0(null, l8c.A6, false));
                        p1.setTextSize(cn.M(15.0f) + M2);
                        B = p1;
                    } else {
                        TextPaint textPaint7 = q1;
                        if (textPaint7 == null) {
                            textPaint7 = new TextPaint(1);
                            q1 = textPaint7;
                        }
                        ((o) iv5Var2).getClass();
                        textPaint7.setColor(l8c.v0(null, l8c.s6, false));
                        q1.setTextSize(cn.M(14.0f) + M2);
                        B = q1;
                    }
                } else if (!I(pageBlock2) || charSequence == null) {
                    B = B(iv5Var2, richText2, richText2, pageBlock2);
                } else {
                    if (r1 == null) {
                        TextPaint textPaint8 = new TextPaint(1);
                        r1 = textPaint8;
                        ((o) iv5Var2).getClass();
                        textPaint8.setColor(l8c.v0(null, l8c.A6, false));
                    }
                    if (s1 == null) {
                        TextPaint textPaint9 = new TextPaint(1);
                        s1 = textPaint9;
                        ((o) iv5Var2).getClass();
                        textPaint9.setColor(l8c.v0(null, l8c.A6, false));
                    }
                    r1.setTextSize(cn.M(19.0f) + M2);
                    s1.setTextSize(cn.M(16.0f) + M2);
                    B = (!(pageBlock2 instanceof vy) || ((vy) pageBlock2).c.a.ordered) ? s1 : r1;
                }
                CharSequence m = u24.m(z, B.getFontMetricsInt(), false, null, 2);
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
                        staticLayout = new StaticLayout(charSequence2, textPaint10, M, alignment, 1.0f, cn.M(4.0f), false);
                    }
                    r12 = staticLayout;
                    m = charSequence2;
                } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                    i4 = 1;
                    TextPaint textPaint11 = B;
                    r4 = 0;
                    r12 = ekb.c(m, textPaint11, M, Layout.Alignment.ALIGN_CENTER, 0.0f, TextUtils.TruncateAt.END, M, i3, true);
                } else {
                    TextPaint textPaint12 = B;
                    r4 = 0;
                    i4 = 1;
                    r12 = ekb.c(m, textPaint12, M, alignment, cn.M(4.0f), TextUtils.TruncateAt.END, M, i3, true);
                }
                if (r12 != 0) {
                    CharSequence text = r12.getText();
                    if (i2 >= 0 && !iv5Var2.I.isEmpty() && iv5Var2.J != null && (dzVar2 = ((o) iv5Var2).y0[r4].c) != null) {
                        String lowerCase = m.toString().toLowerCase();
                        int i8 = r4;
                        while (true) {
                            int indexOf = lowerCase.indexOf(iv5Var2.J, i8);
                            if (indexOf < 0) {
                                break;
                            }
                            int length = iv5Var2.J.length() + indexOf;
                            if (indexOf == 0 || cn.M1(lowerCase.charAt(indexOf - 1))) {
                                dzVar2.H.put(iv5Var2.J + pageBlock2 + richText2 + indexOf, Integer.valueOf(r12.getLineTop(r12.getLineForOffset(indexOf)) + i2));
                            }
                            i8 = length;
                        }
                    }
                    boolean z2 = text instanceof Spanned;
                    if (z2) {
                        ?? r10 = (Spanned) text;
                        try {
                            rl[] rlVarArr = (rl[]) r10.getSpans(r4, r10.length(), rl.class);
                            int lineCount = r12.getLineCount();
                            if (rlVarArr != null && rlVarArr.length > 0) {
                                for (int i9 = r4; i9 < rlVarArr.length; i9++) {
                                    if (lineCount <= i4) {
                                        dzVar.n.put(rlVarArr[i9].a, Integer.valueOf(i2));
                                    } else {
                                        HashMap hashMap = dzVar.n;
                                        rl rlVar = rlVarArr[i9];
                                        hashMap.put(rlVar.a, Integer.valueOf(i2 + r12.getLineTop(r12.getLineForOffset(r10.getSpanStart(rlVar)))));
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                        try {
                            e6cVarArr = (e6c[]) r10.getSpans(r4, r10.length(), e6c.class);
                        } catch (Exception unused2) {
                        }
                        if (e6cVarArr != null && e6cVarArr.length > 0) {
                            r13 = new lj6(i4);
                            try {
                                r13.n = r4;
                                for (int i10 = r4; i10 < e6cVarArr.length; i10++) {
                                    int spanStart = r10.getSpanStart(e6cVarArr[i10]);
                                    int spanEnd = r10.getSpanEnd(e6cVarArr[i10]);
                                    r13.d(r12, spanStart, 0.0f);
                                    TextPaint textPaint13 = e6cVarArr[i10].a;
                                    int i11 = textPaint13 != null ? textPaint13.baselineShift : r4;
                                    r13.o = i11 != 0 ? i11 + cn.M(i11 > 0 ? 5.0f : -2.0f) : r4;
                                    r12.getSelectionPath(spanStart, spanEnd, r13);
                                }
                                r13.n = i4;
                            } catch (Exception unused3) {
                            }
                            y5cVarArr = (y5c[]) r10.getSpans(r4, r10.length(), y5c.class);
                            if (y5cVarArr != null && y5cVarArr.length > 0) {
                                r9 = new lj6(i4);
                                try {
                                    r9.n = r4;
                                    for (i7 = r4; i7 < y5cVarArr.length; i7++) {
                                        int spanStart2 = r10.getSpanStart(y5cVarArr[i7]);
                                        int spanEnd2 = r10.getSpanEnd(y5cVarArr[i7]);
                                        r9.d(r12, spanStart2, 0.0f);
                                        TextPaint textPaint14 = y5cVarArr[i7].a;
                                        int i12 = textPaint14 != null ? textPaint14.baselineShift : 0;
                                        r9.o = i12 != 0 ? i12 + cn.M(i12 > 0 ? 5.0f : -2.0f) : 0;
                                        r12.getSelectionPath(spanStart2, spanEnd2, r9);
                                    }
                                    r9.n = i4;
                                } catch (Exception unused4) {
                                }
                                lj6Var = r9;
                                lj6Var2 = r13;
                            }
                            r9 = 0;
                            lj6Var = r9;
                            lj6Var2 = r13;
                        }
                        r13 = 0;
                        y5cVarArr = (y5c[]) r10.getSpans(r4, r10.length(), y5c.class);
                        if (y5cVarArr != null) {
                            r9 = new lj6(i4);
                            r9.n = r4;
                            while (i7 < y5cVarArr.length) {
                            }
                            r9.n = i4;
                            lj6Var = r9;
                            lj6Var2 = r13;
                        }
                        r9 = 0;
                        lj6Var = r9;
                        lj6Var2 = r13;
                    } else {
                        lj6Var = null;
                        lj6Var2 = null;
                    }
                    ay ayVar = new ay(iv5Var2);
                    ayVar.d = r12;
                    ayVar.e = lj6Var2;
                    ayVar.f = lj6Var;
                    ayVar.n = pageBlock2;
                    ayVar.r = richText2;
                    ayVar.N = new Stack();
                    ayVar.M = new ArrayList();
                    ayVar.O = new AtomicReference();
                    if (z2) {
                        richText3 = richText;
                        pageBlock3 = pageBlock;
                        i5 = i4;
                        i6 = 0;
                        view2 = view;
                        y8b.a(view2, r12, -1, -1, (Spanned) text, ayVar.N, ayVar.M, null);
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
                                ay ayVar2 = (ay) arrayList.get(i13);
                                if (ayVar2.n != pageBlock3 || (richText3 != null && ayVar2.r == richText3)) {
                                    ayVar2.h(view2);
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
                            arrayList.add(ayVar);
                        }
                        if (view2.isAttachedToWindow()) {
                            ayVar.k(view2);
                        }
                    }
                    return ayVar;
                }
            }
        }
        return null;
    }

    public static void o(iv5 iv5Var, boolean z) {
        if (v1 == null) {
            v1 = new Paint();
            u1 = new Paint();
            Paint paint = new Paint(1);
            x1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            x1.setStrokeWidth(cn.M(1.0f));
            Paint paint2 = new Paint();
            y1 = paint2;
            paint2.setStyle(style);
            y1.setStrokeWidth(cn.M(1.0f) / 2.0f);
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
        int v0 = l8c.v0(null, l8c.X5, false);
        D1.setColor(y50.A((float) Color.blue(v0), 0.0722f, (((float) Color.green(v0)) * 0.7152f) + (((float) Color.red(v0)) * 0.2126f), 255.0f) <= 0.705f ? -3041234 : -6551);
        Paint paint3 = C1;
        int i = l8c.E6;
        paint3.setColor(l8c.v0(null, i, false) & 872415231);
        C1.setPathEffect(lj6.c());
        B1.setColor(l8c.v0(null, i, false) & 872415231);
        B1.setPathEffect(lj6.c());
        Paint paint4 = y1;
        int i2 = l8c.e6;
        paint4.setColor(l8c.v0(null, i2, false));
        x1.setColor(l8c.v0(null, i2, false));
        t1.setColor(251658240);
        w1.setColor(l8c.v0(null, l8c.X6, false));
        E1.setColor(l8c.v0(null, i, false) & 872415231);
        E1.setPathEffect(lj6.c());
        int v02 = l8c.v0(null, l8c.G6, false);
        int red = Color.red(v02);
        int green = Color.green(v02);
        int blue = Color.blue(v02);
        A1.setColor(Color.argb(20, red, green, blue));
        z1.setColor(Color.argb(34, red, green, blue));
        int v03 = l8c.v0(null, i, false);
        u1.setColor(Color.argb(20, Color.red(v03), Color.green(v03), Color.blue(v03)));
        v1.setColor(l8c.v0(null, l8c.Fd, false));
    }

    public static void r(Canvas canvas, iv5 iv5Var, TL_iv.PageBlock pageBlock, int i) {
        if (pageBlock == null || iv5Var == null || v1 == null) {
            return;
        }
        int i2 = 0;
        int M = i - (pageBlock.bottom ? cn.M(6.0f) : 0);
        int i3 = pageBlock.quoteLevels;
        if (i3 == 0) {
            if (pageBlock.level > 0) {
                canvas.drawRect(cn.M(18.0f), 0.0f, cn.M(2.0f) + r0, M, v1);
                return;
            }
            return;
        }
        while (i3 != 0) {
            if ((i3 & 1) != 0) {
                canvas.drawRect(cn.M((i2 * 14) + 18), 0.0f, cn.M(2.0f) + r0, M, v1);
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
    public static void s(iv5 iv5Var, Canvas canvas, l6c l6cVar, int i) {
        m6c m6cVar;
        View view = (View) l6cVar;
        o oVar = (o) iv5Var;
        if (view != null) {
            oVar.getClass();
            if (view.getTag() != null) {
                if (view.getTag() == "bottomSheet") {
                    m6cVar = oVar.U0;
                }
            }
        }
        m6cVar = oVar.T0;
        if (m6cVar != null) {
            m6cVar.Y(canvas, l6cVar, i);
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
        eo9 eo9Var;
        if (!(view instanceof ww)) {
            return (!(view instanceof zw) || (eo9Var = ((zw) view).d) == null) ? view : v(eo9Var.a);
        }
        eo9 eo9Var2 = ((ww) view).d;
        return eo9Var2 != null ? v(eo9Var2.a) : view;
    }

    public static TL_iv.PageBlock w(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof vy) {
            TL_iv.PageBlock pageBlock2 = ((vy) pageBlock).d;
            return pageBlock2 != null ? w(pageBlock2) : pageBlock2;
        }
        if (!(pageBlock instanceof xy)) {
            return pageBlock;
        }
        TL_iv.PageBlock pageBlock3 = ((xy) pageBlock).d;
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

    public static CharSequence z(iv5 iv5Var, TLRPC.WebPage webPage, View view, TL_iv.RichText richText, TL_iv.RichText richText2, TL_iv.PageBlock pageBlock, int i) {
        TextPaint B;
        if (richText2 == null) {
            return null;
        }
        if (richText2 instanceof TL_iv.textFixed) {
            return z(iv5Var, webPage, view, richText, ((TL_iv.textFixed) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textItalic) {
            return z(iv5Var, webPage, view, richText, ((TL_iv.textItalic) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textBold) {
            return z(iv5Var, webPage, view, richText, ((TL_iv.textBold) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textUnderline) {
            return z(iv5Var, webPage, view, richText, ((TL_iv.textUnderline) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textStrike) {
            return z(iv5Var, webPage, view, richText, ((TL_iv.textStrike) richText2).text, pageBlock, i);
        }
        byte b = 0;
        if (richText2 instanceof TL_iv.textEmail) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z(iv5Var, webPage, view, richText, ((TL_iv.textEmail) richText2).text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class);
            if (spannableStringBuilder.length() != 0) {
                spannableStringBuilder.setSpan(new a6c((metricAffectingSpanArr == null || metricAffectingSpanArr.length == 0) ? B(iv5Var, richText, richText2, pageBlock) : null, "mailto:" + C(richText2)), 0, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = 0;
        if (richText2 instanceof TL_iv.textUrl) {
            TL_iv.textUrl texturl = (TL_iv.textUrl) richText2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z(iv5Var, webPage, view, richText, texturl.text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr2 = (MetricAffectingSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), MetricAffectingSpan.class);
            B = (metricAffectingSpanArr2 == null || metricAffectingSpanArr2.length == 0) ? B(iv5Var, richText, richText2, pageBlock) : null;
            Object e6cVar = texturl.webpage_id != 0 ? new e6c(B, C(richText2)) : new a6c(B, C(richText2));
            if (spannableStringBuilder2.length() != 0) {
                spannableStringBuilder2.setSpan(e6cVar, 0, spannableStringBuilder2.length(), 33);
            }
            return spannableStringBuilder2;
        }
        if (richText2 instanceof TL_iv.textPlain) {
            return ((TL_iv.textPlain) richText2).text;
        }
        if (richText2 instanceof TL_iv.textAnchor) {
            TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText2;
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(z(iv5Var, webPage, view, richText, textanchor.text, pageBlock, i));
            String str = textanchor.name;
            rl rlVar = new rl();
            rlVar.a = str.toLowerCase();
            spannableStringBuilder3.setSpan(rlVar, 0, spannableStringBuilder3.length(), 17);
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
                        spannableStringBuilder4.setSpan(new o6c(), spannableStringBuilder4.length() - i2, spannableStringBuilder4.length(), 33);
                    }
                    int i5 = i3;
                    int i6 = i2;
                    CharSequence z = z(iv5Var, webPage, view, richText, richText3, pageBlock, i);
                    int A = A(x);
                    int length = spannableStringBuilder4.length();
                    spannableStringBuilder4.append(z);
                    if (A != 0 && !(z instanceof SpannableStringBuilder)) {
                        if ((A & 8) != 0 || (A & 512) != 0) {
                            String C = C(richText3);
                            if (C == null) {
                                C = C(richText);
                            }
                            Object e6cVar2 = (A & 512) != 0 ? new e6c(B(iv5Var, richText, x, pageBlock), C) : new a6c(B(iv5Var, richText, x, pageBlock), C);
                            if (length != spannableStringBuilder4.length()) {
                                spannableStringBuilder4.setSpan(e6cVar2, length, spannableStringBuilder4.length(), 33);
                            }
                        } else if (length != spannableStringBuilder4.length()) {
                            TextPaint B2 = B(iv5Var, richText, x, pageBlock);
                            z5c z5cVar = new z5c();
                            z5cVar.a = B2;
                            spannableStringBuilder4.setSpan(z5cVar, length, spannableStringBuilder4.length(), 33);
                        }
                    }
                    if (i4 != 0 && i5 != size - 1) {
                        spannableStringBuilder4.append((CharSequence) " ");
                        spannableStringBuilder4.setSpan(new o6c(), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    i3 = i5 + 1;
                    i2 = i6;
                    c = '\n';
                    j = 0;
                }
                return spannableStringBuilder4;
            }
            if (richText2 instanceof TL_iv.textSubscript) {
                return z(iv5Var, webPage, view, richText, ((TL_iv.textSubscript) richText2).text, pageBlock, i);
            }
            if (richText2 instanceof TL_iv.textSuperscript) {
                return z(iv5Var, webPage, view, richText, ((TL_iv.textSuperscript) richText2).text, pageBlock, i);
            }
            if (richText2 instanceof TL_iv.textMarked) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(z(iv5Var, webPage, view, richText, ((TL_iv.textMarked) richText2).text, pageBlock, i));
                MetricAffectingSpan[] metricAffectingSpanArr3 = (MetricAffectingSpan[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), MetricAffectingSpan.class);
                if (spannableStringBuilder5.length() != 0) {
                    B = (metricAffectingSpanArr3 == null || metricAffectingSpanArr3.length == 0) ? B(iv5Var, richText, richText2, pageBlock) : null;
                    y5c y5cVar = new y5c();
                    y5cVar.a = B;
                    spannableStringBuilder5.setSpan(y5cVar, 0, spannableStringBuilder5.length(), 33);
                }
                return spannableStringBuilder5;
            }
            if (richText2 instanceof TL_iv.textSpoiler) {
                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(z(iv5Var, webPage, view, richText, ((TL_iv.textSpoiler) richText2).text, pageBlock, i));
                if (spannableStringBuilder6.length() != 0) {
                    c7c c7cVar = new c7c();
                    c7cVar.a |= 256;
                    spannableStringBuilder6.setSpan(new d7c(c7cVar, 0), 0, spannableStringBuilder6.length(), 33);
                }
                return spannableStringBuilder6;
            }
            if (richText2 instanceof TL_iv.textPhone) {
                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(z(iv5Var, webPage, view, richText, ((TL_iv.textPhone) richText2).text, pageBlock, i));
                MetricAffectingSpan[] metricAffectingSpanArr4 = (MetricAffectingSpan[]) spannableStringBuilder7.getSpans(0, spannableStringBuilder7.length(), MetricAffectingSpan.class);
                if (spannableStringBuilder7.length() != 0) {
                    spannableStringBuilder7.setSpan(new a6c((metricAffectingSpanArr4 == null || metricAffectingSpanArr4.length == 0) ? B(iv5Var, richText, richText2, pageBlock) : null, "tel:" + C(richText2)), 0, spannableStringBuilder7.length(), 33);
                }
                return spannableStringBuilder7;
            }
            if (richText2 instanceof TL_iv.textImage) {
                TL_iv.textImage textimage = (TL_iv.textImage) richText2;
                TLRPC.Document a = cz.a(webPage, textimage.document_id);
                TLRPC.Photo e = cz.e(webPage, textimage.photo_id);
                if (a != null) {
                    SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("*");
                    int M = cn.M(textimage.w);
                    int M2 = cn.M(textimage.h);
                    int abs = Math.abs(i);
                    if (M > abs) {
                        M2 = (int) (M2 * (abs / M));
                        M = abs;
                    }
                    if (view != null) {
                        int i7 = l8c.X5;
                        ((o) iv5Var).getClass();
                        boolean z2 = cn.B(l8c.v0(null, i7, false)) <= 0.705f;
                        x5c x5cVar = new x5c();
                        Locale locale = Locale.US;
                        String str2 = M + "_" + M2 + "_i";
                        x5cVar.b = M;
                        x5cVar.c = M2;
                        boolean z3 = z2;
                        ImageReceiver imageReceiver = new ImageReceiver(view);
                        x5cVar.a = imageReceiver;
                        imageReceiver.N0 = true;
                        if (z3) {
                            imageReceiver.k1 = new w5c(b);
                        }
                        imageReceiver.Y(xz5.b(a), str2, xz5.c(ok4.y(a.thumbs, 90, false, null, false), a), str2, null, -1L, null, webPage, 1);
                        spannableStringBuilder8.setSpan(x5cVar, 0, spannableStringBuilder8.length(), 33);
                    }
                    return spannableStringBuilder8;
                }
                if (e instanceof rld) {
                    rld rldVar = (rld) e;
                    SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder("*");
                    int M3 = cn.M(textimage.w);
                    int M4 = cn.M(textimage.h);
                    int abs2 = Math.abs(i);
                    if (M3 > abs2) {
                        M4 = (int) (M4 * (abs2 / M3));
                        M3 = abs2;
                    }
                    if (view != null) {
                        x5c x5cVar2 = new x5c();
                        x5cVar2.b = M3;
                        x5cVar2.c = M4;
                        ImageReceiver imageReceiver2 = new ImageReceiver(view);
                        x5cVar2.a = imageReceiver2;
                        imageReceiver2.N0 = true;
                        sld.g(rldVar, imageReceiver2, new wd((byte) 10));
                        spannableStringBuilder9.setSpan(x5cVar2, 0, spannableStringBuilder9.length(), 33);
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
                    uc6 a2 = uc6.a(textmath.source, cn.M(20.0f), true);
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
                    int i10 = l8c.A6;
                    ((o) iv5Var).getClass();
                    spannableStringBuilder10.setSpan(new x5c(view, bitmap, i8, i9, l8c.v0(null, i10, false), textmath.depth), 0, spannableStringBuilder10.length(), 33);
                    String str3 = textmath.source;
                    if (str3 != null && !str3.isEmpty()) {
                        spannableStringBuilder10.setSpan(new r6c(textmath.source), 0, spannableStringBuilder10.length(), 33);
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
        sy syVar = this.O;
        boolean z = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            float width = syVar != null ? syVar.M * syVar.c.getWidth() : this.k0.getX();
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = r0.getMeasuredWidth() - width;
            if (syVar != null) {
                animatorSet.playTogether(syVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, (Property<a, Float>) View.TRANSLATION_X, r0.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, r0.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / r0.getMeasuredWidth()) * measuredWidth), j38.Y3));
            animatorSet.setInterpolator(m93.h);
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
        this.y0[0].setBackgroundColor(syVar == null ? 0 : this.p0.getColor());
        c0(-1, arrayList.get(arrayList.size() - 2), true);
        m mVar = this.y0[0];
        mVar.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        mVar.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y0[0], (Property<m, Float>) View.TRANSLATION_X, mVar.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(m93.h);
        animatorSet2.addListener(new e(this));
        animatorSet2.start();
        vv vvVar = this.l0;
        m mVar2 = this.y0[0];
        vvVar.setMenuColors((mVar2 == null || !yxa.q0) ? l8c.v0(null, l8c.yl, false) : mVar2.getBackgroundColor());
        vv vvVar2 = this.l0;
        m mVar3 = this.y0[0];
        vvVar2.d((mVar3 == null || !yxa.q0) ? l8c.v0(null, l8c.yl, false) : mVar3.getActionBarColor(), true);
        vv vvVar3 = this.l0;
        m mVar4 = this.y0[0];
        vvVar3.setIsTonsite(mVar4 != null && mVar4.d());
        vv vvVar4 = this.l0;
        m mVar5 = this.y0[0];
        if (mVar5 != null && mVar5.c()) {
            z = true;
        }
        vvVar4.setIsLocal(z);
        this.Y0 = true;
    }

    public final void E(int i) {
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.j0;
        sy syVar = this.O;
        boolean z = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            float width = syVar != null ? syVar.M * syVar.c.getWidth() : this.k0.getX();
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = r9.getMeasuredWidth() - width;
            if (syVar != null) {
                animatorSet.playTogether(syVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, (Property<a, Float>) View.TRANSLATION_X, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, r9.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / r9.getMeasuredWidth()) * measuredWidth), j38.Y3));
            animatorSet.setInterpolator(m93.h);
            animatorSet.addListener(new f(this));
            animatorSet.start();
            this.Y0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        this.y0[1].setVisibility(0);
        this.y0[1].setAlpha(1.0f);
        this.y0[1].setTranslationX(0.0f);
        this.y0[0].setBackgroundColor(syVar == null ? 0 : this.p0.getColor());
        c0(-1, arrayList.get(i), true);
        m mVar = this.y0[0];
        mVar.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        mVar.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y0[0], (Property<m, Float>) View.TRANSLATION_X, mVar.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(m93.h);
        animatorSet2.addListener(new g(this, i));
        animatorSet2.start();
        vv vvVar = this.l0;
        m mVar2 = this.y0[0];
        vvVar.setMenuColors((mVar2 == null || !yxa.q0) ? l8c.v0(null, l8c.yl, false) : mVar2.getBackgroundColor());
        vv vvVar2 = this.l0;
        m mVar3 = this.y0[0];
        vvVar2.d((mVar3 == null || !yxa.q0) ? l8c.v0(null, l8c.yl, false) : mVar3.getActionBarColor(), true);
        vv vvVar3 = this.l0;
        m mVar4 = this.y0[0];
        vvVar3.setIsTonsite(mVar4 != null && mVar4.d());
        vv vvVar4 = this.l0;
        m mVar5 = this.y0[0];
        if (mVar5 != null && mVar5.c()) {
            z = true;
        }
        vvVar4.setIsLocal(z);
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
                    tk4.g(e, true);
                }
            }
        }
        this.P.getWindow().clearFlags(128);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.R;
            if (i2 >= arrayList.size()) {
                this.k0.post(new zu(this, (byte) 11));
                j38.f(this.b0).k(j38.f1, new Object[0]);
                return;
            } else {
                ((j) arrayList.get(i2)).a(false);
                i2++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v36, types: [org.telegram.tgnet.TLRPC$WebPage] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Object, org.telegram.ui.o] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final boolean L(fi7 fi7Var, TLRPC.TL_webPage tL_webPage, String str, String str2) {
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
        sy syVar = this.O;
        if (syVar == null && this.Z) {
            return false;
        }
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && (eVar.getParentLayout() instanceof ActionBarLayout)) {
            cn.x1((ActionBarLayout) this.Q.getParentLayout());
        }
        if (fi7Var != null) {
            tL_webPage2 = tL_webPage == null ? fi7Var.k.media.webpage : tL_webPage;
            z = (tL_webPage2 == null || (page = tL_webPage2.cached_page) == null || page.local == null) ? false : true;
            for (int i = 0; i < fi7Var.k.entities.size(); i++) {
                TLRPC.MessageEntity messageEntity = fi7Var.k.entities.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                    try {
                        String str3 = fi7Var.k.message;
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
                        tk4.g(e, true);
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
        if (syVar == null || arrayList.isEmpty()) {
            z2 = z;
            r5 = 0;
        } else {
            z2 = z;
            r5 = 1;
        }
        if (r5 == 0) {
            arrayList.clear();
            this.k0.setTranslationX(0.0f);
            if (syVar != null) {
                syVar.M = 0.0f;
                syVar.c.invalidate();
                syVar.u();
                syVar.r();
            }
            this.k0.setTranslationY(0.0f);
            this.y0[0].setTranslationY(0.0f);
            this.y0[0].setTranslationX(0.0f);
            this.y0[1].setTranslationX(0.0f);
            this.y0[0].setAlpha(1.0f);
            this.j0.setInnerTranslationX(0.0f);
            this.y0[0].f();
            V(cn.M(56.0f));
        }
        if (syVar != null && my0.U0) {
            syVar.a.d();
        }
        if (tL_webPage2 != null) {
            boolean e2 = e(tL_webPage2, substring, r5);
            if (!z2) {
                String str4 = (e2 || substring == null) ? null : substring;
                TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
                tLMethod_messages_getWebPage.url = tL_webPage2.url;
                TL_iv.Page page2 = tL_webPage2.cached_page;
                if ((page2 instanceof TL_iv.TL_pagePart_layer82) || page2.part) {
                    tLMethod_messages_getWebPage.hash = 0;
                } else {
                    tLMethod_messages_getWebPage.hash = tL_webPage2.hash;
                }
                int i3 = fi7Var != null ? fi7Var.K1 : hwc.w0;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_getWebPage, new nv((o) this, i3, tL_webPage2, fi7Var, (boolean) r5, str4));
            }
        } else {
            d(r5, str2);
        }
        vv vvVar = this.l0;
        if (vvVar != null && r5 == 0) {
            vvVar.setIsLocal(this.y0[0].c());
        }
        this.X = null;
        byte b = 28;
        if (syVar != null) {
            if (r5 == 0) {
                cn.F2(this.j0);
                syVar.d = this.j0;
                syVar.A();
                syVar.c.addView(this.j0, mgf.c(-1.0f, -1));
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
                tk4.g(e3, true);
                return false;
            }
        }
        this.Z = true;
        this.d0 = (byte) 1;
        if (r5 == 0) {
            if (syVar == null) {
                this.j0.setAlpha(0.0f);
                this.k0.setAlpha(0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, (Property<ArticleViewer$WindowView, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.k0, (Property<a, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.j0, (Property<ArticleViewer$WindowView, Float>) View.TRANSLATION_X, cn.M(56.0f), 0.0f));
                this.e0 = new zu(this, (byte) 9);
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(this.g0);
                animatorSet.addListener(new zv(this));
                this.f0 = System.currentTimeMillis();
                cn.g3(new jj2(this, animatorSet, b));
            } else if (r5 != 0) {
                syVar.a.e();
            } else if (!syVar.h) {
                syVar.q(syVar.b);
                syVar.o();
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
        ((LaunchActivity) this.P).v0(new yx1(bundle), false, true);
        l(false, true);
    }

    public final void O(String str, String str2, uv uvVar) {
        Activity activity = this.P;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        m mVar = this.y0[0];
        if (mVar == null || !mVar.c()) {
            P(str, str2, uvVar);
            return;
        }
        String M0 = xo6.M0(2131747344, null);
        int indexOf = M0.indexOf("%");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(M0, str));
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new URLSpan(str), indexOf, str.length() + indexOf, 33);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, this.P);
        String M02 = xo6.M0(2131747341, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M02;
        efVar.X = spannableStringBuilder;
        efVar.l0 = false;
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131747379, null), new ov((Object) this, (Object) str, (Object) str2, (Object) uvVar, (byte) 0));
        alertDialog$Builder.o();
    }

    public final void P(String str, String str2, uv uvVar) {
        sy syVar;
        uv uvVar2 = this.R0;
        if (uvVar2 != null) {
            uvVar2.a(false);
        }
        this.R0 = uvVar;
        if (this.K0 != 0) {
            ConnectionsManager.getInstance(this.b0).cancelRequest(this.K0, false);
            this.K0 = 0;
        }
        boolean[] zArr = new boolean[1];
        if (m31.n(this.P, str, false)) {
            if (!this.h0.isEmpty() || (syVar = this.O) == null) {
                return;
            }
            syVar.a(false);
            return;
        }
        pv pvVar = new pv(this, str, zArr, uvVar);
        int i = this.M0 + 1;
        this.M0 = i;
        Z(true);
        TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
        tLMethod_messages_getWebPage.url = str;
        tLMethod_messages_getWebPage.hash = 0;
        this.K0 = ConnectionsManager.getInstance(this.b0).sendRequest(tLMethod_messages_getWebPage, new qv(this, i, uvVar, str2, pvVar, tLMethod_messages_getWebPage));
        if (uvVar != null) {
            uvVar.b = new us7((Object) this, i, (Object) uvVar, (byte) 5);
            uvVar.d();
        }
    }

    public final void Q() {
        TextView textView = this.G0;
        if (textView != null) {
            int i = l8c.c6;
            l4a d0 = l8c.d0(l8c.v0(null, i, false), 2, -1);
            j9c M = n9c.M(i);
            textView.setBackground(d0);
            n9c.j(textView, d0, null, M, null);
            n9c.X(this.G0, l8c.y8, null);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.F0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            n9c.h(l8c.A8, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
        ImageView imageView = this.v0;
        if (imageView != null) {
            n9c.s(imageView, l8c.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.v0;
            int i2 = l8c.t8;
            n9c.R(imageView2, l8c.d0(l8c.v0(null, i2, false), 1, -1), null, n9c.M(i2), null);
        }
        ImageView imageView3 = this.w0;
        if (imageView3 != null) {
            n9c.s(imageView3, l8c.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView4 = this.w0;
            int i3 = l8c.t8;
            n9c.R(imageView4, l8c.d0(l8c.v0(null, i3, false), 1, -1), null, n9c.M(i3), null);
        }
        kp kpVar = this.x0;
        if (kpVar != null) {
            n9c.U(kpVar, l8c.A6, null);
        }
        vv vvVar = this.l0;
        if (vvVar != null) {
            m mVar = this.y0[0];
            vvVar.setMenuColors((mVar == null || !yxa.q0) ? l8c.v0(null, l8c.yl, false) : mVar.getBackgroundColor());
            vv vvVar2 = this.l0;
            m mVar2 = this.y0[0];
            vvVar2.d((mVar2 == null || !yxa.q0) ? l8c.v0(null, l8c.yl, false) : mVar2.getActionBarColor(), true);
        }
        this.p0.setColor(l8c.v0(null, l8c.yl, false));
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
        Point point = cn.q;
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
                    pageblockparagraph.text = sld.d(textanchor.text, !isEmpty ? mVarArr[0].c.I.cached_page.url.toLowerCase() : mVarArr[0].c.I.url.toLowerCase(), lowerCase);
                    this.y0[0].c.getClass();
                    int I = dz.I(pageblockparagraph);
                    vp9 x = this.y0[0].c.x(null, I);
                    View view = x.a;
                    this.y0[0].c.H(I, x, pageblockparagraph, 0, 0, false);
                    i01 j = j19.j(this.P, false, 1, null);
                    j.w0 = false;
                    j.x0 = false;
                    LinearLayout linearLayout = new LinearLayout(this.P);
                    linearLayout.setOrientation(1);
                    m6c m6cVar = new m6c();
                    this.U0 = m6cVar;
                    m6cVar.Q(linearLayout);
                    this.U0.D = new xv(this, b2);
                    ac acVar = new ac(this.P, (byte) 11);
                    acVar.setTextSize(1, 16.0f);
                    acVar.setTypeface(cn.o());
                    acVar.setText(xo6.M0(2131748831, null));
                    acVar.setGravity((this.y0[0].c.K ? 5 : 3) | 16);
                    acVar.setTextColor(l8c.v0(null, l8c.A6, false));
                    acVar.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                    linearLayout.addView(acVar, new LinearLayout.LayoutParams(-1, cn.M(48.0f) + 1));
                    view.setTag("bottomSheet");
                    linearLayout.addView(view, mgf.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                    x6c m = this.U0.m(this.P);
                    wga wgaVar = new wga(this, this.P, linearLayout, b2);
                    j.A0 = new sv(this, b);
                    wgaVar.addView(linearLayout, -1, -2);
                    wgaVar.addView(m, -1, -2);
                    j.Q = wgaVar;
                    if (this.T0.w()) {
                        this.T0.e(false);
                    }
                    this.M = j;
                    Y(j);
                    return true;
                }
                if (num2.intValue() >= 0 && num2.intValue() < this.y0[0].c.e.size()) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) this.y0[0].c.e.get(num2.intValue());
                    TL_iv.PageBlock w = w(pageBlock);
                    if ((w instanceof ty) && M((ty) w)) {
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
                            int I2 = dz.I(pageBlock);
                            vp9 x2 = this.y0[0].c.x(null, I2);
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
                        this.y0[0].d.g1(num2.intValue(), (-cn.M(56.0f)) - num.intValue());
                        return true;
                    }
                    tv tvVar = new tv(this.y0[0].getContext());
                    tvVar.a = num2.intValue();
                    tvVar.s = (-cn.M(56.0f)) - num.intValue();
                    this.y0[0].d.v0(tvVar);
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
        ty tyVar;
        TL_iv.PageBlock pageBlock2;
        if (i < 0 || i >= this.I.size()) {
            f0();
            return;
        }
        this.K = i;
        f0();
        oy oyVar = (oy) this.I.get(i);
        TL_iv.PageBlock w = w(oyVar.c);
        int size2 = this.y0[0].c.e.size();
        for (int i3 = 0; i3 < size2; i3++) {
            TL_iv.PageBlock pageBlock3 = (TL_iv.PageBlock) this.y0[0].c.e.get(i3);
            if ((pageBlock3 instanceof ty) && ((pageBlock2 = (tyVar = (ty) pageBlock3).b) == oyVar.c || pageBlock2 == w)) {
                if (M(tyVar)) {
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
                    TL_iv.PageBlock pageBlock5 = oyVar.c;
                    if (pageBlock4 == pageBlock5 || pageBlock4 == w || ((pageBlock4 instanceof ty) && ((pageBlock = ((ty) pageBlock4).b) == pageBlock5 || pageBlock == w))) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    return;
                }
                if ((w instanceof ty) && M((ty) w)) {
                    this.y0[0].c.M();
                    this.y0[0].c.f();
                }
                String str = this.J + oyVar.c + oyVar.b + oyVar.a;
                Integer num = (Integer) this.y0[0].c.H.get(str);
                if (num == null) {
                    dz dzVar = this.y0[0].c;
                    TL_iv.PageBlock pageBlock6 = oyVar.c;
                    dzVar.getClass();
                    int I = dz.I(pageBlock6);
                    vp9 x = this.y0[0].c.x(null, I);
                    this.y0[0].c.H(I, x, oyVar.c, 0, 0, false);
                    x.a.measure(View.MeasureSpec.makeMeasureSpec(this.y0[0].b.getMeasuredWidth(), TLObject.FLAG_30), 0);
                    num = (Integer) this.y0[0].c.H.get(str);
                    if (num == null) {
                        num = 0;
                    }
                }
                yv yvVar = new yv(this.y0[0].getContext());
                if (this.y0[0].c.M) {
                    i2++;
                }
                yvVar.a = i2;
                yvVar.s = -(cn.M(100.0f) + ((this.N0 - cn.M(56.0f)) - num.intValue()));
                yvVar.t = 1.2f;
                this.y0[0].d.v0(yvVar);
                this.y0[0].b.n1();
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
        vv vvVar = this.l0;
        if (vvVar == null || vvVar.a0 || vvVar.d0) {
            return;
        }
        int j = Utilities.j(i, cn.M(56.0f), cn.M(24.0f));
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
        sy syVar;
        jf6 jf6Var = this.Z0;
        if (jf6Var != null) {
            jf6Var.a();
            this.Z0 = null;
        }
        this.Z0 = LaunchActivity.d0();
        this.Q = eVar;
        int currentAccount = !(eVar instanceof t94) ? eVar.getCurrentAccount() : hwc.w0;
        this.b0 = currentAccount;
        j38.f(currentAccount).b(this, j38.g2);
        j38.f(this.b0).b(this, j38.h2);
        j38.f(this.b0).b(this, j38.i2);
        j38.f(this.b0).b(this, j38.j2);
        j38.f(this.b0).b(this, j38.r4);
        Activity activity2 = this.P;
        if (activity2 == activity || !(activity2 == null || !this.N || (syVar = this.O) == null || syVar.e == null)) {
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
        this.j0.addView(aVar, mgf.e(-1, -1, 51));
        if (this.O == null) {
            this.j0.setFitsSystemWindows(true);
            this.k0.setOnApplyWindowInsetsListener(new vu(b));
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.T = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        byte b3 = 4;
        this.T.setVisibility(4);
        this.j0.addView(this.T, mgf.c(-1.0f, -1));
        iz izVar = new iz(activity);
        this.V = izVar;
        izVar.setVisibility(0);
        this.V.setBackgroundColor(-16777216);
        byte b4 = 17;
        this.T.addView(this.V, mgf.e(-1, -1, 17));
        this.U = new TextureView(activity);
        byte b5 = 2;
        this.y0 = new m[2];
        int i = 0;
        while (true) {
            m[] mVarArr = this.y0;
            byte b6 = 14;
            if (i >= mVarArr.length) {
                break;
            }
            m mVar = new m(this, activity);
            mVarArr[i] = mVar;
            mVar.setVisibility(i == 0 ? 0 : 8);
            this.k0.addView(mVar, mgf.d(-1, -1.0f, j38.D1, 0.0f, 0.0f, 0.0f, 0.0f));
            mVar.b.setOnItemLongClickListener(new yu(this));
            mVar.b.setOnItemClickListener(new n(this, mVar, b6));
            i++;
        }
        this.k0.addView(new FrameLayout(activity), mgf.d(-1, -1.0f, j38.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.A0.setColor(-16777216);
        this.B0.setColor(-16777216);
        this.E0.setColor(-14408666);
        this.C0.setColor(-16777216);
        vv vvVar = new vv(this, activity);
        this.l0 = vvVar;
        vvVar.i0 = this.O != null;
        this.k0.addView(vvVar, mgf.e(-1, -2, 48));
        this.l0.setOnClickListener(new s(this, activity, b4));
        this.l0.f0.addTextChangedListener(new d7(this, b5));
        ib ibVar = new ib(activity);
        this.m0 = ibVar;
        ibVar.setOpenProgress(0.0f);
        this.m0.x.l(new x(this, b3));
        this.k0.addView(this.m0, mgf.c(-1.0f, -1));
        this.n0 = new zu(this, b);
        this.l0.P.setOnClickListener(new xu(this, b5));
        this.l0.P.setOnLongClickListener(new av(this, b));
        byte b7 = 3;
        this.l0.setMenuListener(new x0(this, activity, b7));
        this.l0.S.setOnClickListener(new xu(this, b7));
        b6 b6Var = new b6(this.P, b2);
        this.u0 = b6Var;
        b6Var.setOnTouchListener(new s8((byte) 14));
        this.u0.setWillNotDraw(false);
        this.u0.setTranslationY(cn.M(51.0f));
        this.u0.setVisibility(4);
        this.u0.setFocusable(true);
        this.u0.setFocusableInTouchMode(true);
        this.u0.setClickable(true);
        this.u0.setPadding(0, cn.M(3.0f), 0, 0);
        this.k0.addView(this.u0, mgf.e(-1, 51, 80));
        new sa6(this.j0, false, new wu(this, b));
        ImageView imageView = new ImageView(this.P);
        this.v0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.v0.setImageResource(R.drawable.msg_go_up);
        ImageView imageView2 = this.v0;
        int i2 = l8c.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView2, i2, null, mode);
        ImageView imageView3 = this.v0;
        int i3 = l8c.t8;
        n9c.R(imageView3, l8c.d0(l8c.v0(null, i3, false), 1, -1), null, n9c.M(i3), null);
        this.u0.addView(this.v0, mgf.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
        this.v0.setOnClickListener(new xu(this, b));
        this.v0.setContentDescription(xo6.M0(2131754774, null));
        ImageView imageView4 = new ImageView(this.P);
        this.w0 = imageView4;
        imageView4.setScaleType(scaleType);
        this.w0.setImageResource(R.drawable.msg_go_down);
        n9c.s(this.w0, i2, null, mode);
        n9c.R(this.w0, l8c.d0(l8c.v0(null, i3, false), 1, -1), null, n9c.M(i3), null);
        this.u0.addView(this.w0, mgf.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w0.setOnClickListener(new xu(this, b2));
        this.w0.setContentDescription(xo6.M0(2131754773, null));
        kp kpVar = new kp(this.P, true, true, true);
        this.x0 = kpVar;
        kpVar.setScaleProperty(0.6f);
        this.x0.b(0.4f, 350L, m93.h);
        n9c.U(this.x0, i2, null);
        this.x0.setTextSize(cn.M(15.0f));
        this.x0.setTypeface(cn.o());
        this.x0.setGravity(3);
        this.x0.getDrawable().N = cn.q.x;
        this.u0.addView(this.x0, mgf.d(-2, -2.0f, 19, 18.0f, 0.0f, 108.0f, 0.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.i0 = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 98;
        layoutParams.softInputMode = 48;
        layoutParams.flags = 131072;
        int v0 = this.O == null ? l8c.v0(null, l8c.U6, true) : l8c.v0(null, l8c.U6, false);
        int i4 = (cn.B(v0) < 0.721f || Build.VERSION.SDK_INT < 26) ? 1792 : 1808;
        this.C0.setColor(v0);
        this.D0 = true;
        WindowManager.LayoutParams layoutParams2 = this.i0;
        layoutParams2.systemUiVisibility = i4;
        layoutParams2.flags |= -2147417856;
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams2.layoutInDisplayCutoutMode = 1;
        }
        m6c m6cVar = new m6c();
        this.T0 = m6cVar;
        m6cVar.Q(this.y0[0].b);
        if (pq7.v1(this.b0).o4.s()) {
            this.T0.k0 = new yu(this);
        }
        m6c m6cVar2 = this.T0;
        m6cVar2.z0 = this.y0[0].d;
        m6cVar2.D = new xv(this, b);
        this.k0.addView(m6cVar2.m(activity));
        a aVar2 = this.k0;
        cv8 cv8Var = new cv8(aVar2, aVar2);
        this.V0 = cv8Var;
        cv8Var.F = new yu(this);
        cv8Var.E = new fxd((Object) this, (byte) 6);
        this.p0.setColor(l8c.v0(null, l8c.yl, false));
        e0(this);
    }

    public final void X(String str) {
        String str2;
        if (this.P == null) {
            return;
        }
        i01 i01Var = this.M;
        if (i01Var != null) {
            i01Var.dismiss();
            this.M = null;
        }
        byte b = 1;
        i01 j = j19.j(this.P, false, 1, null);
        try {
            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e) {
            tk4.g(e, true);
            str2 = str;
        }
        j.R = str2;
        j.S = false;
        j.T = true;
        CharSequence[] charSequenceArr = {xo6.M0(2131747379, null), xo6.M0(2131751690, null)};
        jj jjVar = new jj(this, str, b);
        j.O = charSequenceArr;
        j.N = jjVar;
        j.J0 = new kv(this, b);
        Y(j);
    }

    public final void Y(i01 i01Var) {
        if (this.P != null) {
            try {
                i01 i01Var2 = this.o0;
                if (i01Var2 != null) {
                    i01Var2.dismiss();
                    this.o0 = null;
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            try {
                this.o0 = i01Var;
                i01Var.setCanceledOnTouchOutside(true);
                this.o0.setOnDismissListener(new kv(this, (byte) 0));
                i01Var.show();
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
        }
    }

    public final void Z(boolean z) {
        cn.r(this.n0);
        vv vvVar = this.l0;
        if (!z) {
            vvVar.h0.a(true, 1.0f);
            return;
        }
        vvVar.h0.a(false, 0.0f);
        this.l0.h0.a(true, 0.3f);
        cn.h3(this.n0, 100L);
    }

    @Override // iv5
    public final void a(dz dzVar, a6c a6cVar) {
        String str;
        String str2;
        wj6 wj6Var;
        if (a6cVar == null || (str = a6cVar.b) == null) {
            return;
        }
        i01 i01Var = this.M;
        uv uvVar = null;
        if (i01Var != null) {
            i01Var.dismiss();
            this.M = null;
        }
        int lastIndexOf = str.lastIndexOf(35);
        boolean z = false;
        if (lastIndexOf != -1) {
            boolean isEmpty = TextUtils.isEmpty(dzVar.I.cached_page.url);
            TLRPC.WebPage webPage = dzVar.I;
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
        ay ayVar = this.d;
        if (ayVar != null && (wj6Var = this.b) != null) {
            uvVar = new uv(this, ayVar, wj6Var);
        }
        O(str, str2, uvVar);
    }

    public final void a0() {
        LaunchActivity launchActivity;
        FrameLayout frameLayout;
        if (!this.a0 || (launchActivity = LaunchActivity.O1) == null || launchActivity.isFinishing()) {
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
        new d61(frameLayout, null).G(R.raw.chats_infotip, 4, cn.R2(xo6.M0(2131752817, null), -1, 0, new zu(this, (byte) 8), null)).k(true);
    }

    @Override // iv5
    public final boolean b(dz dzVar, TL_iv.PageBlock pageBlock) {
        int indexOf;
        List list;
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (!(pageBlock instanceof TL_iv.pageBlockVideo) || cz.g(dzVar.I, pageBlock)) {
                ArrayList arrayList = new ArrayList(dzVar.f);
                indexOf = dzVar.f.indexOf(pageBlock);
                list = arrayList;
            } else {
                list = Collections.singletonList(pageBlock);
                indexOf = 0;
            }
            PhotoViewer r0 = PhotoViewer.r0();
            r0.U1(null, this.Q, null);
            if (r0.n1(null, null, null, null, null, null, null, indexOf, new ey(this, list), null, 0L, 0L, 0L, true, new ly(this, dzVar.I, list), null)) {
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
        ofFloat.addUpdateListener(new hv(this, (byte) 1));
        this.c1.addListener(new a8((byte) 2, (Object) this, z));
        this.c1.setDuration(320L);
        this.c1.setInterpolator(m93.h);
        this.c1.start();
    }

    public final void c0(int i, Object obj, boolean z) {
        if (obj != null) {
            if ((!(obj instanceof TLRPC.WebPage) || ((TLRPC.WebPage) obj).cached_page == null) && !(obj instanceof yx)) {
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
                sy syVar = this.O;
                if (syVar != null) {
                    syVar.z();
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
                    Point point = cn.q;
                    mVar2.setTranslationX(point.x);
                    this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[0], (Property<m, Float>) View.TRANSLATION_X, point.x, 0.0f));
                } else if (i == -1) {
                    this.y0[0].setTranslationX(0.0f);
                    this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[1], (Property<m, Float>) View.TRANSLATION_X, 0.0f, cn.q.x));
                }
                this.z0.setDuration(320L);
                this.z0.setInterpolator(m93.h);
                this.z0.addListener(new c(this, i2));
                this.j0.f = true;
                vv vvVar = this.l0;
                m mVar3 = this.y0[0];
                vvVar.setMenuColors((mVar3 == null || !yxa.q0) ? l8c.v0(null, l8c.yl, false) : mVar3.getBackgroundColor());
                vv vvVar2 = this.l0;
                m mVar4 = this.y0[0];
                vvVar2.d((mVar4 == null || !yxa.q0) ? l8c.v0(null, l8c.yl, false) : mVar4.getActionBarColor(), true);
                vv vvVar3 = this.l0;
                m mVar5 = this.y0[0];
                vvVar3.setIsTonsite(mVar5 != null && mVar5.d());
                vv vvVar4 = this.l0;
                m mVar6 = this.y0[0];
                vvVar4.setIsLocal(mVar6 != null && mVar6.c());
                AnimatorSet animatorSet = this.z0;
                Objects.requireNonNull(animatorSet);
                cn.g3(new bv(animatorSet, (byte) 0));
            }
            if (!z) {
                this.T0.e(true);
            }
            dz dzVar = this.y0[z ? 1 : 0].c;
            if (z) {
                obj = y50.g(2, this.h0);
            }
            this.y0[z ? 1 : 0].a();
            if (obj instanceof TLRPC.WebPage) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj;
                this.y0[z ? 1 : 0].setWeb(null);
                this.y0[z ? 1 : 0].setType(0);
                TL_iv.Page page = webPage.cached_page;
                dzVar.K = page.rtl;
                dzVar.I = webPage;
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
                                    dzVar.J = (TL_iv.pageBlockChannel) pageBlock2;
                                }
                            }
                        }
                    } else if (i3 == 1 && dzVar.J != null) {
                        i3++;
                    }
                    dzVar.F(dzVar, pageBlock, 0, 0, i3 == size + (-1) ? i3 : 0);
                    i3++;
                }
                dzVar.f();
                if (this.h0.size() == 1 || i == -1) {
                    SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("articles", 0);
                    String str = "article" + webPage.id;
                    int i4 = sharedPreferences.getInt(str, -1);
                    boolean z2 = sharedPreferences.getBoolean(str.concat("r"), true);
                    Point point2 = cn.q;
                    int i5 = z2 == (point2.x <= point2.y ? 0 : 1) ? sharedPreferences.getInt(str.concat("o"), 0) - this.y0[z ? 1 : 0].b.getPaddingTop() : cn.M(10.0f);
                    if (i4 != -1) {
                        this.y0[z ? 1 : 0].d.g1(i4, i5);
                    }
                } else {
                    di6 di6Var = this.y0[z ? 1 : 0].d;
                    sy syVar2 = this.O;
                    di6Var.g1(syVar2 == null ? 0 : 1, syVar2 != null ? cn.M(32.0f) : 0);
                }
            } else if (obj instanceof yx) {
                this.y0[z ? 1 : 0].setType(1);
                this.y0[z ? 1 : 0].f();
                this.y0[z ? 1 : 0].setWeb((yx) obj);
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
        yx yxVar = new yx();
        yxVar.x = str;
        this.h0.add(yxVar);
        this.l0.h(false);
        c0(i, yxVar, false);
    }

    public final void d0() {
        m[] mVarArr;
        m mVar;
        if (this.l0 == null || (mVar = (mVarArr = this.y0)[0]) == null || mVarArr[1] == null) {
            return;
        }
        float translationX = mVar.getVisibility() != 0 ? 0.0f : 1.0f - (this.y0[0].getTranslationX() / this.y0[0].getWidth());
        float f = 1.0f - translationX;
        vv vvVar = this.l0;
        vvVar.d[0] = this.y0[0].getProgress();
        vvVar.invalidate();
        vv vvVar2 = this.l0;
        vvVar2.d[1] = this.y0[1].getProgress();
        vvVar2.invalidate();
        this.l0.setTransitionProgress(f);
        vv vvVar3 = this.l0;
        if (!vvVar3.d0 && !vvVar3.a0) {
            ArticleViewer$WindowView articleViewer$WindowView = this.j0;
            if (articleViewer$WindowView.e || articleViewer$WindowView.f) {
                boolean G = G();
                ArrayList arrayList = this.h0;
                if (G || arrayList.size() > 1) {
                    float V1 = cn.V1((this.y0[0].s || arrayList.size() > 1) ? 1.0f : 0.0f, (this.y0[1].s || arrayList.size() > 2) ? 1.0f : 0.0f, f);
                    this.l0.Q.c(false, 1.0f - V1);
                    this.l0.T.a();
                    this.l0.setBackButtonCached(V1 > 0.5f);
                } else {
                    this.l0.T.a();
                    this.l0.setBackButtonCached(false);
                }
                this.l0.setHasForward(this.y0[0].w);
                this.l0.setIsLocal(this.y0[0].c());
                this.l0.setIsLoaded(this.y0[0].getWebView() != null && this.y0[0].getWebView().b);
            }
        }
        vv vvVar4 = this.l0;
        int actionBarColor = this.y0[0].getActionBarColor();
        ArticleViewer$WindowView articleViewer$WindowView2 = this.j0;
        vvVar4.b(0, this.e1.a(actionBarColor, articleViewer$WindowView2.e || articleViewer$WindowView2.f));
        vv vvVar5 = this.l0;
        int actionBarColor2 = this.y0[1].getActionBarColor();
        ArticleViewer$WindowView articleViewer$WindowView3 = this.j0;
        vvVar5.b(1, this.f1.a(actionBarColor2, articleViewer$WindowView3.e || articleViewer$WindowView3.f));
        this.l0.d(or2.f(f, this.y0[0].getActionBarColor(), this.y0[1].getActionBarColor()), false);
        vv vvVar6 = this.l0;
        m[] mVarArr2 = this.y0;
        vvVar6.setMenuType((translationX > 0.5f ? mVarArr2[0] : mVarArr2[1]).a);
        sy syVar = this.O;
        if (syVar != null) {
            syVar.c.invalidate();
            return;
        }
        ArticleViewer$WindowView articleViewer$WindowView4 = this.j0;
        if (articleViewer$WindowView4 != null) {
            articleViewer$WindowView4.invalidate();
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        aw awVar;
        fi7 messageObject;
        if (i == j38.j2) {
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
                    if (childAt instanceof aw) {
                        ((aw) childAt).a(true);
                    }
                }
                i3++;
            }
        } else if (i == j38.h2 || i == j38.i2) {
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
                    if (childAt2 instanceof aw) {
                        aw awVar2 = (aw) childAt2;
                        if (awVar2.getMessageObject() != null) {
                            awVar2.a(true);
                        }
                    }
                }
                i5++;
            }
        } else if (i == j38.g2) {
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
                        if ((childAt3 instanceof aw) && (messageObject = (awVar = (aw) childAt3).getMessageObject()) != null && messageObject.i1() == num.intValue()) {
                            fi7 fi7Var = MediaController.x().y0;
                            if (fi7Var != null) {
                                messageObject.b0 = fi7Var.b0;
                                messageObject.i0 = fi7Var.i0;
                                messageObject.j0 = fi7Var.j0;
                                awVar.b();
                            }
                        } else {
                            i8++;
                        }
                    }
                }
                i7++;
            }
        } else {
            if (i != j38.r4 || this.y0 == null) {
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
                    if (childAt4 instanceof tx) {
                        ((tx) childAt4).e.invalidate();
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
        kp kpVar = this.x0;
        if (size == 0) {
            kpVar.setText(xo6.M0(2131747733, null));
        } else if (size == 1) {
            kpVar.setText(xo6.M0(2131747389, null));
        } else {
            kpVar.setText(String.format(xo6.J0(size, "CountOfResults"), Integer.valueOf(i + 1), Integer.valueOf(size)));
        }
    }

    public final void g0(boolean z) {
        boolean z2 = false;
        this.l0.g(0, this.y0[0].getTitle(), z);
        this.l0.f(0, this.y0[0].getSubtitle());
        this.l0.e(0, this.y0[0].e() && this.y0[0].getWebView() != null && this.y0[0].getWebView().I);
        this.l0.g(1, this.y0[1].getTitle(), z);
        this.l0.f(1, this.y0[1].getSubtitle());
        vv vvVar = this.l0;
        if (this.y0[1].e() && this.y0[1].getWebView() != null && this.y0[1].getWebView().I) {
            z2 = true;
        }
        vvVar.e(1, z2);
    }

    public final void h() {
        this.O0 = false;
        zx zxVar = this.P0;
        if (zxVar != null) {
            this.j0.removeCallbacks(zxVar);
            this.P0 = null;
        }
        zx zxVar2 = this.Q0;
        if (zxVar2 != null) {
            this.j0.removeCallbacks(zxVar2);
            this.Q0 = null;
        }
    }

    public final void j(ev evVar) {
        if (this.N0 == cn.M(56.0f)) {
            if (evVar != null) {
                evVar.run();
                return;
            }
            return;
        }
        ValueAnimator duration = ValueAnimator.ofObject(new IntEvaluator(), Integer.valueOf(this.N0), Integer.valueOf(cn.M(56.0f))).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new hv(this, (byte) 0));
        duration.addListener(new g0(evVar, (byte) 13));
        if (evVar != null) {
            duration.setDuration(duration.getDuration() / 2);
        }
        duration.start();
    }

    public final void k() {
        wx wxVar;
        hy hyVar = this.y0[0].b;
        if (hyVar == null || !this.a0) {
            return;
        }
        float measuredHeight = hyVar.getMeasuredHeight() / 2.0f;
        float f = 0.0f;
        wx wxVar2 = null;
        for (int i = 0; i < hyVar.getChildCount(); i++) {
            View childAt = hyVar.getChildAt(i);
            if (childAt instanceof wx) {
                float measuredHeight2 = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop();
                if (wxVar2 == null || Math.abs(measuredHeight - measuredHeight2) < Math.abs(measuredHeight - f)) {
                    wxVar2 = (wx) childAt;
                    f = measuredHeight2;
                }
            }
        }
        boolean z = PhotoViewer.r0().f;
        if (z || ((wxVar = this.y) != null && wxVar != wxVar2 && this.x != null)) {
            VideoPlayerHolderBase videoPlayerHolderBase = this.x;
            if (videoPlayerHolderBase != null) {
                wx wxVar3 = this.y;
                long j = wxVar3.P.video_id;
                xx a = xx.a(videoPlayerHolderBase, wxVar3);
                wxVar3.c(a);
                this.H.k(j, a);
                wx wxVar4 = this.y;
                xx xxVar = wxVar4.Q;
                if (xxVar != null) {
                    Bitmap bitmap = xxVar.b;
                    if (bitmap != null) {
                        wxVar4.e.e0(bitmap);
                    }
                    this.y.e(false);
                }
                this.x.release(null);
            }
            this.x = null;
            this.y = null;
        }
        if (z || wxVar2 == null) {
            return;
        }
        int i2 = wx.c0;
        iv5 iv5Var = wxVar2.a;
        if (wxVar2.S != null && iv5Var.x == null) {
            iv5Var.x = new vx(wxVar2).with(wxVar2.n);
            TLRPC.Document document = wxVar2.S;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                if (document.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i3);
                    wxVar2.h.a(tL_documentAttributeVideo.w / tL_documentAttributeVideo.h, 0);
                }
            }
            TLRPC.WebPage webPage = wxVar2.b.I;
            Uri d = webPage != null ? bm4.d(((o) iv5Var).b0, webPage, document) : null;
            if (d != null) {
                VideoPlayerHolderBase videoPlayerHolderBase2 = iv5Var.x;
                xx xxVar2 = wxVar2.Q;
                videoPlayerHolderBase2.seekTo(xxVar2 == null ? 0L : xxVar2.a);
                iv5Var.x.preparePlayer(d, true, 1.0f);
                iv5Var.x.play();
            }
        }
        this.y = wxVar2;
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
        sy syVar = this.O;
        if (syVar != null) {
            syVar.a(false);
            return;
        }
        if (this.T.getVisibility() == 0) {
            if (this.S != null) {
                this.T.setVisibility(4);
                this.W.onCustomViewHidden();
                this.T.removeView(this.S);
                this.S = null;
            } else {
                kmd kmdVar = this.J0;
                if (kmdVar != null && kmdVar.a0) {
                    kmdVar.a0 = false;
                    kmdVar.m();
                    kmdVar.l(false);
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
        vv vvVar = this.l0;
        if (vvVar.a0) {
            vvVar.h(false);
            return;
        }
        if (vvVar.d0) {
            vvVar.k(false);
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
                Object n = rl4.n(1, arrayList);
                if (n instanceof yx) {
                    ((yx) n).a();
                }
                if (n instanceof TLRPC.WebPage) {
                    sld.o((TLRPC.WebPage) n);
                }
                c0(-1, arrayList.get(arrayList.size() - 1), false);
                return;
            }
        }
        j38.f(this.b0).n(this, j38.g2);
        j38.f(this.b0).n(this, j38.h2);
        j38.f(this.b0).n(this, j38.i2);
        j38.f(this.b0).n(this, j38.j2);
        j38.f(this.b0).n(this, j38.r4);
        jf6 jf6Var = this.Z0;
        if (jf6Var != null) {
            jf6Var.a();
            this.Z0 = null;
        }
        this.Q = null;
        try {
            i01 i01Var = this.o0;
            if (i01Var != null) {
                i01Var.dismiss();
                this.o0 = null;
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ArticleViewer$WindowView articleViewer$WindowView = this.j0;
        Property property = View.ALPHA;
        animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, (Property<ArticleViewer$WindowView, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.k0, (Property<a, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.j0, (Property<ArticleViewer$WindowView, Float>) View.TRANSLATION_X, 0.0f, cn.M(56.0f)));
        this.d0 = (byte) 2;
        this.e0 = new zu(this, (byte) 6);
        animatorSet.setDuration(150L);
        animatorSet.setInterpolator(this.g0);
        animatorSet.addListener(new g0(this, (byte) 14));
        this.f0 = System.currentTimeMillis();
        this.k0.setLayerType(2, null);
        animatorSet.start();
        while (true) {
            mv6 mv6Var = this.H;
            if (i >= mv6Var.m()) {
                mv6Var.b();
                return;
            }
            xx xxVar = (xx) mv6Var.n(i);
            Bitmap bitmap = xxVar.b;
            if (bitmap != null) {
                bitmap.recycle();
                xxVar.b = null;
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
            if (obj instanceof yx) {
                m mVar = this.y0[0];
                if (mVar != null && mVar.O == obj) {
                    ((yx) obj).c(mVar);
                }
                m mVar2 = this.y0[1];
                if (mVar2 != null && mVar2.O == obj) {
                    ((yx) obj).c(mVar2);
                }
                ((yx) obj).a();
            } else if (obj instanceof TLRPC.WebPage) {
                sld.o((TLRPC.WebPage) obj);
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
                tk4.g(e, true);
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
            tk4.g(e2, true);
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
        this.W0 = new rp(new int[]{j38.r, j38.s});
        this.X0 = new me[2];
        this.b1 = -1;
        zu zuVar = new zu(this, (byte) 1);
        m93 m93Var = m93.h;
        this.e1 = new gn(zuVar, 320L, m93Var);
        this.f1 = new gn(new zu(this, (byte) 4), 320L, m93Var);
        this.N = false;
        this.O = null;
    }
}
