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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class o extends jo5 implements nu7 {
    public static Paint A1;
    public static Paint B1;
    public static Paint D1;
    public static TextPaint i1;
    public static TextPaint j1;
    public static TextPaint k1;
    public static TextPaint l1;
    public static TextPaint m1;
    public static TextPaint n1;
    public static TextPaint o1;
    public static TextPaint p1;
    public static Paint q1;
    public static Paint r1;
    public static Paint s1;
    public static Paint t1;
    public static Paint u1;
    public static Paint v1;
    public static Paint w1;
    public static Paint x1;
    public static Paint y1;
    public static Paint z1;
    public boolean A0;
    public final Paint B0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout C0;
    public TextView D0;
    public Rect E0;
    public g7d F0;
    public g7d G0;
    public int H0;
    public int I0;
    public int J0;
    public final boolean K;
    public int K0;
    public final ox L;
    public boolean L0;
    public Activity M;
    public ww M0;
    public org.telegram.ui.ActionBar.e N;
    public ww N0;
    public final ArrayList O;
    public ru O0;
    public View P;
    public int P0;
    public FrameLayout Q;
    public lub Q0;
    public TextureView R;
    public lub R0;
    public fy S;
    public ul8 S0;
    public WebChromeClient.CustomViewCallback T;
    public final po T0;
    public WindowInsets U;
    public final jd[] U0;
    public boolean V;
    public boolean V0;
    public boolean W;
    public v76 W0;
    public boolean X;
    public pk7 X0;
    public int Y;
    public int Y0;
    public int Z;
    public ValueAnimator Z0;
    public byte a0;
    public float a1;
    public Runnable b0;
    public final em b1;
    public long c0;
    public final em c1;
    public final DecelerateInterpolator d0;
    public final ArrayList e0;
    public WindowManager.LayoutParams f0;
    public ArticleViewer$WindowView g0;
    public a h0;
    public su i0;
    public hb j0;
    public wt k0;
    public vy0 l0;
    public Paint m0;
    public Drawable n0;
    public Paint o0;
    public boolean p0;
    public float q0;
    public b6 r0;
    public ImageView s0;
    public ImageView t0;
    public io u0;
    public m[] v0;
    public AnimatorSet w0;
    public final Paint x0;
    public final Paint y0;
    public final Paint z0;
    public static final HashSet d1 = new HashSet();
    public static volatile o e1 = null;
    public static final b f1 = new b("innerTranslationX", (byte) 0);
    public static final TextPaint g1 = new TextPaint(1);
    public static final jx h1 = new jx();
    public static final WeakHashMap C1 = new WeakHashMap();

    public o(org.telegram.ui.ActionBar.e eVar) {
        this.O = new ArrayList();
        this.Z = 1;
        this.d0 = new DecelerateInterpolator(1.5f);
        this.e0 = new ArrayList();
        this.x0 = new Paint();
        this.y0 = new Paint();
        this.z0 = new Paint();
        this.B0 = new Paint();
        this.L0 = false;
        this.M0 = null;
        this.N0 = null;
        this.T0 = new po(new int[]{ru7.r, ru7.s});
        this.U0 = new jd[2];
        this.Y0 = -1;
        wt wtVar = new wt(this, (byte) 1);
        r63 r63Var = r63.h;
        this.b1 = new em(wtVar, 320L, r63Var);
        this.c1 = new em(new wt(this, (byte) 4), 320L, r63Var);
        this.K = true;
        this.L = new ox(this, eVar);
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
    public static TextPaint B(jo5 jo5Var, TL_iv.RichText richText, TL_iv.RichText richText2, TL_iv.PageBlock pageBlock) {
        int i;
        int i2;
        int x0;
        SparseArray sparseArray;
        int M;
        int x02;
        int M2;
        int M3;
        int M4;
        int M5;
        int i3;
        int M6;
        int i4;
        int M7;
        int A = A(richText2);
        int M8 = am.M(14.0f);
        ((o) jo5Var).getClass();
        jx jxVar = h1;
        jxVar.getClass();
        SparseArray sparseArray2 = jxVar.x;
        SparseArray sparseArray3 = jxVar.w;
        SparseArray sparseArray4 = jxVar.t;
        SparseArray sparseArray5 = jxVar.c;
        SparseArray sparseArray6 = jxVar.b;
        int M9 = am.M(uma.U0 - 16);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            TL_iv.RichText richText3 = ((TL_iv.pageBlockPhoto) pageBlock).caption.text;
            if (richText3 == richText2 || richText3 == richText) {
                M7 = am.M(14.0f);
                sparseArray5 = sparseArray6;
            } else {
                M7 = am.M(12.0f);
            }
            M8 = M7;
            x0 = jwb.x0(null, jwb.y6, false);
        } else if (pageBlock instanceof TL_iv.pageBlockMap) {
            TL_iv.RichText richText4 = ((TL_iv.pageBlockMap) pageBlock).caption.text;
            if (richText4 == richText2 || richText4 == richText) {
                M6 = am.M(14.0f);
                sparseArray5 = sparseArray6;
            } else {
                M6 = am.M(12.0f);
            }
            M8 = M6;
            x0 = jwb.x0(null, jwb.y6, false);
        } else {
            if (pageBlock instanceof TL_iv.pageBlockTitle) {
                sparseArray = jxVar.d;
                M8 = am.M(23.0f);
                i2 = jwb.x0(null, jwb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockKicker) {
                sparseArray = jxVar.e;
                M8 = am.M(14.0f);
                i2 = jwb.x0(null, jwb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
                sparseArray = jxVar.o;
                M8 = am.M(14.0f);
                i2 = jwb.x0(null, jwb.y6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockFooter) {
                sparseArray = jxVar.p;
                M8 = am.M(14.0f);
                i2 = jwb.x0(null, jwb.y6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockSubtitle) {
                sparseArray = jxVar.g;
                M8 = am.M(20.0f);
                i2 = jwb.x0(null, jwb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                sparseArray = jxVar.f;
                M8 = am.M(20.0f);
                i2 = jwb.x0(null, jwb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                sparseArray = jxVar.h;
                M8 = am.M(17.0f);
                i2 = jwb.x0(null, jwb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                sparseArray = jxVar.i;
                M8 = am.M(18.0f);
                i2 = jwb.x0(null, jwb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                sparseArray = jxVar.j;
                M8 = am.M(16.0f);
                i2 = jwb.x0(null, jwb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                sparseArray = jxVar.k;
                M8 = am.M(15.0f);
                i2 = jwb.x0(null, jwb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                sparseArray = jxVar.l;
                M8 = am.M(14.0f);
                i2 = jwb.x0(null, jwb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                sparseArray = jxVar.m;
                M8 = am.M(13.0f);
                i2 = jwb.x0(null, jwb.G6, false);
            } else {
                if (!(pageBlock instanceof TL_iv.pageBlockHeading6)) {
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                        if (pageblockblockquote.text == richText) {
                            M8 = am.M(15.0f);
                            i3 = jwb.x0(null, jwb.G6, false);
                        } else if (pageblockblockquote.caption == richText) {
                            M8 = am.M(14.0f);
                            i3 = jwb.x0(null, jwb.y6, false);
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
                            M8 = am.M(15.0f);
                            i3 = jwb.x0(null, jwb.G6, false);
                        } else if (pageblockpullquote.caption == richText) {
                            M8 = am.M(14.0f);
                            i3 = jwb.x0(null, jwb.y6, false);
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
                            i5 = yq6.o(pageblockpreformatted.text).length();
                            pageblockpreformatted.codeLength = i5;
                        }
                        int i6 = i5 > 500 ? 3 : i5 > 220 ? 2 : i5 > 80 ? 1 : 0;
                        SparseArray sparseArray7 = jxVar.s;
                        M8 = am.M(14 - i6);
                        A |= 4;
                        i = i6 << 16;
                        sparseArray5 = sparseArray7;
                        i2 = jwb.x0(null, jwb.G6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        sparseArray = jxVar.q;
                        M8 = am.M(16.0f);
                        i2 = jwb.x0(null, jwb.G6, false);
                    } else if (I(pageBlock)) {
                        sparseArray = jxVar.r;
                        M8 = am.M(16.0f);
                        i2 = jwb.x0(null, jwb.G6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockEmbed) {
                        TL_iv.RichText richText5 = ((TL_iv.pageBlockEmbed) pageBlock).caption.text;
                        if (richText5 == richText2 || richText5 == richText) {
                            M5 = am.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M5 = am.M(12.0f);
                        }
                        M8 = M5;
                        x0 = jwb.x0(null, jwb.y6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.RichText richText6 = ((TL_iv.pageBlockSlideshow) pageBlock).caption.text;
                        if (richText6 == richText2 || richText6 == richText) {
                            M4 = am.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M4 = am.M(12.0f);
                        }
                        M8 = M4;
                        x0 = jwb.x0(null, jwb.y6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                        TL_iv.RichText richText7 = ((TL_iv.pageBlockCollage) pageBlock).caption.text;
                        if (richText7 == richText2 || richText7 == richText) {
                            M3 = am.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M3 = am.M(12.0f);
                        }
                        M8 = M3;
                        x0 = jwb.x0(null, jwb.y6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockEmbedPost) {
                        TL_iv.PageCaption pageCaption = ((TL_iv.pageBlockEmbedPost) pageBlock).caption;
                        if (richText2 == pageCaption.text) {
                            M8 = am.M(14.0f);
                            x0 = jwb.x0(null, jwb.y6, false);
                            sparseArray5 = sparseArray6;
                        } else if (richText2 == pageCaption.credit) {
                            M8 = am.M(12.0f);
                            x0 = jwb.x0(null, jwb.y6, false);
                        } else if (richText2 != null) {
                            sparseArray5 = jxVar.u;
                            M8 = am.M(14.0f);
                            x0 = jwb.x0(null, jwb.G6, false);
                        } else {
                            x0 = -65536;
                            sparseArray5 = null;
                        }
                    } else {
                        if (pageBlock instanceof TL_iv.pageBlockVideo) {
                            if (richText2 == ((TL_iv.pageBlockVideo) pageBlock).caption.text) {
                                M2 = am.M(14.0f);
                                sparseArray2 = sparseArray3;
                            } else {
                                M2 = am.M(12.0f);
                            }
                            M8 = M2;
                            x02 = jwb.x0(null, jwb.G6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                            if (richText2 == ((TL_iv.pageBlockAudio) pageBlock).caption.text) {
                                M = am.M(14.0f);
                                sparseArray2 = sparseArray3;
                            } else {
                                M = am.M(12.0f);
                            }
                            M8 = M;
                            x02 = jwb.x0(null, jwb.G6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
                            sparseArray = jxVar.y;
                            M8 = am.M(15.0f);
                            i2 = jwb.x0(null, jwb.y6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                            sparseArray = jxVar.z;
                            M8 = am.M(15.0f);
                            i2 = jwb.x0(null, jwb.G6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                            sparseArray5 = jxVar.A;
                            M8 = am.M(15.0f);
                            x0 = jwb.x0(null, jwb.G6, false);
                        } else {
                            i = 0;
                            i2 = -65536;
                            sparseArray5 = null;
                        }
                        i2 = x02;
                        sparseArray5 = sparseArray2;
                        i = 0;
                    }
                    i4 = A & 256;
                    if (i4 == 0 || (A & 128) != 0) {
                        M8 -= am.M(4.0f);
                    }
                    if (sparseArray5 == null) {
                        if (jxVar.a == null) {
                            TextPaint textPaint = new TextPaint(1);
                            jxVar.a = textPaint;
                            textPaint.setColor(-65536);
                        }
                        jxVar.a.setTextSize(am.M(14.0f));
                        return jxVar.a;
                    }
                    int i7 = i | A;
                    TextPaint textPaint2 = (TextPaint) sparseArray5.get(i7);
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint(1);
                        if ((A & 4) != 0) {
                            textPaint2.setTypeface(am.q1("fonts/rmono.ttf"));
                        } else if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
                            textPaint2.setTypeface(am.o());
                        } else if (jo5Var.a == 1 || (pageBlock instanceof TL_iv.pageBlockTitle) || (pageBlock instanceof TL_iv.pageBlockKicker) || (pageBlock instanceof TL_iv.pageBlockHeader) || (pageBlock instanceof TL_iv.pageBlockSubtitle) || (pageBlock instanceof TL_iv.pageBlockSubheader) || H(pageBlock)) {
                            if ((pageBlock instanceof TL_iv.pageBlockTitle) || (pageBlock instanceof TL_iv.pageBlockHeader) || (pageBlock instanceof TL_iv.pageBlockSubtitle) || (pageBlock instanceof TL_iv.pageBlockSubheader) || H(pageBlock)) {
                                textPaint2.setTypeface(am.q1("fonts/mw_bold.ttf"));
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
                                textPaint2.setTypeface(am.q1("fonts/rmediumitalic.ttf"));
                            } else {
                                textPaint2.setTypeface(am.q1("fonts/rmedium.ttf"));
                            }
                        } else if ((A & 2) != 0) {
                            textPaint2.setTypeface(am.q1("fonts/ritalic.ttf"));
                        }
                        if ((A & 32) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags() | 16);
                        }
                        if ((A & 16) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags() | 8);
                        }
                        if ((A & 8) != 0 || (A & 512) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags());
                            i2 = jwb.x0(null, jwb.J6, false);
                        }
                        if (i4 != 0) {
                            textPaint2.baselineShift -= am.M(6.0f);
                        } else if ((A & 128) != 0) {
                            textPaint2.baselineShift = am.M(2.0f) + textPaint2.baselineShift;
                        }
                        textPaint2.setColor(i2);
                        sparseArray5.put(i7, textPaint2);
                    }
                    textPaint2.setTextSize(M8 + M9);
                    return textPaint2;
                }
                sparseArray = jxVar.n;
                M8 = am.M(12.0f);
                i2 = jwb.x0(null, jwb.G6, false);
            }
            sparseArray5 = sparseArray;
            i = 0;
            i4 = A & 256;
            if (i4 == 0) {
            }
            M8 -= am.M(4.0f);
            if (sparseArray5 == null) {
            }
        }
        i2 = x0;
        i = 0;
        i4 = A & 256;
        if (i4 == 0) {
        }
        M8 -= am.M(4.0f);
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
        return e1 != null;
    }

    public static boolean H(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6);
    }

    public static boolean I(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof rx) || (pageBlock instanceof tx);
    }

    public static /* synthetic */ WindowInsets J(WindowInsets windowInsets) {
        return Build.VERSION.SDK_INT >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets();
    }

    public static boolean M(px pxVar) {
        boolean z;
        TL_iv.PageBlock w = w(pxVar.a);
        if (w instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                return true;
            }
        } else if (w instanceof px) {
            px pxVar2 = (px) w;
            TL_iv.PageBlock w2 = w(pxVar2.b);
            if (w2 instanceof TL_iv.pageBlockDetails) {
                TL_iv.pageBlockDetails pageblockdetails2 = (TL_iv.pageBlockDetails) w2;
                if (!pageblockdetails2.open) {
                    pageblockdetails2.open = true;
                    z = true;
                    if (!M(pxVar2) || z) {
                        return true;
                    }
                }
            }
            z = false;
            if (!M(pxVar2)) {
            }
            return true;
        }
        return false;
    }

    public static void R(jo5 jo5Var) {
        if (jo5Var.b == null && jo5Var.f == null) {
            return;
        }
        View view = jo5Var.f;
        jo5Var.c.e(true);
        jo5Var.b = null;
        jo5Var.d = null;
        jo5Var.f = null;
        if (view != null) {
            view.invalidate();
        }
    }

    public static void c(String str, int i, FrameLayout frameLayout, ox oxVar, ewb ewbVar) {
        String r = zw0.r(str);
        long e = djc.h(i).e();
        ifa.B(i).q0(gfa.a(e, r));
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
        ru7.f(i).k(ru7.J1, new ca7(i, tL_message, false, false));
        new m41(frameLayout, ewbVar).Q(R.raw.saved_messages, 36, am.Q2(jh6.M0(2131742417, null), -1, 0, new gu((Object) oxVar, e, (byte) 0), null)).k(true);
    }

    public static void e0(jo5 jo5Var) {
        TextPaint textPaint = o1;
        if (textPaint != null) {
            textPaint.setColor(jwb.x0(null, jwb.G6, false));
        }
        TextPaint textPaint2 = p1;
        if (textPaint2 != null) {
            textPaint2.setColor(jwb.x0(null, jwb.G6, false));
        }
        TextPaint textPaint3 = i1;
        if (textPaint3 != null) {
            textPaint3.setColor(jwb.x0(null, jwb.G6, false));
        }
        TextPaint textPaint4 = k1;
        if (textPaint4 != null) {
            textPaint4.setColor(jwb.x0(null, jwb.G6, false));
        }
        TextPaint textPaint5 = l1;
        if (textPaint5 != null) {
            textPaint5.setColor(-1);
        }
        TextPaint textPaint6 = m1;
        if (textPaint6 != null) {
            textPaint6.setColor(jwb.x0(null, jwb.G6, false));
        }
        TextPaint textPaint7 = n1;
        if (textPaint7 != null) {
            textPaint7.setColor(jwb.x0(null, jwb.y6, false));
        }
        TextPaint textPaint8 = j1;
        if (textPaint8 != null) {
            textPaint8.setColor(jwb.x0(null, jwb.y6, false));
        }
        o(jo5Var, true);
        jx jxVar = h1;
        jx.a(jo5Var, jxVar.d);
        jx.a(jo5Var, jxVar.e);
        jx.a(jo5Var, jxVar.g);
        jx.a(jo5Var, jxVar.f);
        jx.a(jo5Var, jxVar.h);
        jx.a(jo5Var, jxVar.i);
        jx.a(jo5Var, jxVar.j);
        jx.a(jo5Var, jxVar.k);
        jx.a(jo5Var, jxVar.l);
        jx.a(jo5Var, jxVar.m);
        jx.a(jo5Var, jxVar.n);
        jx.a(jo5Var, jxVar.t);
        jx.a(jo5Var, jxVar.s);
        jx.a(jo5Var, jxVar.q);
        jx.a(jo5Var, jxVar.r);
        jx.a(jo5Var, jxVar.u);
        jx.a(jo5Var, jxVar.w);
        jx.a(jo5Var, jxVar.x);
        jx.a(jo5Var, jxVar.b);
        jx.a(jo5Var, jxVar.c);
        jx.a(jo5Var, jxVar.o);
        jx.a(jo5Var, jxVar.p);
        jx.a(jo5Var, jxVar.v);
        jx.a(jo5Var, jxVar.y);
        jx.a(jo5Var, jxVar.z);
        jx.a(jo5Var, jxVar.A);
    }

    public static SpannableStringBuilder f(int i, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
        }
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) jh6.M0(i, null));
        return spannableStringBuilder;
    }

    public static CharSequence g(jo5 jo5Var, zx zxVar, xw xwVar) {
        StaticLayout staticLayout;
        if (xwVar == null || (staticLayout = xwVar.d) == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = xwVar.E;
        if (spannableStringBuilder != null) {
            return spannableStringBuilder;
        }
        CharSequence text = staticLayout.getText();
        if (!(text instanceof Spannable)) {
            return text;
        }
        Spannable spannable = (Spannable) text;
        ytb[] ytbVarArr = (ytb[]) spannable.getSpans(0, spannable.length(), ytb.class);
        CharSequence charSequence = text;
        if (ytbVarArr != null) {
            charSequence = text;
            if (ytbVarArr.length != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannable);
                for (ytb ytbVar : ytbVarArr) {
                    int spanStart = spannableStringBuilder2.getSpanStart(ytbVar);
                    int spanEnd = spannableStringBuilder2.getSpanEnd(ytbVar);
                    if (spanStart >= 0 && spanEnd > spanStart) {
                        spannableStringBuilder2.setSpan(new nl(jo5Var, zxVar, ytbVar, (byte) 1), spanStart, spanEnd, 33);
                    }
                }
                xwVar.E = spannableStringBuilder2;
                charSequence = spannableStringBuilder2;
            }
        }
        return charSequence;
    }

    public static TL_iv.PageBlock h0(TL_iv.PageBlock pageBlock, px pxVar) {
        if (pageBlock instanceof rx) {
            rx rxVar = (rx) pageBlock;
            rx rxVar2 = new rx();
            rxVar2.a = rxVar.a;
            rxVar2.b = rxVar.b;
            rxVar2.c = rxVar.c;
            rxVar2.d = h0(rxVar.d, pxVar);
            return rxVar2;
        }
        if (!(pageBlock instanceof tx)) {
            return pxVar;
        }
        tx txVar = (tx) pageBlock;
        tx txVar2 = new tx();
        txVar2.a = txVar.a;
        txVar2.b = txVar.b;
        txVar2.c = txVar.c;
        txVar2.d = h0(txVar.d, pxVar);
        return txVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0248, code lost:
    
        if (r0.isShowing() == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017a, code lost:
    
        r17 = new android.graphics.Path();
        r0 = r29.J;
        r5 = r0.size();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0186, code lost:
    
        if (r7 >= r5) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0188, code lost:
    
        r8 = r0.get(r7);
        r7 = r7 + 1;
        r8 = ((qxa) r8).getBounds();
        r17.addRect(r8.left, r8.top, r8.right, r8.bottom, android.graphics.Path.Direction.CW);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01b2, code lost:
    
        r17.computeBounds(new android.graphics.RectF(), false);
        r0 = (float) java.lang.Math.sqrt((r0.height() * r0.height()) + (r0.width() * r0.width()));
        ((qxa) r29.J.get(0)).q = new iu(r28, r29);
        r3 = r29.J;
        r5 = r3.size();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ed, code lost:
    
        if (r7 >= r5) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01ef, code lost:
    
        r8 = r3.get(r7);
        r7 = r7 + 1;
        ((qxa) r8).j(r6, r4, r0, false);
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
    public static boolean i(jo5 jo5Var, zx zxVar, MotionEvent motionEvent, View view, xw xwVar, int i, int i2) {
        lub lubVar;
        o oVar;
        Object obj;
        o oVar2;
        byte b;
        lub lubVar2;
        cvb[] cvbVarArr;
        boolean z = ((o) jo5Var).w0 == null;
        ec6 ec6Var = jo5Var.c;
        if (!z || view == null) {
            return false;
        }
        o oVar3 = (o) jo5Var;
        if (view.getTag() == null || view.getTag() != "bottomSheet" || (lubVar = oVar3.R0) == null) {
            lubVar = oVar3.Q0;
        }
        if (lubVar != null && !lubVar.e0(view)) {
            return false;
        }
        jo5Var.f = view;
        if (xwVar != null) {
            StaticLayout staticLayout = xwVar.d;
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
                    jo5Var.d = xwVar;
                    jo5Var.e = i2;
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
                                ytb[] ytbVarArr = (ytb[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ytb.class);
                                if (ytbVarArr == null || ytbVarArr.length <= 0) {
                                    oVar = oVar3;
                                    obj = "bottomSheet";
                                } else {
                                    ytb ytbVar = ytbVarArr[0];
                                    int spanStart = spannable.getSpanStart(ytbVar);
                                    oVar = oVar3;
                                    obj = "bottomSheet";
                                    int spanEnd = spannable.getSpanEnd(ytbVar);
                                    int i6 = 1;
                                    while (i6 < ytbVarArr.length) {
                                        try {
                                            ytb ytbVar2 = ytbVarArr[i6];
                                            ytb[] ytbVarArr2 = ytbVarArr;
                                            int spanStart2 = spannable.getSpanStart(ytbVar2);
                                            int i7 = i6;
                                            int spanEnd2 = spannable.getSpanEnd(ytbVar2);
                                            if (spanStart > spanStart2 || spanEnd2 > spanEnd) {
                                                spanStart = spanStart2;
                                                ytbVar = ytbVar2;
                                                spanEnd = spanEnd2;
                                            }
                                            i6 = i7 + 1;
                                            ytbVarArr = ytbVarArr2;
                                        } catch (Exception e) {
                                            e = e;
                                            lf4.g(e, true);
                                            if (motionEvent.getAction() == 0) {
                                            }
                                            b = 1;
                                            if (motionEvent.getAction() != 0) {
                                            }
                                            if (view instanceof kv) {
                                            }
                                        }
                                    }
                                    ic6 ic6Var = jo5Var.b;
                                    if (ic6Var != null) {
                                        if (ic6Var.i != ytbVar) {
                                            ec6Var.l(ic6Var, true);
                                        }
                                    }
                                    ic6 ic6Var2 = new ic6(ytbVar, null, f3, y, 0);
                                    jo5Var.b = ic6Var2;
                                    ic6Var2.d(jwb.x0(null, jwb.K6, false) & 872415231);
                                    ec6Var.a(jo5Var.b, jo5Var.d);
                                    try {
                                        xb6 b2 = jo5Var.b.b();
                                        b2.d(staticLayout, spanStart, 0.0f);
                                        TextPaint textPaint = ytbVar.a;
                                        int i8 = textPaint != null ? textPaint.baselineShift : 0;
                                        b2.o = i8 != 0 ? i8 + am.M(i8 > 0 ? 5.0f : -2.0f) : 0;
                                        staticLayout.getSelectionPath(spanStart, spanEnd, b2);
                                        view.invalidate();
                                    } catch (Exception e2) {
                                        lf4.g(e2, true);
                                    }
                                }
                                ArrayList arrayList = xwVar.J;
                                if (arrayList != null && !arrayList.isEmpty() && (cvbVarArr = (cvb[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, cvb.class)) != null) {
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= cvbVarArr.length) {
                                            break;
                                        }
                                        if (cvbVarArr[i9].b()) {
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
                    ic6 ic6Var3 = jo5Var.b;
                    if (ic6Var3 != null) {
                        jo5Var.a(zxVar, (ytb) ic6Var3.i);
                        R(jo5Var);
                    }
                } else if (motionEvent.getAction() == 3) {
                    o8 o8Var = jo5Var.I;
                    if (o8Var != null) {
                    }
                    R(jo5Var);
                }
            }
            if (motionEvent.getAction() == 0) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                oVar2 = oVar;
                if (!oVar2.L0) {
                    b = 1;
                    oVar2.L0 = true;
                    if (oVar2.N0 == null) {
                        oVar2.N0 = new ww(oVar2, b);
                    }
                    if (view.getTag() == null || view.getTag() != obj || (lubVar2 = oVar2.R0) == null) {
                        oVar2.Q0.j0(view, (int) x2, (int) y2);
                    } else {
                        lubVar2.j0(view, (int) x2, (int) y2);
                    }
                    oVar2.g0.postDelayed(oVar2.N0, ViewConfiguration.getTapTimeout());
                    if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                        oVar2.h();
                    }
                    if (view instanceof kv) {
                        if (jo5Var.d != null) {
                            return b;
                        }
                        return false;
                    }
                    if (jo5Var.b != null) {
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
            if (view instanceof kv) {
            }
        }
        oVar = oVar3;
        obj = "bottomSheet";
        if (motionEvent.getAction() == 0) {
        }
        b = 1;
        if (motionEvent.getAction() != 0) {
        }
        if (view instanceof kv) {
        }
    }

    public static xw m(jo5 jo5Var, View view, CharSequence charSequence, TL_iv.RichText richText, int i, int i2, TL_iv.PageBlock pageBlock, zx zxVar) {
        return n(jo5Var, view, charSequence, richText, i, i2, pageBlock, Layout.Alignment.ALIGN_NORMAL, 0, zxVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:51|(3:52|53|(3:57|(3:(2:61|62)(2:64|65)|63|58)|66))|68|(2:69|70)|(11:74|75|76|(5:79|(1:81)(1:91)|(3:(1:84)(1:88)|85|86)(2:89|90)|87|77)|92|93|94|95|(7:99|100|101|(5:104|(1:106)(1:116)|(3:(1:109)(1:113)|110|111)(2:114|115)|112|102)|117|118|119)|152|119)|157|94|95|(8:97|99|100|101|(1:102)|117|118|119)|152|119) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x039a A[Catch: Exception -> 0x03d0, TryCatch #0 {Exception -> 0x03d0, blocks: (B:101:0x0394, B:102:0x0397, B:104:0x039a, B:106:0x03af, B:110:0x03bc, B:112:0x03c4, B:118:0x03cc), top: B:100:0x0394 }] */
    /* JADX WARN: Type inference failed for: r10v13, types: [android.text.Spanned, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.graphics.Path, xb6] */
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
    /* JADX WARN: Type inference failed for: r9v11, types: [android.graphics.Path, xb6] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xw n(jo5 jo5Var, View view, CharSequence charSequence, TL_iv.RichText richText, int i, int i2, TL_iv.PageBlock pageBlock, Layout.Alignment alignment, int i3, zx zxVar) {
        jo5 jo5Var2;
        CharSequence z;
        TL_iv.RichText richText2;
        TL_iv.PageBlock pageBlock2;
        TextPaint B;
        ?? r4;
        int i4;
        CharSequence charSequence2;
        StaticLayout staticLayout;
        ?? r12;
        xb6 xb6Var;
        xb6 xb6Var2;
        View view2;
        TL_iv.RichText richText3;
        TL_iv.PageBlock pageBlock3;
        int i5;
        int i6;
        ?? r13;
        ?? r9;
        wtb[] wtbVarArr;
        int i7;
        cub[] cubVarArr;
        zx zxVar2;
        if (charSequence != null || (richText != null && !(richText instanceof TL_iv.textEmpty))) {
            int M = i < 0 ? am.M(10.0f) : i;
            if (charSequence != null) {
                jo5Var2 = jo5Var;
                richText2 = richText;
                z = charSequence;
                pageBlock2 = pageBlock;
            } else {
                jo5Var2 = jo5Var;
                z = z(jo5Var2, zxVar != null ? zxVar.F : null, view, richText, richText, pageBlock, M);
                richText2 = richText;
                pageBlock2 = pageBlock;
            }
            if (!TextUtils.isEmpty(z)) {
                int M2 = am.M(uma.U0 - 16);
                if ((pageBlock2 instanceof TL_iv.pageBlockEmbedPost) && richText2 == null) {
                    if (((TL_iv.pageBlockEmbedPost) pageBlock2).author == charSequence) {
                        if (i1 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            i1 = textPaint;
                            ((o) jo5Var2).getClass();
                            textPaint.setColor(jwb.x0(null, jwb.G6, false));
                        }
                        i1.setTextSize(am.M(15.0f) + M2);
                        B = i1;
                    } else {
                        if (j1 == null) {
                            TextPaint textPaint2 = new TextPaint(1);
                            j1 = textPaint2;
                            ((o) jo5Var2).getClass();
                            textPaint2.setColor(jwb.x0(null, jwb.y6, false));
                        }
                        j1.setTextSize(am.M(14.0f) + M2);
                        B = j1;
                    }
                } else if (pageBlock2 instanceof TL_iv.pageBlockChannel) {
                    if (k1 == null) {
                        TextPaint textPaint3 = new TextPaint(1);
                        k1 = textPaint3;
                        TextPaint i8 = gp9.i(textPaint3, 1);
                        l1 = i8;
                        i8.setTypeface(am.o());
                    }
                    TextPaint textPaint4 = k1;
                    ((o) jo5Var2).getClass();
                    textPaint4.setColor(jwb.x0(null, jwb.G6, false));
                    k1.setTextSize(am.M(15.0f));
                    l1.setColor(-1);
                    l1.setTextSize(am.M(15.0f));
                    B = (zxVar == null || zxVar.G == null) ? k1 : l1;
                } else if (pageBlock2 instanceof vx) {
                    vx vxVar = (vx) pageBlock2;
                    if (charSequence == vxVar.a.articles.get(vxVar.b).title) {
                        if (m1 == null) {
                            TextPaint textPaint5 = new TextPaint(1);
                            m1 = textPaint5;
                            textPaint5.setTypeface(am.o());
                        }
                        TextPaint textPaint6 = m1;
                        ((o) jo5Var2).getClass();
                        textPaint6.setColor(jwb.x0(null, jwb.G6, false));
                        m1.setTextSize(am.M(15.0f) + M2);
                        B = m1;
                    } else {
                        TextPaint textPaint7 = n1;
                        if (textPaint7 == null) {
                            textPaint7 = new TextPaint(1);
                            n1 = textPaint7;
                        }
                        ((o) jo5Var2).getClass();
                        textPaint7.setColor(jwb.x0(null, jwb.y6, false));
                        n1.setTextSize(am.M(14.0f) + M2);
                        B = n1;
                    }
                } else if (!I(pageBlock2) || charSequence == null) {
                    B = B(jo5Var2, richText2, richText2, pageBlock2);
                } else {
                    if (o1 == null) {
                        TextPaint textPaint8 = new TextPaint(1);
                        o1 = textPaint8;
                        ((o) jo5Var2).getClass();
                        textPaint8.setColor(jwb.x0(null, jwb.G6, false));
                    }
                    if (p1 == null) {
                        TextPaint textPaint9 = new TextPaint(1);
                        p1 = textPaint9;
                        ((o) jo5Var2).getClass();
                        textPaint9.setColor(jwb.x0(null, jwb.G6, false));
                    }
                    o1.setTextSize(am.M(19.0f) + M2);
                    p1.setTextSize(am.M(16.0f) + M2);
                    B = (!(pageBlock2 instanceof rx) || ((rx) pageBlock2).c.a.ordered) ? p1 : o1;
                }
                CharSequence m = ay3.m(z, B.getFontMetricsInt(), false, null, 2);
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
                        staticLayout = new StaticLayout(charSequence2, textPaint10, M, alignment, 1.0f, am.M(4.0f), false);
                    }
                    r12 = staticLayout;
                    m = charSequence2;
                } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                    i4 = 1;
                    TextPaint textPaint11 = B;
                    r4 = 0;
                    r12 = u8b.c(m, textPaint11, M, Layout.Alignment.ALIGN_CENTER, 0.0f, TextUtils.TruncateAt.END, M, i3, true);
                } else {
                    TextPaint textPaint12 = B;
                    r4 = 0;
                    i4 = 1;
                    r12 = u8b.c(m, textPaint12, M, alignment, am.M(4.0f), TextUtils.TruncateAt.END, M, i3, true);
                }
                if (r12 != 0) {
                    CharSequence text = r12.getText();
                    if (i2 >= 0 && !jo5Var2.F.isEmpty() && jo5Var2.G != null && (zxVar2 = ((o) jo5Var2).v0[r4].c) != null) {
                        String lowerCase = m.toString().toLowerCase();
                        int i9 = r4;
                        while (true) {
                            int indexOf = lowerCase.indexOf(jo5Var2.G, i9);
                            if (indexOf < 0) {
                                break;
                            }
                            int length = jo5Var2.G.length() + indexOf;
                            if (indexOf == 0 || am.L1(lowerCase.charAt(indexOf - 1))) {
                                zxVar2.E.put(jo5Var2.G + pageBlock2 + richText2 + indexOf, Integer.valueOf(r12.getLineTop(r12.getLineForOffset(indexOf)) + i2));
                            }
                            i9 = length;
                        }
                    }
                    boolean z2 = text instanceof Spanned;
                    if (z2) {
                        ?? r10 = (Spanned) text;
                        try {
                            pk[] pkVarArr = (pk[]) r10.getSpans(r4, r10.length(), pk.class);
                            int lineCount = r12.getLineCount();
                            if (pkVarArr != null && pkVarArr.length > 0) {
                                for (int i10 = r4; i10 < pkVarArr.length; i10++) {
                                    if (lineCount <= i4) {
                                        zxVar.n.put(pkVarArr[i10].a, Integer.valueOf(i2));
                                    } else {
                                        HashMap hashMap = zxVar.n;
                                        pk pkVar = pkVarArr[i10];
                                        hashMap.put(pkVar.a, Integer.valueOf(i2 + r12.getLineTop(r12.getLineForOffset(r10.getSpanStart(pkVar)))));
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                        try {
                            cubVarArr = (cub[]) r10.getSpans(r4, r10.length(), cub.class);
                        } catch (Exception unused2) {
                        }
                        if (cubVarArr != null && cubVarArr.length > 0) {
                            r13 = new xb6(i4);
                            try {
                                r13.n = r4;
                                for (int i11 = r4; i11 < cubVarArr.length; i11++) {
                                    int spanStart = r10.getSpanStart(cubVarArr[i11]);
                                    int spanEnd = r10.getSpanEnd(cubVarArr[i11]);
                                    r13.d(r12, spanStart, 0.0f);
                                    TextPaint textPaint13 = cubVarArr[i11].a;
                                    int i12 = textPaint13 != null ? textPaint13.baselineShift : r4;
                                    r13.o = i12 != 0 ? i12 + am.M(i12 > 0 ? 5.0f : -2.0f) : r4;
                                    r12.getSelectionPath(spanStart, spanEnd, r13);
                                }
                                r13.n = i4;
                            } catch (Exception unused3) {
                            }
                            wtbVarArr = (wtb[]) r10.getSpans(r4, r10.length(), wtb.class);
                            if (wtbVarArr != null && wtbVarArr.length > 0) {
                                r9 = new xb6(i4);
                                try {
                                    r9.n = r4;
                                    for (i7 = r4; i7 < wtbVarArr.length; i7++) {
                                        int spanStart2 = r10.getSpanStart(wtbVarArr[i7]);
                                        int spanEnd2 = r10.getSpanEnd(wtbVarArr[i7]);
                                        r9.d(r12, spanStart2, 0.0f);
                                        TextPaint textPaint14 = wtbVarArr[i7].a;
                                        int i13 = textPaint14 != null ? textPaint14.baselineShift : 0;
                                        r9.o = i13 != 0 ? i13 + am.M(i13 > 0 ? 5.0f : -2.0f) : 0;
                                        r12.getSelectionPath(spanStart2, spanEnd2, r9);
                                    }
                                    r9.n = i4;
                                } catch (Exception unused4) {
                                }
                                xb6Var = r9;
                                xb6Var2 = r13;
                            }
                            r9 = 0;
                            xb6Var = r9;
                            xb6Var2 = r13;
                        }
                        r13 = 0;
                        wtbVarArr = (wtb[]) r10.getSpans(r4, r10.length(), wtb.class);
                        if (wtbVarArr != null) {
                            r9 = new xb6(i4);
                            r9.n = r4;
                            while (i7 < wtbVarArr.length) {
                            }
                            r9.n = i4;
                            xb6Var = r9;
                            xb6Var2 = r13;
                        }
                        r9 = 0;
                        xb6Var = r9;
                        xb6Var2 = r13;
                    } else {
                        xb6Var = null;
                        xb6Var2 = null;
                    }
                    xw xwVar = new xw(jo5Var2);
                    xwVar.d = r12;
                    xwVar.e = xb6Var2;
                    xwVar.f = xb6Var;
                    xwVar.n = pageBlock2;
                    xwVar.r = richText2;
                    xwVar.K = new Stack();
                    xwVar.J = new ArrayList();
                    xwVar.L = new AtomicReference();
                    if (z2) {
                        richText3 = richText;
                        pageBlock3 = pageBlock;
                        i5 = i4;
                        i6 = 0;
                        view2 = view;
                        qxa.a(view2, r12, -1, -1, (Spanned) text, xwVar.K, xwVar.J, null);
                    } else {
                        view2 = view;
                        richText3 = richText2;
                        pageBlock3 = pageBlock2;
                        i5 = i4;
                        i6 = 0;
                    }
                    if (view2 != null) {
                        WeakHashMap weakHashMap = C1;
                        ArrayList arrayList = (ArrayList) weakHashMap.get(view2);
                        if (arrayList != null) {
                            int i14 = i6;
                            while (i14 < arrayList.size()) {
                                xw xwVar2 = (xw) arrayList.get(i14);
                                if (xwVar2.n != pageBlock3 || (richText3 != null && xwVar2.r == richText3)) {
                                    xwVar2.h(view2);
                                    arrayList.remove(i14);
                                    i14--;
                                }
                                i14 += i5;
                            }
                        }
                        if (richText3 != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                weakHashMap.put(view2, arrayList);
                            }
                            arrayList.add(xwVar);
                        }
                        if (view2.isAttachedToWindow()) {
                            xwVar.k(view2);
                        }
                    }
                    return xwVar;
                }
            }
        }
        return null;
    }

    public static void o(jo5 jo5Var, boolean z) {
        if (s1 == null) {
            s1 = new Paint();
            r1 = new Paint();
            Paint paint = new Paint(1);
            u1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            u1.setStrokeWidth(am.M(1.0f));
            Paint paint2 = new Paint();
            v1 = paint2;
            paint2.setStyle(style);
            v1.setStrokeWidth(am.M(1.0f) / 2.0f);
            w1 = new Paint();
            x1 = new Paint();
            y1 = new Paint();
            z1 = new Paint(1);
            A1 = new Paint(1);
            q1 = new Paint();
            t1 = new Paint();
            B1 = new Paint(1);
        } else if (!z) {
            return;
        }
        int x0 = jwb.x0(null, jwb.d6, false);
        A1.setColor(j10.z((float) Color.blue(x0), 0.0722f, (((float) Color.green(x0)) * 0.7152f) + (((float) Color.red(x0)) * 0.2126f), 255.0f) <= 0.705f ? -3041234 : -6551);
        Paint paint3 = z1;
        int i = jwb.K6;
        paint3.setColor(jwb.x0(null, i, false) & 872415231);
        z1.setPathEffect(xb6.c());
        y1.setColor(jwb.x0(null, i, false) & 872415231);
        y1.setPathEffect(xb6.c());
        Paint paint4 = v1;
        int i2 = jwb.k6;
        paint4.setColor(jwb.x0(null, i2, false));
        u1.setColor(jwb.x0(null, i2, false));
        q1.setColor(251658240);
        t1.setColor(jwb.x0(null, jwb.d7, false));
        B1.setColor(jwb.x0(null, i, false) & 872415231);
        B1.setPathEffect(xb6.c());
        int x02 = jwb.x0(null, jwb.M6, false);
        int red = Color.red(x02);
        int green = Color.green(x02);
        int blue = Color.blue(x02);
        x1.setColor(Color.argb(20, red, green, blue));
        w1.setColor(Color.argb(34, red, green, blue));
        int x03 = jwb.x0(null, i, false);
        r1.setColor(Color.argb(20, Color.red(x03), Color.green(x03), Color.blue(x03)));
        s1.setColor(jwb.x0(null, jwb.Ld, false));
    }

    public static void r(Canvas canvas, jo5 jo5Var, TL_iv.PageBlock pageBlock, int i) {
        if (pageBlock == null || jo5Var == null || s1 == null) {
            return;
        }
        int i2 = 0;
        int M = i - (pageBlock.bottom ? am.M(6.0f) : 0);
        int i3 = pageBlock.quoteLevels;
        if (i3 == 0) {
            if (pageBlock.level > 0) {
                canvas.drawRect(am.M(18.0f), 0.0f, am.M(2.0f) + r0, M, s1);
                return;
            }
            return;
        }
        while (i3 != 0) {
            if ((i3 & 1) != 0) {
                canvas.drawRect(am.M((i2 * 14) + 18), 0.0f, am.M(2.0f) + r0, M, s1);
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
    public static void s(jo5 jo5Var, Canvas canvas, kub kubVar, int i) {
        lub lubVar;
        View view = (View) kubVar;
        o oVar = (o) jo5Var;
        if (view != null) {
            oVar.getClass();
            if (view.getTag() != null) {
                if (view.getTag() == "bottomSheet") {
                    lubVar = oVar.R0;
                }
            }
        }
        lubVar = oVar.Q0;
        if (lubVar != null) {
            lubVar.Y(canvas, kubVar, i);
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
        o oVar2 = e1;
        if (oVar2 != null) {
            return oVar2;
        }
        synchronized (o.class) {
            oVar = e1;
            if (oVar == null) {
                oVar = new o();
                e1 = oVar;
            }
        }
        return oVar;
    }

    public static View v(View view) {
        ie9 ie9Var;
        if (!(view instanceof tv)) {
            return (!(view instanceof wv) || (ie9Var = ((wv) view).d) == null) ? view : v(ie9Var.a);
        }
        ie9 ie9Var2 = ((tv) view).d;
        return ie9Var2 != null ? v(ie9Var2.a) : view;
    }

    public static TL_iv.PageBlock w(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof rx) {
            TL_iv.PageBlock pageBlock2 = ((rx) pageBlock).d;
            return pageBlock2 != null ? w(pageBlock2) : pageBlock2;
        }
        if (!(pageBlock instanceof tx)) {
            return pageBlock;
        }
        TL_iv.PageBlock pageBlock3 = ((tx) pageBlock).d;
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

    public static CharSequence z(jo5 jo5Var, TLRPC.WebPage webPage, View view, TL_iv.RichText richText, TL_iv.RichText richText2, TL_iv.PageBlock pageBlock, int i) {
        TextPaint B;
        if (richText2 == null) {
            return null;
        }
        if (richText2 instanceof TL_iv.textFixed) {
            return z(jo5Var, webPage, view, richText, ((TL_iv.textFixed) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textItalic) {
            return z(jo5Var, webPage, view, richText, ((TL_iv.textItalic) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textBold) {
            return z(jo5Var, webPage, view, richText, ((TL_iv.textBold) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textUnderline) {
            return z(jo5Var, webPage, view, richText, ((TL_iv.textUnderline) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textStrike) {
            return z(jo5Var, webPage, view, richText, ((TL_iv.textStrike) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textEmail) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z(jo5Var, webPage, view, richText, ((TL_iv.textEmail) richText2).text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class);
            if (spannableStringBuilder.length() != 0) {
                spannableStringBuilder.setSpan(new ytb((metricAffectingSpanArr == null || metricAffectingSpanArr.length == 0) ? B(jo5Var, richText, richText2, pageBlock) : null, "mailto:" + C(richText2)), 0, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = 0;
        if (richText2 instanceof TL_iv.textUrl) {
            TL_iv.textUrl texturl = (TL_iv.textUrl) richText2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z(jo5Var, webPage, view, richText, texturl.text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr2 = (MetricAffectingSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), MetricAffectingSpan.class);
            B = (metricAffectingSpanArr2 == null || metricAffectingSpanArr2.length == 0) ? B(jo5Var, richText, richText2, pageBlock) : null;
            Object cubVar = texturl.webpage_id != 0 ? new cub(B, C(richText2)) : new ytb(B, C(richText2));
            if (spannableStringBuilder2.length() != 0) {
                spannableStringBuilder2.setSpan(cubVar, 0, spannableStringBuilder2.length(), 33);
            }
            return spannableStringBuilder2;
        }
        if (richText2 instanceof TL_iv.textPlain) {
            return ((TL_iv.textPlain) richText2).text;
        }
        if (richText2 instanceof TL_iv.textAnchor) {
            TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText2;
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(z(jo5Var, webPage, view, richText, textanchor.text, pageBlock, i));
            String str = textanchor.name;
            pk pkVar = new pk();
            pkVar.a = str.toLowerCase();
            spannableStringBuilder3.setSpan(pkVar, 0, spannableStringBuilder3.length(), 17);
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
                        spannableStringBuilder4.setSpan(new nub(), spannableStringBuilder4.length() - i2, spannableStringBuilder4.length(), 33);
                    }
                    int i5 = i3;
                    int i6 = i2;
                    CharSequence z = z(jo5Var, webPage, view, richText, richText3, pageBlock, i);
                    int A = A(x);
                    int length = spannableStringBuilder4.length();
                    spannableStringBuilder4.append(z);
                    if (A != 0 && !(z instanceof SpannableStringBuilder)) {
                        if ((A & 8) != 0 || (A & 512) != 0) {
                            String C = C(richText3);
                            if (C == null) {
                                C = C(richText);
                            }
                            Object cubVar2 = (A & 512) != 0 ? new cub(B(jo5Var, richText, x, pageBlock), C) : new ytb(B(jo5Var, richText, x, pageBlock), C);
                            if (length != spannableStringBuilder4.length()) {
                                spannableStringBuilder4.setSpan(cubVar2, length, spannableStringBuilder4.length(), 33);
                            }
                        } else if (length != spannableStringBuilder4.length()) {
                            TextPaint B2 = B(jo5Var, richText, x, pageBlock);
                            xtb xtbVar = new xtb();
                            xtbVar.a = B2;
                            spannableStringBuilder4.setSpan(xtbVar, length, spannableStringBuilder4.length(), 33);
                        }
                    }
                    if (i4 != 0 && i5 != size - 1) {
                        spannableStringBuilder4.append((CharSequence) " ");
                        spannableStringBuilder4.setSpan(new nub(), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    i3 = i5 + 1;
                    i2 = i6;
                    c = '\n';
                    j = 0;
                }
                return spannableStringBuilder4;
            }
            if (richText2 instanceof TL_iv.textSubscript) {
                return z(jo5Var, webPage, view, richText, ((TL_iv.textSubscript) richText2).text, pageBlock, i);
            }
            if (richText2 instanceof TL_iv.textSuperscript) {
                return z(jo5Var, webPage, view, richText, ((TL_iv.textSuperscript) richText2).text, pageBlock, i);
            }
            if (richText2 instanceof TL_iv.textMarked) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(z(jo5Var, webPage, view, richText, ((TL_iv.textMarked) richText2).text, pageBlock, i));
                MetricAffectingSpan[] metricAffectingSpanArr3 = (MetricAffectingSpan[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), MetricAffectingSpan.class);
                if (spannableStringBuilder5.length() != 0) {
                    B = (metricAffectingSpanArr3 == null || metricAffectingSpanArr3.length == 0) ? B(jo5Var, richText, richText2, pageBlock) : null;
                    wtb wtbVar = new wtb();
                    wtbVar.a = B;
                    spannableStringBuilder5.setSpan(wtbVar, 0, spannableStringBuilder5.length(), 33);
                }
                return spannableStringBuilder5;
            }
            if (richText2 instanceof TL_iv.textSpoiler) {
                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(z(jo5Var, webPage, view, richText, ((TL_iv.textSpoiler) richText2).text, pageBlock, i));
                if (spannableStringBuilder6.length() != 0) {
                    bvb bvbVar = new bvb();
                    bvbVar.a |= 256;
                    spannableStringBuilder6.setSpan(new cvb(bvbVar, 0), 0, spannableStringBuilder6.length(), 33);
                }
                return spannableStringBuilder6;
            }
            if (richText2 instanceof TL_iv.textPhone) {
                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(z(jo5Var, webPage, view, richText, ((TL_iv.textPhone) richText2).text, pageBlock, i));
                MetricAffectingSpan[] metricAffectingSpanArr4 = (MetricAffectingSpan[]) spannableStringBuilder7.getSpans(0, spannableStringBuilder7.length(), MetricAffectingSpan.class);
                if (spannableStringBuilder7.length() != 0) {
                    spannableStringBuilder7.setSpan(new ytb((metricAffectingSpanArr4 == null || metricAffectingSpanArr4.length == 0) ? B(jo5Var, richText, richText2, pageBlock) : null, "tel:" + C(richText2)), 0, spannableStringBuilder7.length(), 33);
                }
                return spannableStringBuilder7;
            }
            if (richText2 instanceof TL_iv.textImage) {
                TL_iv.textImage textimage = (TL_iv.textImage) richText2;
                TLRPC.Document a = yx.a(webPage, textimage.document_id);
                TLRPC.Photo e = yx.e(webPage, textimage.photo_id);
                if (a != null) {
                    SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("*");
                    int M = am.M(textimage.w);
                    int M2 = am.M(textimage.h);
                    int abs = Math.abs(i);
                    if (M > abs) {
                        M2 = (int) (M2 * (abs / M));
                        M = abs;
                    }
                    if (view != null) {
                        int i7 = jwb.d6;
                        ((o) jo5Var).getClass();
                        boolean z2 = am.B(jwb.x0(null, i7, false)) <= 0.705f;
                        vtb vtbVar = new vtb();
                        Locale locale = Locale.US;
                        String str2 = M + "_" + M2 + "_i";
                        vtbVar.b = M;
                        vtbVar.c = M2;
                        boolean z3 = z2;
                        ImageReceiver imageReceiver = new ImageReceiver(view);
                        vtbVar.a = imageReceiver;
                        imageReceiver.K0 = true;
                        if (z3) {
                            imageReceiver.h1 = new xpb((byte) 16);
                        }
                        imageReceiver.Z(vs5.b(a), str2, vs5.c(gf4.x(a.thumbs, 90, false, null, false), a), str2, null, -1L, null, webPage, 1);
                        spannableStringBuilder8.setSpan(vtbVar, 0, spannableStringBuilder8.length(), 33);
                    }
                    return spannableStringBuilder8;
                }
                if (e instanceof o6d) {
                    o6d o6dVar = (o6d) e;
                    SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder("*");
                    int M3 = am.M(textimage.w);
                    int M4 = am.M(textimage.h);
                    int abs2 = Math.abs(i);
                    if (M3 > abs2) {
                        M4 = (int) (M4 * (abs2 / M3));
                        M3 = abs2;
                    }
                    if (view != null) {
                        vtb vtbVar2 = new vtb();
                        vtbVar2.b = M3;
                        vtbVar2.c = M4;
                        ImageReceiver imageReceiver2 = new ImageReceiver(view);
                        vtbVar2.a = imageReceiver2;
                        imageReceiver2.K0 = true;
                        p6d.g(o6dVar, imageReceiver2, new uc((byte) 10));
                        spannableStringBuilder9.setSpan(vtbVar2, 0, spannableStringBuilder9.length(), 33);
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
                    f56 a2 = f56.a(textmath.source, am.M(20.0f), true);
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
                    int i10 = jwb.G6;
                    ((o) jo5Var).getClass();
                    spannableStringBuilder10.setSpan(new vtb(view, bitmap, i8, i9, jwb.x0(null, i10, false), textmath.depth), 0, spannableStringBuilder10.length(), 33);
                    String str3 = textmath.source;
                    if (str3 != null && !str3.isEmpty()) {
                        spannableStringBuilder10.setSpan(new qub(textmath.source), 0, spannableStringBuilder10.length(), 33);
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
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.g0;
        ox oxVar = this.L;
        boolean z = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            float width = oxVar != null ? oxVar.J * oxVar.c.getWidth() : this.h0.getX();
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = r0.getMeasuredWidth() - width;
            if (oxVar != null) {
                animatorSet.playTogether(oxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<a, Float>) View.TRANSLATION_X, r0.getMeasuredWidth()), ObjectAnimator.ofFloat(this.g0, f1, r0.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / r0.getMeasuredWidth()) * measuredWidth), ru7.Y3));
            animatorSet.setInterpolator(r63.h);
            animatorSet.addListener(new d(this));
            animatorSet.start();
            this.V0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        articleViewer$WindowView.e = true;
        articleViewer$WindowView.h = this.K0;
        this.v0[1].setVisibility(0);
        this.v0[1].setAlpha(1.0f);
        this.v0[1].setTranslationX(0.0f);
        this.v0[0].setBackgroundColor(oxVar == null ? 0 : this.m0.getColor());
        c0(-1, arrayList.get(arrayList.size() - 2), true);
        m mVar = this.v0[0];
        mVar.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        mVar.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.v0[0], (Property<m, Float>) View.TRANSLATION_X, mVar.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(r63.h);
        animatorSet2.addListener(new e(this));
        animatorSet2.start();
        su suVar = this.i0;
        m mVar2 = this.v0[0];
        suVar.setMenuColors((mVar2 == null || !uma.r0) ? jwb.x0(null, jwb.El, false) : mVar2.getBackgroundColor());
        su suVar2 = this.i0;
        m mVar3 = this.v0[0];
        suVar2.d((mVar3 == null || !uma.r0) ? jwb.x0(null, jwb.El, false) : mVar3.getActionBarColor(), true);
        su suVar3 = this.i0;
        m mVar4 = this.v0[0];
        suVar3.setIsTonsite(mVar4 != null && mVar4.d());
        su suVar4 = this.i0;
        m mVar5 = this.v0[0];
        if (mVar5 != null && mVar5.c()) {
            z = true;
        }
        suVar4.setIsLocal(z);
        this.V0 = true;
    }

    public final void E(int i) {
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.g0;
        ox oxVar = this.L;
        boolean z = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            float width = oxVar != null ? oxVar.J * oxVar.c.getWidth() : this.h0.getX();
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = r9.getMeasuredWidth() - width;
            if (oxVar != null) {
                animatorSet.playTogether(oxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<a, Float>) View.TRANSLATION_X, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(this.g0, f1, r9.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / r9.getMeasuredWidth()) * measuredWidth), ru7.Y3));
            animatorSet.setInterpolator(r63.h);
            animatorSet.addListener(new f(this));
            animatorSet.start();
            this.V0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        this.v0[1].setVisibility(0);
        this.v0[1].setAlpha(1.0f);
        this.v0[1].setTranslationX(0.0f);
        this.v0[0].setBackgroundColor(oxVar == null ? 0 : this.m0.getColor());
        c0(-1, arrayList.get(i), true);
        m mVar = this.v0[0];
        mVar.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        mVar.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.v0[0], (Property<m, Float>) View.TRANSLATION_X, mVar.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(r63.h);
        animatorSet2.addListener(new g(this, i));
        animatorSet2.start();
        su suVar = this.i0;
        m mVar2 = this.v0[0];
        suVar.setMenuColors((mVar2 == null || !uma.r0) ? jwb.x0(null, jwb.El, false) : mVar2.getBackgroundColor());
        su suVar2 = this.i0;
        m mVar3 = this.v0[0];
        suVar2.d((mVar3 == null || !uma.r0) ? jwb.x0(null, jwb.El, false) : mVar3.getActionBarColor(), true);
        su suVar3 = this.i0;
        m mVar4 = this.v0[0];
        suVar3.setIsTonsite(mVar4 != null && mVar4.d());
        su suVar4 = this.i0;
        m mVar5 = this.v0[0];
        if (mVar5 != null && mVar5.c()) {
            z = true;
        }
        suVar4.setIsLocal(z);
        this.V0 = true;
    }

    public final boolean G() {
        ArrayList arrayList = this.e0;
        return arrayList.size() > 0 && (arrayList.get(0) instanceof TLRPC.WebPage);
    }

    public final void K() {
        this.W = false;
        int i = 0;
        while (true) {
            m[] mVarArr = this.v0;
            if (i < mVarArr.length) {
                mVarArr[i].a();
                i++;
            } else {
                try {
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        }
        this.M.getWindow().clearFlags(128);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.O;
            if (i2 >= arrayList.size()) {
                this.h0.post(new wt(this, (byte) 11));
                ru7.f(this.Y).k(ru7.f1, new Object[0]);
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
    public final boolean L(ca7 ca7Var, TLRPC.TL_webPage tL_webPage, String str, String str2) {
        TLRPC.TL_webPage tL_webPage2;
        boolean z;
        int lastIndexOf;
        String substring;
        boolean z2;
        ?? r5;
        TL_iv.Page page;
        if (this.M == null) {
            return false;
        }
        ox oxVar = this.L;
        if (oxVar == null && this.W) {
            return false;
        }
        org.telegram.ui.ActionBar.e eVar = this.N;
        if (eVar != null && (eVar.getParentLayout() instanceof ActionBarLayout)) {
            am.w1((ActionBarLayout) this.N.getParentLayout());
        }
        if (ca7Var != null) {
            tL_webPage2 = tL_webPage == null ? ca7Var.k.media.webpage : tL_webPage;
            z = (tL_webPage2 == null || (page = tL_webPage2.cached_page) == null || page.local == null) ? false : true;
            for (int i = 0; i < ca7Var.k.entities.size(); i++) {
                TLRPC.MessageEntity messageEntity = ca7Var.k.entities.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                    try {
                        String str3 = ca7Var.k.message;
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
                        lf4.g(e, true);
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
        ArrayList arrayList = this.e0;
        if (oxVar == null || arrayList.isEmpty()) {
            z2 = z;
            r5 = 0;
        } else {
            z2 = z;
            r5 = 1;
        }
        if (r5 == 0) {
            arrayList.clear();
            this.h0.setTranslationX(0.0f);
            if (oxVar != null) {
                oxVar.J = 0.0f;
                oxVar.c.invalidate();
                oxVar.s();
                oxVar.r();
            }
            this.h0.setTranslationY(0.0f);
            this.v0[0].setTranslationY(0.0f);
            this.v0[0].setTranslationX(0.0f);
            this.v0[1].setTranslationX(0.0f);
            this.v0[0].setAlpha(1.0f);
            this.g0.setInnerTranslationX(0.0f);
            this.v0[0].f();
            V(am.M(56.0f));
        }
        if (oxVar != null && zw0.R0) {
            oxVar.a.d();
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
                int i3 = ca7Var != null ? ca7Var.K1 : djc.t0;
                ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getWebPage, new ku((o) this, i3, tL_webPage2, ca7Var, (boolean) r5, str4));
            }
        } else {
            d(r5, str2);
        }
        su suVar = this.i0;
        if (suVar != null && r5 == 0) {
            suVar.setIsLocal(this.v0[0].c());
        }
        this.U = null;
        if (oxVar != null) {
            if (r5 == 0) {
                am.E2(this.g0);
                oxVar.d = this.g0;
                oxVar.A();
                oxVar.c.addView(this.g0, b1f.c(-1.0f, -1));
            }
        } else if (this.W) {
            this.f0.flags &= -17;
            ((WindowManager) this.M.getSystemService("window")).updateViewLayout(this.g0, this.f0);
        } else {
            WindowManager windowManager = (WindowManager) this.M.getSystemService("window");
            if (this.X) {
                try {
                    windowManager.removeView(this.g0);
                } catch (Exception unused) {
                }
            }
            try {
                WindowManager.LayoutParams layoutParams = this.f0;
                layoutParams.flags = -2013200384;
                if (Build.VERSION.SDK_INT >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                this.g0.setFocusable(false);
                this.h0.setFocusable(false);
                windowManager.addView(this.g0, this.f0);
            } catch (Exception e3) {
                lf4.g(e3, true);
                return false;
            }
        }
        this.W = true;
        this.a0 = (byte) 1;
        if (r5 == 0) {
            if (oxVar == null) {
                this.g0.setAlpha(0.0f);
                this.h0.setAlpha(0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                ArticleViewer$WindowView articleViewer$WindowView = this.g0;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, (Property<ArticleViewer$WindowView, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.h0, (Property<a, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.g0, (Property<ArticleViewer$WindowView, Float>) View.TRANSLATION_X, am.M(56.0f), 0.0f));
                this.b0 = new wt(this, (byte) 9);
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(this.d0);
                animatorSet.addListener(new wu(this));
                this.c0 = System.currentTimeMillis();
                am.f3(new tg2(this, animatorSet, (byte) 27));
            } else if (r5 != 0) {
                oxVar.a.e();
            } else if (!oxVar.h) {
                oxVar.q(oxVar.b);
                oxVar.o();
            }
        }
        this.h0.setLayerType(2, null);
        return true;
    }

    public final void N(long j, TLRPC.User user) {
        if (user == null || !(this.M instanceof LaunchActivity)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putString("botUser", "webpage" + j);
        ((LaunchActivity) this.M).u0(new hw1(bundle), false, true);
        l(false, true);
    }

    public final void O(String str, String str2, ru ruVar) {
        Activity activity = this.M;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        m mVar = this.v0[0];
        if (mVar == null || !mVar.c()) {
            P(str, str2, ruVar);
            return;
        }
        String M0 = jh6.M0(2131747440, null);
        int indexOf = M0.indexOf("%");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(M0, str));
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new URLSpan(str), indexOf, str.length() + indexOf, 33);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, this.M);
        String M02 = jh6.M0(2131747437, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M02;
        ceVar.U = spannableStringBuilder;
        ceVar.i0 = false;
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131747475, null), new lu((Object) this, (Object) str, (Object) str2, (Object) ruVar, (byte) 0));
        alertDialog$Builder.o();
    }

    public final void P(String str, String str2, ru ruVar) {
        ox oxVar;
        ru ruVar2 = this.O0;
        if (ruVar2 != null) {
            ruVar2.a(false);
        }
        this.O0 = ruVar;
        if (this.H0 != 0) {
            ConnectionsManager.getInstance(this.Y).cancelRequest(this.H0, false);
            this.H0 = 0;
        }
        boolean[] zArr = new boolean[1];
        if (v11.n(this.M, str, false)) {
            if (!this.e0.isEmpty() || (oxVar = this.L) == null) {
                return;
            }
            oxVar.a(false);
            return;
        }
        mu muVar = new mu(this, str, zArr, ruVar);
        int i = this.J0 + 1;
        this.J0 = i;
        Z(true);
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = str;
        tL_messages_getWebPage.hash = 0;
        this.H0 = ConnectionsManager.getInstance(this.Y).sendRequest(tL_messages_getWebPage, new nu(this, i, ruVar, str2, muVar, tL_messages_getWebPage));
        if (ruVar != null) {
            ruVar.b = new pk7((Object) this, i, (Object) ruVar, (byte) 5);
            ruVar.d();
        }
    }

    public final void Q() {
        TextView textView = this.D0;
        if (textView != null) {
            int i = jwb.i6;
            pg0 f0 = jwb.f0(jwb.x0(null, i, false), 2, -1);
            dxb M = hxb.M(i);
            textView.setBackground(f0);
            hxb.j(textView, f0, null, M, null);
            hxb.X(this.D0, jwb.E8, null);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.C0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            hxb.h(jwb.G8, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
        ImageView imageView = this.s0;
        if (imageView != null) {
            hxb.s(imageView, jwb.G6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.s0;
            int i2 = jwb.z8;
            hxb.R(imageView2, jwb.f0(jwb.x0(null, i2, false), 1, -1), null, hxb.M(i2), null);
        }
        ImageView imageView3 = this.t0;
        if (imageView3 != null) {
            hxb.s(imageView3, jwb.G6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView4 = this.t0;
            int i3 = jwb.z8;
            hxb.R(imageView4, jwb.f0(jwb.x0(null, i3, false), 1, -1), null, hxb.M(i3), null);
        }
        io ioVar = this.u0;
        if (ioVar != null) {
            hxb.U(ioVar, jwb.G6, null);
        }
        su suVar = this.i0;
        if (suVar != null) {
            m mVar = this.v0[0];
            suVar.setMenuColors((mVar == null || !uma.r0) ? jwb.x0(null, jwb.El, false) : mVar.getBackgroundColor());
            su suVar2 = this.i0;
            m mVar2 = this.v0[0];
            suVar2.d((mVar2 == null || !uma.r0) ? jwb.x0(null, jwb.El, false) : mVar2.getActionBarColor(), true);
        }
        this.m0.setColor(jwb.x0(null, jwb.El, false));
    }

    public final void S() {
        int K0;
        m mVar = this.v0[0];
        if (mVar.c.F == null || (K0 = mVar.d.K0()) == -1) {
            return;
        }
        View m = this.v0[0].d.m(K0);
        int top = m != null ? m.getTop() : 0;
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).edit();
        String str = "article" + this.v0[0].c.F.id;
        SharedPreferences.Editor putInt = edit.putInt(str, K0).putInt(str.concat("o"), top);
        String concat = str.concat("r");
        Point point = am.q;
        putInt.putBoolean(concat, point.x > point.y).commit();
    }

    public final boolean T(String str, boolean z) {
        byte b = 0;
        Integer num = 0;
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase();
            Integer num2 = (Integer) this.v0[0].c.h.get(lowerCase);
            if (num2 != null) {
                TL_iv.textAnchor textanchor = (TL_iv.textAnchor) this.v0[0].c.r.get(lowerCase);
                byte b2 = 1;
                if (textanchor != null) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    boolean isEmpty = TextUtils.isEmpty(this.v0[0].c.F.cached_page.url);
                    m[] mVarArr = this.v0;
                    pageblockparagraph.text = p6d.d(textanchor.text, !isEmpty ? mVarArr[0].c.F.cached_page.url.toLowerCase() : mVarArr[0].c.F.url.toLowerCase(), lowerCase);
                    this.v0[0].c.getClass();
                    int I = zx.I(pageblockparagraph);
                    zf9 x = this.v0[0].c.x(null, I);
                    View view = x.a;
                    this.v0[0].c.H(I, x, pageblockparagraph, 0, 0, false);
                    vy0 i = zr8.i(this.M, false, 1, null);
                    i.t0 = false;
                    i.u0 = false;
                    LinearLayout linearLayout = new LinearLayout(this.M);
                    linearLayout.setOrientation(1);
                    lub lubVar = new lub();
                    this.R0 = lubVar;
                    lubVar.Q(linearLayout);
                    this.R0.D = new uu(this, b2);
                    zb zbVar = new zb(this.M, (byte) 11);
                    zbVar.setTextSize(1, 16.0f);
                    zbVar.setTypeface(am.o());
                    zbVar.setText(jh6.M0(2131748922, null));
                    zbVar.setGravity((this.v0[0].c.H ? 5 : 3) | 16);
                    zbVar.setTextColor(jwb.x0(null, jwb.G6, false));
                    zbVar.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
                    linearLayout.addView(zbVar, new LinearLayout.LayoutParams(-1, am.M(48.0f) + 1));
                    view.setTag("bottomSheet");
                    linearLayout.addView(view, b1f.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                    wub m = this.R0.m(this.M);
                    f6a f6aVar = new f6a(this, this.M, linearLayout, b2);
                    i.x0 = new pu(this, b);
                    f6aVar.addView(linearLayout, -1, -2);
                    f6aVar.addView(m, -1, -2);
                    i.N = f6aVar;
                    if (this.Q0.w()) {
                        this.Q0.e(false);
                    }
                    this.J = i;
                    Y(i);
                    return true;
                }
                if (num2.intValue() >= 0 && num2.intValue() < this.v0[0].c.e.size()) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) this.v0[0].c.e.get(num2.intValue());
                    TL_iv.PageBlock w = w(pageBlock);
                    if ((w instanceof px) && M((px) w)) {
                        this.v0[0].c.M();
                        this.v0[0].c.f();
                    }
                    int indexOf = this.v0[0].c.d.indexOf(pageBlock);
                    if (indexOf != -1) {
                        num2 = Integer.valueOf(indexOf);
                    }
                    Integer num3 = (Integer) this.v0[0].c.n.get(lowerCase);
                    if (num3 != null) {
                        if (num3.intValue() == -1) {
                            this.v0[0].c.getClass();
                            int I2 = zx.I(pageBlock);
                            zf9 x2 = this.v0[0].c.x(null, I2);
                            this.v0[0].c.H(I2, x2, pageBlock, 0, 0, false);
                            x2.a.measure(View.MeasureSpec.makeMeasureSpec(this.v0[0].b.getMeasuredWidth(), TLObject.FLAG_30), 0);
                            Integer num4 = (Integer) this.v0[0].c.n.get(lowerCase);
                            if (num4.intValue() != -1) {
                                num = num4;
                            }
                        } else {
                            num = num3;
                        }
                    }
                    if (this.v0[0].c.J) {
                        num2 = Integer.valueOf(num2.intValue() + 1);
                    }
                    if (!z) {
                        this.v0[0].d.g1(num2.intValue(), (-am.M(56.0f)) - num.intValue());
                        return true;
                    }
                    qu quVar = new qu(this.v0[0].getContext());
                    quVar.a = num2.intValue();
                    quVar.s = (-am.M(56.0f)) - num.intValue();
                    this.v0[0].d.v0(quVar);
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
        px pxVar;
        TL_iv.PageBlock pageBlock2;
        if (i < 0 || i >= this.F.size()) {
            f0();
            return;
        }
        this.H = i;
        f0();
        kx kxVar = (kx) this.F.get(i);
        TL_iv.PageBlock w = w(kxVar.c);
        int size2 = this.v0[0].c.e.size();
        for (int i3 = 0; i3 < size2; i3++) {
            TL_iv.PageBlock pageBlock3 = (TL_iv.PageBlock) this.v0[0].c.e.get(i3);
            if ((pageBlock3 instanceof px) && ((pageBlock2 = (pxVar = (px) pageBlock3).b) == kxVar.c || pageBlock2 == w)) {
                if (M(pxVar)) {
                    this.v0[0].c.M();
                    this.v0[0].c.f();
                }
                size = this.v0[0].c.d.size();
                i2 = 0;
                while (true) {
                    if (i2 < size) {
                        i2 = -1;
                        break;
                    }
                    TL_iv.PageBlock pageBlock4 = (TL_iv.PageBlock) this.v0[0].c.d.get(i2);
                    TL_iv.PageBlock pageBlock5 = kxVar.c;
                    if (pageBlock4 == pageBlock5 || pageBlock4 == w || ((pageBlock4 instanceof px) && ((pageBlock = ((px) pageBlock4).b) == pageBlock5 || pageBlock == w))) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    return;
                }
                if ((w instanceof px) && M((px) w)) {
                    this.v0[0].c.M();
                    this.v0[0].c.f();
                }
                String str = this.G + kxVar.c + kxVar.b + kxVar.a;
                Integer num = (Integer) this.v0[0].c.E.get(str);
                if (num == null) {
                    zx zxVar = this.v0[0].c;
                    TL_iv.PageBlock pageBlock6 = kxVar.c;
                    zxVar.getClass();
                    int I = zx.I(pageBlock6);
                    zf9 x = this.v0[0].c.x(null, I);
                    this.v0[0].c.H(I, x, kxVar.c, 0, 0, false);
                    x.a.measure(View.MeasureSpec.makeMeasureSpec(this.v0[0].b.getMeasuredWidth(), TLObject.FLAG_30), 0);
                    num = (Integer) this.v0[0].c.E.get(str);
                    if (num == null) {
                        num = 0;
                    }
                }
                vu vuVar = new vu(this.v0[0].getContext());
                if (this.v0[0].c.J) {
                    i2++;
                }
                vuVar.a = i2;
                vuVar.s = -(am.M(100.0f) + ((this.K0 - am.M(56.0f)) - num.intValue()));
                vuVar.t = 1.2f;
                this.v0[0].d.v0(vuVar);
                this.v0[0].b.m1();
                return;
            }
        }
        size = this.v0[0].c.d.size();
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
        su suVar = this.i0;
        if (suVar == null || suVar.U || suVar.a0) {
            return;
        }
        int j = Utilities.j(i, am.M(56.0f), am.M(24.0f));
        this.K0 = j;
        this.i0.setHeight(j);
        this.Q0.x = this.K0;
        int i2 = 0;
        while (true) {
            m[] mVarArr = this.v0;
            if (i2 >= mVarArr.length) {
                return;
            }
            mVarArr[i2].b.setTopGlowOffset(this.K0);
            i2++;
        }
    }

    public final void W(Activity activity, org.telegram.ui.ActionBar.e eVar) {
        ox oxVar;
        v76 v76Var = this.W0;
        if (v76Var != null) {
            v76Var.a();
            this.W0 = null;
        }
        this.W0 = LaunchActivity.c0();
        this.N = eVar;
        int currentAccount = !(eVar instanceof c54) ? eVar.getCurrentAccount() : djc.t0;
        this.Y = currentAccount;
        ru7.f(currentAccount).b(this, ru7.g2);
        ru7.f(this.Y).b(this, ru7.h2);
        ru7.f(this.Y).b(this, ru7.i2);
        ru7.f(this.Y).b(this, ru7.j2);
        ru7.f(this.Y).b(this, ru7.n4);
        Activity activity2 = this.M;
        if (activity2 == activity || !(activity2 == null || !this.K || (oxVar = this.L) == null || oxVar.e == null)) {
            e0(this);
            Q();
            return;
        }
        this.M = activity;
        byte b = 0;
        this.a = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).getInt("font_type", 0);
        o(this, false);
        this.m0 = new Paint();
        this.n0 = activity.getResources().getDrawable(R.drawable.layer_shadow);
        this.o0 = new Paint();
        ArticleViewer$WindowView articleViewer$WindowView = new ArticleViewer$WindowView(this, activity);
        this.g0 = articleViewer$WindowView;
        articleViewer$WindowView.setWillNotDraw(false);
        byte b2 = 1;
        this.g0.setClipChildren(true);
        this.g0.setFocusable(false);
        a aVar = new a(this, activity);
        this.h0 = aVar;
        this.g0.addView(aVar, b1f.e(-1, -1, 51));
        if (this.L == null) {
            this.g0.setFitsSystemWindows(true);
            this.h0.setOnApplyWindowInsetsListener(new st(b));
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Q = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        this.Q.setVisibility(4);
        this.g0.addView(this.Q, b1f.c(-1.0f, -1));
        fy fyVar = new fy(activity);
        this.S = fyVar;
        fyVar.setVisibility(0);
        this.S.setBackgroundColor(-16777216);
        byte b3 = 17;
        this.Q.addView(this.S, b1f.e(-1, -1, 17));
        this.R = new TextureView(activity);
        byte b4 = 2;
        this.v0 = new m[2];
        int i = 0;
        while (true) {
            m[] mVarArr = this.v0;
            byte b5 = 14;
            if (i >= mVarArr.length) {
                break;
            }
            m mVar = new m(this, activity);
            mVarArr[i] = mVar;
            mVar.setVisibility(i == 0 ? 0 : 8);
            this.h0.addView(mVar, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
            mVar.b.setOnItemLongClickListener(new vt(this));
            mVar.b.setOnItemClickListener(new o(this, mVar, b5));
            i++;
        }
        this.h0.addView(new FrameLayout(activity), b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.x0.setColor(-16777216);
        this.y0.setColor(-16777216);
        this.B0.setColor(-14408666);
        this.z0.setColor(-16777216);
        su suVar = new su(this, activity);
        this.i0 = suVar;
        suVar.f0 = this.L != null;
        this.h0.addView(suVar, b1f.e(-1, -2, 48));
        this.i0.setOnClickListener(new t(this, activity, b3));
        this.i0.c0.addTextChangedListener(new d7(this, b2));
        hb hbVar = new hb(activity);
        this.j0 = hbVar;
        hbVar.setOpenProgress(0.0f);
        byte b6 = 3;
        this.j0.x.j(new y(this, b6));
        this.h0.addView(this.j0, b1f.c(-1.0f, -1));
        this.k0 = new wt(this, b);
        this.i0.M.setOnClickListener(new ut(this, b4));
        this.i0.M.setOnLongClickListener(new xt(this, b));
        this.i0.setMenuListener(new y0(this, activity, b4));
        this.i0.P.setOnClickListener(new ut(this, b6));
        b6 b6Var = new b6(this.M, b2);
        this.r0 = b6Var;
        b6Var.setOnTouchListener(new r8((byte) 14));
        this.r0.setWillNotDraw(false);
        this.r0.setTranslationY(am.M(51.0f));
        this.r0.setVisibility(4);
        this.r0.setFocusable(true);
        this.r0.setFocusableInTouchMode(true);
        this.r0.setClickable(true);
        this.r0.setPadding(0, am.M(3.0f), 0, 0);
        this.h0.addView(this.r0, b1f.e(-1, 51, 80));
        new f36(this.g0, false, new tt(this, b));
        ImageView imageView = new ImageView(this.M);
        this.s0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.s0.setImageResource(R.drawable.msg_go_up);
        ImageView imageView2 = this.s0;
        int i2 = jwb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView2, i2, null, mode);
        ImageView imageView3 = this.s0;
        int i3 = jwb.z8;
        hxb.R(imageView3, jwb.f0(jwb.x0(null, i3, false), 1, -1), null, hxb.M(i3), null);
        this.r0.addView(this.s0, b1f.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
        this.s0.setOnClickListener(new ut(this, b));
        this.s0.setContentDescription(jh6.M0(2131754774, null));
        ImageView imageView4 = new ImageView(this.M);
        this.t0 = imageView4;
        imageView4.setScaleType(scaleType);
        this.t0.setImageResource(R.drawable.msg_go_down);
        hxb.s(this.t0, i2, null, mode);
        hxb.R(this.t0, jwb.f0(jwb.x0(null, i3, false), 1, -1), null, hxb.M(i3), null);
        this.r0.addView(this.t0, b1f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        this.t0.setOnClickListener(new ut(this, b2));
        this.t0.setContentDescription(jh6.M0(2131754773, null));
        io ioVar = new io(this.M, true, true, true);
        this.u0 = ioVar;
        ioVar.setScaleProperty(0.6f);
        this.u0.b(0.4f, 350L, r63.h);
        hxb.U(this.u0, i2, null);
        this.u0.setTextSize(am.M(15.0f));
        this.u0.setTypeface(am.o());
        this.u0.setGravity(3);
        this.u0.getDrawable().N = am.q.x;
        this.r0.addView(this.u0, b1f.d(-2, -2.0f, 19, 18.0f, 0.0f, 108.0f, 0.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f0 = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 98;
        layoutParams.softInputMode = 48;
        layoutParams.flags = 131072;
        int x0 = this.L == null ? jwb.x0(null, jwb.a7, true) : jwb.x0(null, jwb.a7, false);
        int i4 = (am.B(x0) < 0.721f || Build.VERSION.SDK_INT < 26) ? 1792 : 1808;
        this.z0.setColor(x0);
        this.A0 = true;
        WindowManager.LayoutParams layoutParams2 = this.f0;
        layoutParams2.systemUiVisibility = i4;
        layoutParams2.flags |= -2147417856;
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams2.layoutInDisplayCutoutMode = 1;
        }
        lub lubVar = new lub();
        this.Q0 = lubVar;
        lubVar.Q(this.v0[0].b);
        if (li7.s1(this.Y).l4.s()) {
            this.Q0.k0 = new vt(this);
        }
        lub lubVar2 = this.Q0;
        lubVar2.z0 = this.v0[0].d;
        lubVar2.D = new uu(this, b);
        this.h0.addView(lubVar2.m(activity));
        a aVar2 = this.h0;
        ul8 ul8Var = new ul8(aVar2, aVar2);
        this.S0 = ul8Var;
        ul8Var.F = new vt(this);
        ul8Var.E = new xhd(this);
        this.m0.setColor(jwb.x0(null, jwb.El, false));
        e0(this);
    }

    public final void X(String str) {
        String str2;
        if (this.M == null) {
            return;
        }
        vy0 vy0Var = this.J;
        if (vy0Var != null) {
            vy0Var.dismiss();
            this.J = null;
        }
        byte b = 1;
        vy0 i = zr8.i(this.M, false, 1, null);
        try {
            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e) {
            lf4.g(e, true);
            str2 = str;
        }
        i.O = str2;
        i.P = false;
        i.Q = true;
        CharSequence[] charSequenceArr = {jh6.M0(2131747475, null), jh6.M0(2131751726, null)};
        hi hiVar = new hi(this, str, b);
        i.L = charSequenceArr;
        i.K = hiVar;
        i.G0 = new hu(this, b);
        Y(i);
    }

    public final void Y(vy0 vy0Var) {
        if (this.M != null) {
            try {
                vy0 vy0Var2 = this.l0;
                if (vy0Var2 != null) {
                    vy0Var2.dismiss();
                    this.l0 = null;
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
            try {
                this.l0 = vy0Var;
                vy0Var.setCanceledOnTouchOutside(true);
                this.l0.setOnDismissListener(new hu(this, (byte) 0));
                vy0Var.show();
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
        }
    }

    public final void Z(boolean z) {
        am.r(this.k0);
        su suVar = this.i0;
        if (!z) {
            suVar.e0.a(true, 1.0f);
            return;
        }
        suVar.e0.a(false, 0.0f);
        this.i0.e0.a(true, 0.3f);
        am.g3(this.k0, 100L);
    }

    @Override // jo5
    public final void a(zx zxVar, ytb ytbVar) {
        String str;
        String str2;
        ic6 ic6Var;
        if (ytbVar == null || (str = ytbVar.b) == null) {
            return;
        }
        vy0 vy0Var = this.J;
        ru ruVar = null;
        if (vy0Var != null) {
            vy0Var.dismiss();
            this.J = null;
        }
        int lastIndexOf = str.lastIndexOf(35);
        boolean z = false;
        if (lastIndexOf != -1) {
            boolean isEmpty = TextUtils.isEmpty(zxVar.F.cached_page.url);
            TLRPC.WebPage webPage = zxVar.F;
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
        xw xwVar = this.d;
        if (xwVar != null && (ic6Var = this.b) != null) {
            ruVar = new ru(this, xwVar, ic6Var);
        }
        O(str, str2, ruVar);
    }

    public final void a0() {
        LaunchActivity launchActivity;
        FrameLayout frameLayout;
        if (!this.X || (launchActivity = LaunchActivity.I1) == null || launchActivity.isFinishing()) {
            return;
        }
        boolean e = this.v0[0].e();
        m[] mVarArr = this.v0;
        if (!e) {
            m mVar = mVarArr[0];
            TLRPC.WebPage webPage = mVar.c.F;
            frameLayout = mVar;
            if (webPage == null) {
                return;
            }
        } else if (mVarArr[0].getWebView() == null) {
            return;
        } else {
            frameLayout = this.v0[0].f;
        }
        new m41(frameLayout, null).G(R.raw.chats_infotip, 4, am.Q2(jh6.M0(2131752849, null), -1, 0, new wt(this, (byte) 8), null)).k(true);
    }

    @Override // jo5
    public final boolean b(zx zxVar, TL_iv.PageBlock pageBlock) {
        int indexOf;
        List list;
        org.telegram.ui.ActionBar.e eVar = this.N;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (!(pageBlock instanceof TL_iv.pageBlockVideo) || yx.g(zxVar.F, pageBlock)) {
                ArrayList arrayList = new ArrayList(zxVar.f);
                indexOf = zxVar.f.indexOf(pageBlock);
                list = arrayList;
            } else {
                list = Collections.singletonList(pageBlock);
                indexOf = 0;
            }
            PhotoViewer r0 = PhotoViewer.r0();
            r0.T1(null, this.N, null);
            if (r0.m1(null, null, null, null, null, null, null, indexOf, new ax(this, list), null, 0L, 0L, 0L, true, new hx(this, zxVar.F, list), null)) {
                k();
                return true;
            }
        }
        return false;
    }

    public final void b0(boolean z) {
        this.r0.setVisibility(0);
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a1, z ? 1.0f : 0.0f);
        this.Z0 = ofFloat;
        ofFloat.addUpdateListener(new eu(this, (byte) 1));
        this.Z0.addListener(new a8((byte) 2, (Object) this, z));
        this.Z0.setDuration(320L);
        this.Z0.setInterpolator(r63.h);
        this.Z0.start();
    }

    public final void c0(int i, Object obj, boolean z) {
        if (obj != null) {
            if ((!(obj instanceof TLRPC.WebPage) || ((TLRPC.WebPage) obj).cached_page == null) && !(obj instanceof vw)) {
                return;
            }
            if (!z && i != 0) {
                m[] mVarArr = this.v0;
                m mVar = mVarArr[1];
                mVarArr[1] = mVarArr[0];
                mVarArr[0] = mVar;
                this.i0.i();
                this.b1.a(this.v0[0].getBackgroundColor(), true);
                this.c1.a(this.v0[1].getBackgroundColor(), true);
                ox oxVar = this.L;
                if (oxVar != null) {
                    oxVar.z();
                }
                int indexOfChild = this.h0.indexOfChild(this.v0[0]);
                int indexOfChild2 = this.h0.indexOfChild(this.v0[1]);
                if (i == 1) {
                    if (indexOfChild < indexOfChild2) {
                        this.h0.removeView(this.v0[0]);
                        this.h0.addView(this.v0[0], indexOfChild2);
                    }
                } else if (indexOfChild2 < indexOfChild) {
                    this.h0.removeView(this.v0[0]);
                    this.h0.addView(this.v0[0], indexOfChild);
                }
                this.w0 = new AnimatorSet();
                this.v0[0].setVisibility(0);
                int i2 = i == 1 ? 0 : 1;
                this.v0[i2].setBackgroundColor(this.L == null ? 0 : this.m0.getColor());
                this.v0[i2].setLayerType(2, null);
                if (i == 1) {
                    m mVar2 = this.v0[0];
                    Point point = am.q;
                    mVar2.setTranslationX(point.x);
                    this.w0.playTogether(ObjectAnimator.ofFloat(this.v0[0], (Property<m, Float>) View.TRANSLATION_X, point.x, 0.0f));
                } else if (i == -1) {
                    this.v0[0].setTranslationX(0.0f);
                    this.w0.playTogether(ObjectAnimator.ofFloat(this.v0[1], (Property<m, Float>) View.TRANSLATION_X, 0.0f, am.q.x));
                }
                this.w0.setDuration(320L);
                this.w0.setInterpolator(r63.h);
                this.w0.addListener(new c(this, i2));
                this.g0.f = true;
                su suVar = this.i0;
                m mVar3 = this.v0[0];
                suVar.setMenuColors((mVar3 == null || !uma.r0) ? jwb.x0(null, jwb.El, false) : mVar3.getBackgroundColor());
                su suVar2 = this.i0;
                m mVar4 = this.v0[0];
                suVar2.d((mVar4 == null || !uma.r0) ? jwb.x0(null, jwb.El, false) : mVar4.getActionBarColor(), true);
                su suVar3 = this.i0;
                m mVar5 = this.v0[0];
                suVar3.setIsTonsite(mVar5 != null && mVar5.d());
                su suVar4 = this.i0;
                m mVar6 = this.v0[0];
                suVar4.setIsLocal(mVar6 != null && mVar6.c());
                AnimatorSet animatorSet = this.w0;
                Objects.requireNonNull(animatorSet);
                am.f3(new yt(animatorSet, (byte) 0));
            }
            if (!z) {
                this.Q0.e(true);
            }
            zx zxVar = this.v0[z ? 1 : 0].c;
            if (z) {
                obj = j10.g(2, this.e0);
            }
            this.v0[z ? 1 : 0].a();
            if (obj instanceof TLRPC.WebPage) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj;
                this.v0[z ? 1 : 0].setWeb(null);
                this.v0[z ? 1 : 0].setType(0);
                TL_iv.Page page = webPage.cached_page;
                zxVar.H = page.rtl;
                zxVar.F = webPage;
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
                                    zxVar.G = (TL_iv.pageBlockChannel) pageBlock2;
                                }
                            }
                        }
                    } else if (i3 == 1 && zxVar.G != null) {
                        i3++;
                    }
                    zxVar.F(zxVar, pageBlock, 0, 0, i3 == size + (-1) ? i3 : 0);
                    i3++;
                }
                zxVar.f();
                if (this.e0.size() == 1 || i == -1) {
                    SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("articles", 0);
                    String str = "article" + webPage.id;
                    int i4 = sharedPreferences.getInt(str, -1);
                    boolean z2 = sharedPreferences.getBoolean(str.concat("r"), true);
                    Point point2 = am.q;
                    int i5 = z2 == (point2.x <= point2.y ? 0 : 1) ? sharedPreferences.getInt(str.concat("o"), 0) - this.v0[z ? 1 : 0].b.getPaddingTop() : am.M(10.0f);
                    if (i4 != -1) {
                        this.v0[z ? 1 : 0].d.g1(i4, i5);
                    }
                } else {
                    pa6 pa6Var = this.v0[z ? 1 : 0].d;
                    ox oxVar2 = this.L;
                    pa6Var.g1(oxVar2 == null ? 0 : 1, oxVar2 != null ? am.M(32.0f) : 0);
                }
            } else if (obj instanceof vw) {
                this.v0[z ? 1 : 0].setType(1);
                this.v0[z ? 1 : 0].f();
                this.v0[z ? 1 : 0].setWeb((vw) obj);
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
        vw vwVar = new vw();
        vwVar.x = str;
        this.e0.add(vwVar);
        this.i0.h(false);
        c0(i, vwVar, false);
    }

    public final void d0() {
        m[] mVarArr;
        m mVar;
        if (this.i0 == null || (mVar = (mVarArr = this.v0)[0]) == null || mVarArr[1] == null) {
            return;
        }
        float translationX = mVar.getVisibility() != 0 ? 0.0f : 1.0f - (this.v0[0].getTranslationX() / this.v0[0].getWidth());
        float f = 1.0f - translationX;
        su suVar = this.i0;
        suVar.d[0] = this.v0[0].getProgress();
        suVar.invalidate();
        su suVar2 = this.i0;
        suVar2.d[1] = this.v0[1].getProgress();
        suVar2.invalidate();
        this.i0.setTransitionProgress(f);
        su suVar3 = this.i0;
        if (!suVar3.a0 && !suVar3.U) {
            ArticleViewer$WindowView articleViewer$WindowView = this.g0;
            if (articleViewer$WindowView.e || articleViewer$WindowView.f) {
                boolean G = G();
                ArrayList arrayList = this.e0;
                if (G || arrayList.size() > 1) {
                    float U1 = am.U1((this.v0[0].s || arrayList.size() > 1) ? 1.0f : 0.0f, (this.v0[1].s || arrayList.size() > 2) ? 1.0f : 0.0f, f);
                    this.i0.N.c(false, 1.0f - U1);
                    this.i0.Q.a();
                    this.i0.setBackButtonCached(U1 > 0.5f);
                } else {
                    this.i0.Q.a();
                    this.i0.setBackButtonCached(false);
                }
                this.i0.setHasForward(this.v0[0].w);
                this.i0.setIsLocal(this.v0[0].c());
                this.i0.setIsLoaded(this.v0[0].getWebView() != null && this.v0[0].getWebView().b);
            }
        }
        su suVar4 = this.i0;
        int actionBarColor = this.v0[0].getActionBarColor();
        ArticleViewer$WindowView articleViewer$WindowView2 = this.g0;
        suVar4.b(0, this.b1.a(actionBarColor, articleViewer$WindowView2.e || articleViewer$WindowView2.f));
        su suVar5 = this.i0;
        int actionBarColor2 = this.v0[1].getActionBarColor();
        ArticleViewer$WindowView articleViewer$WindowView3 = this.g0;
        suVar5.b(1, this.c1.a(actionBarColor2, articleViewer$WindowView3.e || articleViewer$WindowView3.f));
        this.i0.d(vo2.f(f, this.v0[0].getActionBarColor(), this.v0[1].getActionBarColor()), false);
        su suVar6 = this.i0;
        m[] mVarArr2 = this.v0;
        suVar6.setMenuType((translationX > 0.5f ? mVarArr2[0] : mVarArr2[1]).a);
        ox oxVar = this.L;
        if (oxVar != null) {
            oxVar.c.invalidate();
            return;
        }
        ArticleViewer$WindowView articleViewer$WindowView4 = this.g0;
        if (articleViewer$WindowView4 != null) {
            articleViewer$WindowView4.invalidate();
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xu xuVar;
        ca7 messageObject;
        if (i == ru7.j2) {
            if (this.v0 == null) {
                return;
            }
            int i3 = 0;
            while (true) {
                m[] mVarArr = this.v0;
                if (i3 >= mVarArr.length) {
                    return;
                }
                int childCount = mVarArr[i3].b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.v0[i3].b.getChildAt(i4);
                    if (childAt instanceof xu) {
                        ((xu) childAt).a(true);
                    }
                }
                i3++;
            }
        } else if (i == ru7.h2 || i == ru7.i2) {
            if (this.v0 == null) {
                return;
            }
            int i5 = 0;
            while (true) {
                m[] mVarArr2 = this.v0;
                if (i5 >= mVarArr2.length) {
                    return;
                }
                int childCount2 = mVarArr2[i5].b.getChildCount();
                for (int i6 = 0; i6 < childCount2; i6++) {
                    View childAt2 = this.v0[i5].b.getChildAt(i6);
                    if (childAt2 instanceof xu) {
                        xu xuVar2 = (xu) childAt2;
                        if (xuVar2.getMessageObject() != null) {
                            xuVar2.a(true);
                        }
                    }
                }
                i5++;
            }
        } else if (i == ru7.g2) {
            Integer num = (Integer) objArr[0];
            if (this.v0 == null) {
                return;
            }
            int i7 = 0;
            while (true) {
                m[] mVarArr3 = this.v0;
                if (i7 >= mVarArr3.length) {
                    return;
                }
                int childCount3 = mVarArr3[i7].b.getChildCount();
                int i8 = 0;
                while (true) {
                    if (i8 < childCount3) {
                        View childAt3 = this.v0[i7].b.getChildAt(i8);
                        if ((childAt3 instanceof xu) && (messageObject = (xuVar = (xu) childAt3).getMessageObject()) != null && messageObject.f1() == num.intValue()) {
                            ca7 ca7Var = MediaController.y().v0;
                            if (ca7Var != null) {
                                messageObject.b0 = ca7Var.b0;
                                messageObject.i0 = ca7Var.i0;
                                messageObject.j0 = ca7Var.j0;
                                xuVar.b();
                            }
                        } else {
                            i8++;
                        }
                    }
                }
                i7++;
            }
        } else {
            if (i != ru7.n4 || this.v0 == null) {
                return;
            }
            int i9 = 0;
            while (true) {
                m[] mVarArr4 = this.v0;
                if (i9 >= mVarArr4.length) {
                    return;
                }
                int childCount4 = mVarArr4[i9].b.getChildCount();
                for (int i10 = 0; i10 < childCount4; i10++) {
                    View childAt4 = this.v0[i9].b.getChildAt(i10);
                    if (childAt4 instanceof qw) {
                        ((qw) childAt4).e.invalidate();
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
        this.e0.add(webPage);
        this.i0.h(false);
        c0(i, webPage, false);
        return T(str, false);
    }

    public final void f0() {
        int i;
        int size;
        if (this.v0[0].e()) {
            i = this.v0[0].getWebView() == null ? 0 : this.v0[0].getWebView().getSearchIndex();
            size = this.v0[0].getWebView() == null ? 0 : this.v0[0].getWebView().getSearchCount();
        } else {
            i = this.H;
            size = this.F.size();
        }
        this.s0.setEnabled(size > 0 && i != 0);
        this.t0.setEnabled(size > 0 && i != size + (-1));
        ImageView imageView = this.s0;
        imageView.setAlpha(imageView.isEnabled() ? 1.0f : 0.5f);
        ImageView imageView2 = this.t0;
        imageView2.setAlpha(imageView2.isEnabled() ? 1.0f : 0.5f);
        this.u0.a();
        if (size < 0) {
            this.u0.setText("");
            return;
        }
        io ioVar = this.u0;
        if (size == 0) {
            ioVar.setText(jh6.M0(2131747829, null));
        } else if (size == 1) {
            ioVar.setText(jh6.M0(2131747485, null));
        } else {
            ioVar.setText(String.format(jh6.J0(size, "CountOfResults"), Integer.valueOf(i + 1), Integer.valueOf(size)));
        }
    }

    public final void g0(boolean z) {
        boolean z2 = false;
        this.i0.g(0, this.v0[0].getTitle(), z);
        this.i0.f(0, this.v0[0].getSubtitle());
        this.i0.e(0, this.v0[0].e() && this.v0[0].getWebView() != null && this.v0[0].getWebView().F);
        this.i0.g(1, this.v0[1].getTitle(), z);
        this.i0.f(1, this.v0[1].getSubtitle());
        su suVar = this.i0;
        if (this.v0[1].e() && this.v0[1].getWebView() != null && this.v0[1].getWebView().F) {
            z2 = true;
        }
        suVar.e(1, z2);
    }

    public final void h() {
        this.L0 = false;
        ww wwVar = this.M0;
        if (wwVar != null) {
            this.g0.removeCallbacks(wwVar);
            this.M0 = null;
        }
        ww wwVar2 = this.N0;
        if (wwVar2 != null) {
            this.g0.removeCallbacks(wwVar2);
            this.N0 = null;
        }
    }

    public final void j(bu buVar) {
        if (this.K0 == am.M(56.0f)) {
            if (buVar != null) {
                buVar.run();
                return;
            }
            return;
        }
        ValueAnimator duration = ValueAnimator.ofObject(new IntEvaluator(), Integer.valueOf(this.K0), Integer.valueOf(am.M(56.0f))).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new eu(this, (byte) 0));
        duration.addListener(new h0(buVar, (byte) 11));
        if (buVar != null) {
            duration.setDuration(duration.getDuration() / 2);
        }
        duration.start();
    }

    public final void k() {
        tw twVar;
        dx dxVar = this.v0[0].b;
        if (dxVar == null || !this.X) {
            return;
        }
        float measuredHeight = dxVar.getMeasuredHeight() / 2.0f;
        float f = 0.0f;
        tw twVar2 = null;
        for (int i = 0; i < dxVar.getChildCount(); i++) {
            View childAt = dxVar.getChildAt(i);
            if (childAt instanceof tw) {
                float measuredHeight2 = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop();
                if (twVar2 == null || Math.abs(measuredHeight - measuredHeight2) < Math.abs(measuredHeight - f)) {
                    twVar2 = (tw) childAt;
                    f = measuredHeight2;
                }
            }
        }
        boolean z = PhotoViewer.r0().f;
        if (z || ((twVar = this.y) != null && twVar != twVar2 && this.x != null)) {
            VideoPlayerHolderBase videoPlayerHolderBase = this.x;
            if (videoPlayerHolderBase != null) {
                tw twVar3 = this.y;
                long j = twVar3.M.video_id;
                uw a = uw.a(videoPlayerHolderBase, twVar3);
                twVar3.c(a);
                this.E.k(j, a);
                tw twVar4 = this.y;
                uw uwVar = twVar4.N;
                if (uwVar != null) {
                    Bitmap bitmap = uwVar.b;
                    if (bitmap != null) {
                        twVar4.e.f0(bitmap);
                    }
                    this.y.e(false);
                }
                this.x.release(null);
            }
            this.x = null;
            this.y = null;
        }
        if (z || twVar2 == null) {
            return;
        }
        int i2 = tw.W;
        jo5 jo5Var = twVar2.a;
        if (twVar2.P != null && jo5Var.x == null) {
            jo5Var.x = new sw(twVar2).with(twVar2.n);
            TLRPC.Document document = twVar2.P;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                if (document.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i3);
                    twVar2.h.a(tL_documentAttributeVideo.w / tL_documentAttributeVideo.h, 0);
                }
            }
            TLRPC.WebPage webPage = twVar2.b.F;
            Uri j2 = webPage != null ? rg4.j(((o) jo5Var).Y, webPage, document) : null;
            if (j2 != null) {
                VideoPlayerHolderBase videoPlayerHolderBase2 = jo5Var.x;
                uw uwVar2 = twVar2.N;
                videoPlayerHolderBase2.seekTo(uwVar2 == null ? 0L : uwVar2.a);
                jo5Var.x.preparePlayer(j2, true, 1.0f);
                jo5Var.x.play();
            }
        }
        this.y = twVar2;
    }

    public final void l(boolean z, boolean z2) {
        if (this.M == null || this.V0 || !this.W) {
            return;
        }
        int i = 0;
        if (this.a0 != 0 && Math.abs(this.c0 - System.currentTimeMillis()) >= 500) {
            Runnable runnable = this.b0;
            if (runnable != null) {
                runnable.run();
                this.b0 = null;
            }
            this.a0 = (byte) 0;
        }
        if (this.a0 != 0) {
            return;
        }
        ox oxVar = this.L;
        if (oxVar != null) {
            oxVar.a(false);
            return;
        }
        if (this.Q.getVisibility() == 0) {
            if (this.P != null) {
                this.Q.setVisibility(4);
                this.T.onCustomViewHidden();
                this.Q.removeView(this.P);
                this.P = null;
            } else {
                g7d g7dVar = this.G0;
                if (g7dVar != null && g7dVar.U) {
                    g7dVar.U = false;
                    g7dVar.m();
                    g7dVar.l(false);
                }
            }
            if (!z2) {
                return;
            }
        }
        if (this.Q0.w()) {
            this.Q0.e(false);
            return;
        }
        su suVar = this.i0;
        if (suVar.U) {
            suVar.h(false);
            return;
        }
        if (suVar.a0) {
            suVar.k(false);
            return;
        }
        if (this.H0 != 0) {
            ConnectionsManager.getInstance(this.Y).cancelRequest(this.H0, true);
            this.H0 = 0;
            Z(false);
        }
        if (this.I0 != 0) {
            ConnectionsManager.getInstance(this.Y).cancelRequest(this.I0, true);
            this.I0 = 0;
            Z(false);
        }
        S();
        if (z && !z2) {
            ArrayList arrayList = this.e0;
            if (arrayList.size() >= 2) {
                Object l = ah4.l(1, arrayList);
                if (l instanceof vw) {
                    ((vw) l).a();
                }
                if (l instanceof TLRPC.WebPage) {
                    p6d.o((TLRPC.WebPage) l);
                }
                c0(-1, arrayList.get(arrayList.size() - 1), false);
                return;
            }
        }
        ru7.f(this.Y).n(this, ru7.g2);
        ru7.f(this.Y).n(this, ru7.h2);
        ru7.f(this.Y).n(this, ru7.i2);
        ru7.f(this.Y).n(this, ru7.j2);
        ru7.f(this.Y).n(this, ru7.n4);
        v76 v76Var = this.W0;
        if (v76Var != null) {
            v76Var.a();
            this.W0 = null;
        }
        this.N = null;
        try {
            vy0 vy0Var = this.l0;
            if (vy0Var != null) {
                vy0Var.dismiss();
                this.l0 = null;
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ArticleViewer$WindowView articleViewer$WindowView = this.g0;
        Property property = View.ALPHA;
        animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, (Property<ArticleViewer$WindowView, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.h0, (Property<a, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.g0, (Property<ArticleViewer$WindowView, Float>) View.TRANSLATION_X, 0.0f, am.M(56.0f)));
        this.a0 = (byte) 2;
        this.b0 = new wt(this, (byte) 6);
        animatorSet.setDuration(150L);
        animatorSet.setInterpolator(this.d0);
        animatorSet.addListener(new h0(this, (byte) 12));
        this.c0 = System.currentTimeMillis();
        this.h0.setLayerType(2, null);
        animatorSet.start();
        while (true) {
            vn6 vn6Var = this.E;
            if (i >= vn6Var.m()) {
                vn6Var.b();
                return;
            }
            uw uwVar = (uw) vn6Var.n(i);
            Bitmap bitmap = uwVar.b;
            if (bitmap != null) {
                bitmap.recycle();
                uwVar.b = null;
            }
            i++;
        }
    }

    public final void p() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i >= arrayList.size()) {
                arrayList.clear();
                q();
                return;
            }
            Object obj = arrayList.get(i);
            if (obj instanceof vw) {
                m mVar = this.v0[0];
                if (mVar != null && mVar.L == obj) {
                    ((vw) obj).c(mVar);
                }
                m mVar2 = this.v0[1];
                if (mVar2 != null && mVar2.L == obj) {
                    ((vw) obj).c(mVar2);
                }
                ((vw) obj).a();
            } else if (obj instanceof TLRPC.WebPage) {
                p6d.o((TLRPC.WebPage) obj);
            }
            i++;
        }
    }

    public final void q() {
        ArticleViewer$WindowView articleViewer$WindowView;
        ArrayList arrayList;
        if (this.M == null || (articleViewer$WindowView = this.g0) == null) {
            return;
        }
        if (this.L == null) {
            try {
                if (articleViewer$WindowView.getParent() != null) {
                    ((WindowManager) this.M.getSystemService("window")).removeViewImmediate(this.g0);
                }
                this.g0 = null;
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        int i = 0;
        while (true) {
            int size = this.O.size();
            arrayList = this.O;
            if (i >= size) {
                break;
            }
            ((j) arrayList.get(i)).a(true);
            i++;
        }
        arrayList.clear();
        try {
            this.M.getWindow().clearFlags(128);
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
        this.M = null;
        this.N = null;
        e1 = null;
    }

    public o() {
        this.O = new ArrayList();
        this.Z = 1;
        this.d0 = new DecelerateInterpolator(1.5f);
        this.e0 = new ArrayList();
        this.x0 = new Paint();
        this.y0 = new Paint();
        this.z0 = new Paint();
        this.B0 = new Paint();
        this.L0 = false;
        this.M0 = null;
        this.N0 = null;
        this.T0 = new po(new int[]{ru7.r, ru7.s});
        this.U0 = new jd[2];
        this.Y0 = -1;
        wt wtVar = new wt(this, (byte) 1);
        r63 r63Var = r63.h;
        this.b1 = new em(wtVar, 320L, r63Var);
        this.c1 = new em(new wt(this, (byte) 4), 320L, r63Var);
        this.K = false;
        this.L = null;
    }
}
