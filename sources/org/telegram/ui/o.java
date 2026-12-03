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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class o extends tm5 implements as7 {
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
    public z4d F0;
    public z4d G0;
    public int H0;
    public int I0;
    public int J0;
    public final boolean K;
    public int K0;
    public final fx L;
    public boolean L0;
    public Activity M;
    public nw M0;
    public org.telegram.ui.ActionBar.e N;
    public nw N0;
    public final ArrayList O;
    public iu O0;
    public View P;
    public int P0;
    public FrameLayout Q;
    public zrb Q0;
    public TextureView R;
    public zrb R0;
    public vx S;
    public ij8 S0;
    public WebChromeClient.CustomViewCallback T;
    public final co T0;
    public WindowInsets U;
    public final hd[] U0;
    public boolean V;
    public boolean V0;
    public boolean W;
    public c66 W0;
    public boolean X;
    public fj7 X0;
    public int Y;
    public int Y0;
    public int Z;
    public ValueAnimator Z0;
    public byte a0;
    public float a1;
    public Runnable b0;
    public final tl b1;
    public long c0;
    public final tl c1;
    public final DecelerateInterpolator d0;
    public final ArrayList e0;
    public WindowManager.LayoutParams f0;
    public ArticleViewer$WindowView g0;
    public a h0;
    public ju i0;
    public fb j0;
    public lt k0;
    public ly0 l0;
    public Paint m0;
    public Drawable n0;
    public Paint o0;
    public boolean p0;
    public float q0;
    public b6 r0;
    public ImageView s0;
    public ImageView t0;
    public vn u0;
    public m[] v0;
    public AnimatorSet w0;
    public final Paint x0;
    public final Paint y0;
    public final Paint z0;
    public static final HashSet d1 = new HashSet();
    public static volatile o e1 = null;
    public static final b f1 = new b("innerTranslationX", (byte) 0);
    public static final TextPaint g1 = new TextPaint(1);
    public static final ax h1 = new ax();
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
        this.T0 = new co(new int[]{es7.r, es7.s});
        this.U0 = new hd[2];
        this.Y0 = -1;
        lt ltVar = new lt(this, (byte) 1);
        k63 k63Var = k63.h;
        this.b1 = new tl(ltVar, 320L, k63Var);
        this.c1 = new tl(new lt(this, (byte) 4), 320L, k63Var);
        this.K = true;
        this.L = new fx(this, eVar);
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
    public static TextPaint B(tm5 tm5Var, TL_iv.RichText richText, TL_iv.RichText richText2, TL_iv.PageBlock pageBlock) {
        int i;
        int i2;
        int w0;
        SparseArray sparseArray;
        int M;
        int w02;
        int M2;
        int M3;
        int M4;
        int M5;
        int i3;
        int M6;
        int i4;
        int M7;
        int A = A(richText2);
        int M8 = pl.M(14.0f);
        ((o) tm5Var).getClass();
        ax axVar = h1;
        axVar.getClass();
        SparseArray sparseArray2 = axVar.x;
        SparseArray sparseArray3 = axVar.w;
        SparseArray sparseArray4 = axVar.t;
        SparseArray sparseArray5 = axVar.c;
        SparseArray sparseArray6 = axVar.b;
        int M9 = pl.M(mka.U0 - 16);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            TL_iv.RichText richText3 = ((TL_iv.pageBlockPhoto) pageBlock).caption.text;
            if (richText3 == richText2 || richText3 == richText) {
                M7 = pl.M(14.0f);
                sparseArray5 = sparseArray6;
            } else {
                M7 = pl.M(12.0f);
            }
            M8 = M7;
            w0 = wtb.w0(null, wtb.y6, false);
        } else if (pageBlock instanceof TL_iv.pageBlockMap) {
            TL_iv.RichText richText4 = ((TL_iv.pageBlockMap) pageBlock).caption.text;
            if (richText4 == richText2 || richText4 == richText) {
                M6 = pl.M(14.0f);
                sparseArray5 = sparseArray6;
            } else {
                M6 = pl.M(12.0f);
            }
            M8 = M6;
            w0 = wtb.w0(null, wtb.y6, false);
        } else {
            if (pageBlock instanceof TL_iv.pageBlockTitle) {
                sparseArray = axVar.d;
                M8 = pl.M(23.0f);
                i2 = wtb.w0(null, wtb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockKicker) {
                sparseArray = axVar.e;
                M8 = pl.M(14.0f);
                i2 = wtb.w0(null, wtb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
                sparseArray = axVar.o;
                M8 = pl.M(14.0f);
                i2 = wtb.w0(null, wtb.y6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockFooter) {
                sparseArray = axVar.p;
                M8 = pl.M(14.0f);
                i2 = wtb.w0(null, wtb.y6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockSubtitle) {
                sparseArray = axVar.g;
                M8 = pl.M(20.0f);
                i2 = wtb.w0(null, wtb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                sparseArray = axVar.f;
                M8 = pl.M(20.0f);
                i2 = wtb.w0(null, wtb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                sparseArray = axVar.h;
                M8 = pl.M(17.0f);
                i2 = wtb.w0(null, wtb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                sparseArray = axVar.i;
                M8 = pl.M(18.0f);
                i2 = wtb.w0(null, wtb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                sparseArray = axVar.j;
                M8 = pl.M(16.0f);
                i2 = wtb.w0(null, wtb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                sparseArray = axVar.k;
                M8 = pl.M(15.0f);
                i2 = wtb.w0(null, wtb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                sparseArray = axVar.l;
                M8 = pl.M(14.0f);
                i2 = wtb.w0(null, wtb.G6, false);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                sparseArray = axVar.m;
                M8 = pl.M(13.0f);
                i2 = wtb.w0(null, wtb.G6, false);
            } else {
                if (!(pageBlock instanceof TL_iv.pageBlockHeading6)) {
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                        if (pageblockblockquote.text == richText) {
                            M8 = pl.M(15.0f);
                            i3 = wtb.w0(null, wtb.G6, false);
                        } else if (pageblockblockquote.caption == richText) {
                            M8 = pl.M(14.0f);
                            i3 = wtb.w0(null, wtb.y6, false);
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
                            M8 = pl.M(15.0f);
                            i3 = wtb.w0(null, wtb.G6, false);
                        } else if (pageblockpullquote.caption == richText) {
                            M8 = pl.M(14.0f);
                            i3 = wtb.w0(null, wtb.y6, false);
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
                            i5 = cp6.o(pageblockpreformatted.text).length();
                            pageblockpreformatted.codeLength = i5;
                        }
                        int i6 = i5 > 500 ? 3 : i5 > 220 ? 2 : i5 > 80 ? 1 : 0;
                        SparseArray sparseArray7 = axVar.s;
                        M8 = pl.M(14 - i6);
                        A |= 4;
                        i = i6 << 16;
                        sparseArray5 = sparseArray7;
                        i2 = wtb.w0(null, wtb.G6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        sparseArray = axVar.q;
                        M8 = pl.M(16.0f);
                        i2 = wtb.w0(null, wtb.G6, false);
                    } else if (I(pageBlock)) {
                        sparseArray = axVar.r;
                        M8 = pl.M(16.0f);
                        i2 = wtb.w0(null, wtb.G6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockEmbed) {
                        TL_iv.RichText richText5 = ((TL_iv.pageBlockEmbed) pageBlock).caption.text;
                        if (richText5 == richText2 || richText5 == richText) {
                            M5 = pl.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M5 = pl.M(12.0f);
                        }
                        M8 = M5;
                        w0 = wtb.w0(null, wtb.y6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.RichText richText6 = ((TL_iv.pageBlockSlideshow) pageBlock).caption.text;
                        if (richText6 == richText2 || richText6 == richText) {
                            M4 = pl.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M4 = pl.M(12.0f);
                        }
                        M8 = M4;
                        w0 = wtb.w0(null, wtb.y6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                        TL_iv.RichText richText7 = ((TL_iv.pageBlockCollage) pageBlock).caption.text;
                        if (richText7 == richText2 || richText7 == richText) {
                            M3 = pl.M(14.0f);
                            sparseArray5 = sparseArray6;
                        } else {
                            M3 = pl.M(12.0f);
                        }
                        M8 = M3;
                        w0 = wtb.w0(null, wtb.y6, false);
                    } else if (pageBlock instanceof TL_iv.pageBlockEmbedPost) {
                        TL_iv.PageCaption pageCaption = ((TL_iv.pageBlockEmbedPost) pageBlock).caption;
                        if (richText2 == pageCaption.text) {
                            M8 = pl.M(14.0f);
                            w0 = wtb.w0(null, wtb.y6, false);
                            sparseArray5 = sparseArray6;
                        } else if (richText2 == pageCaption.credit) {
                            M8 = pl.M(12.0f);
                            w0 = wtb.w0(null, wtb.y6, false);
                        } else if (richText2 != null) {
                            sparseArray5 = axVar.u;
                            M8 = pl.M(14.0f);
                            w0 = wtb.w0(null, wtb.G6, false);
                        } else {
                            w0 = -65536;
                            sparseArray5 = null;
                        }
                    } else {
                        if (pageBlock instanceof TL_iv.pageBlockVideo) {
                            if (richText2 == ((TL_iv.pageBlockVideo) pageBlock).caption.text) {
                                M2 = pl.M(14.0f);
                                sparseArray2 = sparseArray3;
                            } else {
                                M2 = pl.M(12.0f);
                            }
                            M8 = M2;
                            w02 = wtb.w0(null, wtb.G6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                            if (richText2 == ((TL_iv.pageBlockAudio) pageBlock).caption.text) {
                                M = pl.M(14.0f);
                                sparseArray2 = sparseArray3;
                            } else {
                                M = pl.M(12.0f);
                            }
                            M8 = M;
                            w02 = wtb.w0(null, wtb.G6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
                            sparseArray = axVar.y;
                            M8 = pl.M(15.0f);
                            i2 = wtb.w0(null, wtb.y6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                            sparseArray = axVar.z;
                            M8 = pl.M(15.0f);
                            i2 = wtb.w0(null, wtb.G6, false);
                        } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                            sparseArray5 = axVar.A;
                            M8 = pl.M(15.0f);
                            w0 = wtb.w0(null, wtb.G6, false);
                        } else {
                            i = 0;
                            i2 = -65536;
                            sparseArray5 = null;
                        }
                        i2 = w02;
                        sparseArray5 = sparseArray2;
                        i = 0;
                    }
                    i4 = A & 256;
                    if (i4 == 0 || (A & 128) != 0) {
                        M8 -= pl.M(4.0f);
                    }
                    if (sparseArray5 == null) {
                        if (axVar.a == null) {
                            TextPaint textPaint = new TextPaint(1);
                            axVar.a = textPaint;
                            textPaint.setColor(-65536);
                        }
                        axVar.a.setTextSize(pl.M(14.0f));
                        return axVar.a;
                    }
                    int i7 = i | A;
                    TextPaint textPaint2 = (TextPaint) sparseArray5.get(i7);
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint(1);
                        if ((A & 4) != 0) {
                            textPaint2.setTypeface(pl.p1("fonts/rmono.ttf"));
                        } else if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
                            textPaint2.setTypeface(pl.o());
                        } else if (tm5Var.a == 1 || (pageBlock instanceof TL_iv.pageBlockTitle) || (pageBlock instanceof TL_iv.pageBlockKicker) || (pageBlock instanceof TL_iv.pageBlockHeader) || (pageBlock instanceof TL_iv.pageBlockSubtitle) || (pageBlock instanceof TL_iv.pageBlockSubheader) || H(pageBlock)) {
                            if ((pageBlock instanceof TL_iv.pageBlockTitle) || (pageBlock instanceof TL_iv.pageBlockHeader) || (pageBlock instanceof TL_iv.pageBlockSubtitle) || (pageBlock instanceof TL_iv.pageBlockSubheader) || H(pageBlock)) {
                                textPaint2.setTypeface(pl.p1("fonts/mw_bold.ttf"));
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
                                textPaint2.setTypeface(pl.p1("fonts/rmediumitalic.ttf"));
                            } else {
                                textPaint2.setTypeface(pl.p1("fonts/rmedium.ttf"));
                            }
                        } else if ((A & 2) != 0) {
                            textPaint2.setTypeface(pl.p1("fonts/ritalic.ttf"));
                        }
                        if ((A & 32) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags() | 16);
                        }
                        if ((A & 16) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags() | 8);
                        }
                        if ((A & 8) != 0 || (A & 512) != 0) {
                            textPaint2.setFlags(textPaint2.getFlags());
                            i2 = wtb.w0(null, wtb.J6, false);
                        }
                        if (i4 != 0) {
                            textPaint2.baselineShift -= pl.M(6.0f);
                        } else if ((A & 128) != 0) {
                            textPaint2.baselineShift = pl.M(2.0f) + textPaint2.baselineShift;
                        }
                        textPaint2.setColor(i2);
                        sparseArray5.put(i7, textPaint2);
                    }
                    textPaint2.setTextSize(M8 + M9);
                    return textPaint2;
                }
                sparseArray = axVar.n;
                M8 = pl.M(12.0f);
                i2 = wtb.w0(null, wtb.G6, false);
            }
            sparseArray5 = sparseArray;
            i = 0;
            i4 = A & 256;
            if (i4 == 0) {
            }
            M8 -= pl.M(4.0f);
            if (sparseArray5 == null) {
            }
        }
        i2 = w0;
        i = 0;
        i4 = A & 256;
        if (i4 == 0) {
        }
        M8 -= pl.M(4.0f);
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
        return (pageBlock instanceof ix) || (pageBlock instanceof kx);
    }

    public static /* synthetic */ WindowInsets J(WindowInsets windowInsets) {
        return Build.VERSION.SDK_INT >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets();
    }

    public static boolean M(gx gxVar) {
        boolean z;
        TL_iv.PageBlock w = w(gxVar.a);
        if (w instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                return true;
            }
        } else if (w instanceof gx) {
            gx gxVar2 = (gx) w;
            TL_iv.PageBlock w2 = w(gxVar2.b);
            if (w2 instanceof TL_iv.pageBlockDetails) {
                TL_iv.pageBlockDetails pageblockdetails2 = (TL_iv.pageBlockDetails) w2;
                if (!pageblockdetails2.open) {
                    pageblockdetails2.open = true;
                    z = true;
                    if (!M(gxVar2) || z) {
                        return true;
                    }
                }
            }
            z = false;
            if (!M(gxVar2)) {
            }
            return true;
        }
        return false;
    }

    public static void R(tm5 tm5Var) {
        if (tm5Var.b == null && tm5Var.f == null) {
            return;
        }
        View view = tm5Var.f;
        tm5Var.c.e(true);
        tm5Var.b = null;
        tm5Var.d = null;
        tm5Var.f = null;
        if (view != null) {
            view.invalidate();
        }
    }

    public static void c(String str, int i, FrameLayout frameLayout, fx fxVar, stb stbVar) {
        String r = pw0.r(str);
        long e = ygc.h(i).e();
        dda.B(i).q0(bda.a(e, r));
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
        es7.f(i).k(es7.H1, new u87(i, tL_message, false, false));
        new c41(frameLayout, stbVar).Q(R.raw.saved_messages, 36, pl.P2(qf6.M0(2131742481, null), -1, 0, new wt((Object) fxVar, e, (byte) 0), null)).k(true);
    }

    public static void e0(tm5 tm5Var) {
        TextPaint textPaint = o1;
        if (textPaint != null) {
            textPaint.setColor(wtb.w0(null, wtb.G6, false));
        }
        TextPaint textPaint2 = p1;
        if (textPaint2 != null) {
            textPaint2.setColor(wtb.w0(null, wtb.G6, false));
        }
        TextPaint textPaint3 = i1;
        if (textPaint3 != null) {
            textPaint3.setColor(wtb.w0(null, wtb.G6, false));
        }
        TextPaint textPaint4 = k1;
        if (textPaint4 != null) {
            textPaint4.setColor(wtb.w0(null, wtb.G6, false));
        }
        TextPaint textPaint5 = l1;
        if (textPaint5 != null) {
            textPaint5.setColor(-1);
        }
        TextPaint textPaint6 = m1;
        if (textPaint6 != null) {
            textPaint6.setColor(wtb.w0(null, wtb.G6, false));
        }
        TextPaint textPaint7 = n1;
        if (textPaint7 != null) {
            textPaint7.setColor(wtb.w0(null, wtb.y6, false));
        }
        TextPaint textPaint8 = j1;
        if (textPaint8 != null) {
            textPaint8.setColor(wtb.w0(null, wtb.y6, false));
        }
        o(tm5Var, true);
        ax axVar = h1;
        ax.a(tm5Var, axVar.d);
        ax.a(tm5Var, axVar.e);
        ax.a(tm5Var, axVar.g);
        ax.a(tm5Var, axVar.f);
        ax.a(tm5Var, axVar.h);
        ax.a(tm5Var, axVar.i);
        ax.a(tm5Var, axVar.j);
        ax.a(tm5Var, axVar.k);
        ax.a(tm5Var, axVar.l);
        ax.a(tm5Var, axVar.m);
        ax.a(tm5Var, axVar.n);
        ax.a(tm5Var, axVar.t);
        ax.a(tm5Var, axVar.s);
        ax.a(tm5Var, axVar.q);
        ax.a(tm5Var, axVar.r);
        ax.a(tm5Var, axVar.u);
        ax.a(tm5Var, axVar.w);
        ax.a(tm5Var, axVar.x);
        ax.a(tm5Var, axVar.b);
        ax.a(tm5Var, axVar.c);
        ax.a(tm5Var, axVar.o);
        ax.a(tm5Var, axVar.p);
        ax.a(tm5Var, axVar.v);
        ax.a(tm5Var, axVar.y);
        ax.a(tm5Var, axVar.z);
        ax.a(tm5Var, axVar.A);
    }

    public static SpannableStringBuilder f(int i, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
        }
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) qf6.M0(i, null));
        return spannableStringBuilder;
    }

    public static CharSequence g(tm5 tm5Var, qx qxVar, ow owVar) {
        StaticLayout staticLayout;
        if (owVar == null || (staticLayout = owVar.d) == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = owVar.E;
        if (spannableStringBuilder != null) {
            return spannableStringBuilder;
        }
        CharSequence text = staticLayout.getText();
        if (!(text instanceof Spannable)) {
            return text;
        }
        Spannable spannable = (Spannable) text;
        nrb[] nrbVarArr = (nrb[]) spannable.getSpans(0, spannable.length(), nrb.class);
        CharSequence charSequence = text;
        if (nrbVarArr != null) {
            charSequence = text;
            if (nrbVarArr.length != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannable);
                for (nrb nrbVar : nrbVarArr) {
                    int spanStart = spannableStringBuilder2.getSpanStart(nrbVar);
                    int spanEnd = spannableStringBuilder2.getSpanEnd(nrbVar);
                    if (spanStart >= 0 && spanEnd > spanStart) {
                        spannableStringBuilder2.setSpan(new cl(tm5Var, qxVar, nrbVar, (byte) 1), spanStart, spanEnd, 33);
                    }
                }
                owVar.E = spannableStringBuilder2;
                charSequence = spannableStringBuilder2;
            }
        }
        return charSequence;
    }

    public static TL_iv.PageBlock h0(TL_iv.PageBlock pageBlock, gx gxVar) {
        if (pageBlock instanceof ix) {
            ix ixVar = (ix) pageBlock;
            ix ixVar2 = new ix();
            ixVar2.a = ixVar.a;
            ixVar2.b = ixVar.b;
            ixVar2.c = ixVar.c;
            ixVar2.d = h0(ixVar.d, gxVar);
            return ixVar2;
        }
        if (!(pageBlock instanceof kx)) {
            return gxVar;
        }
        kx kxVar = (kx) pageBlock;
        kx kxVar2 = new kx();
        kxVar2.a = kxVar.a;
        kxVar2.b = kxVar.b;
        kxVar2.c = kxVar.c;
        kxVar2.d = h0(kxVar.d, gxVar);
        return kxVar2;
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
        r8 = ((fva) r8).getBounds();
        r17.addRect(r8.left, r8.top, r8.right, r8.bottom, android.graphics.Path.Direction.CW);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01b2, code lost:
    
        r17.computeBounds(new android.graphics.RectF(), false);
        r0 = (float) java.lang.Math.sqrt((r0.height() * r0.height()) + (r0.width() * r0.width()));
        ((fva) r29.J.get(0)).q = new yt(r28, r29);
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
        ((fva) r8).k(r6, r4, r0, false);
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
    public static boolean i(tm5 tm5Var, qx qxVar, MotionEvent motionEvent, View view, ow owVar, int i, int i2) {
        zrb zrbVar;
        o oVar;
        Object obj;
        o oVar2;
        byte b;
        zrb zrbVar2;
        qsb[] qsbVarArr;
        boolean z = ((o) tm5Var).w0 == null;
        la6 la6Var = tm5Var.c;
        if (!z || view == null) {
            return false;
        }
        o oVar3 = (o) tm5Var;
        if (view.getTag() == null || view.getTag() != "bottomSheet" || (zrbVar = oVar3.R0) == null) {
            zrbVar = oVar3.Q0;
        }
        if (zrbVar != null && !zrbVar.e0(view)) {
            return false;
        }
        tm5Var.f = view;
        if (owVar != null) {
            StaticLayout staticLayout = owVar.d;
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
                    tm5Var.d = owVar;
                    tm5Var.e = i2;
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
                                nrb[] nrbVarArr = (nrb[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, nrb.class);
                                if (nrbVarArr == null || nrbVarArr.length <= 0) {
                                    oVar = oVar3;
                                    obj = "bottomSheet";
                                } else {
                                    nrb nrbVar = nrbVarArr[0];
                                    int spanStart = spannable.getSpanStart(nrbVar);
                                    oVar = oVar3;
                                    obj = "bottomSheet";
                                    int spanEnd = spannable.getSpanEnd(nrbVar);
                                    int i6 = 1;
                                    while (i6 < nrbVarArr.length) {
                                        try {
                                            nrb nrbVar2 = nrbVarArr[i6];
                                            nrb[] nrbVarArr2 = nrbVarArr;
                                            int spanStart2 = spannable.getSpanStart(nrbVar2);
                                            int i7 = i6;
                                            int spanEnd2 = spannable.getSpanEnd(nrbVar2);
                                            if (spanStart > spanStart2 || spanEnd2 > spanEnd) {
                                                spanStart = spanStart2;
                                                nrbVar = nrbVar2;
                                                spanEnd = spanEnd2;
                                            }
                                            i6 = i7 + 1;
                                            nrbVarArr = nrbVarArr2;
                                        } catch (Exception e) {
                                            e = e;
                                            ve4.g(e, true);
                                            if (motionEvent.getAction() == 0) {
                                            }
                                            b = 1;
                                            if (motionEvent.getAction() != 0) {
                                            }
                                            if (view instanceof bv) {
                                            }
                                        }
                                    }
                                    pa6 pa6Var = tm5Var.b;
                                    if (pa6Var != null) {
                                        if (pa6Var.i != nrbVar) {
                                            la6Var.l(pa6Var, true);
                                        }
                                    }
                                    pa6 pa6Var2 = new pa6(nrbVar, null, f3, y, 0);
                                    tm5Var.b = pa6Var2;
                                    pa6Var2.d(wtb.w0(null, wtb.K6, false) & 872415231);
                                    la6Var.a(tm5Var.b, tm5Var.d);
                                    try {
                                        ea6 b2 = tm5Var.b.b();
                                        b2.d(staticLayout, spanStart, 0.0f);
                                        TextPaint textPaint = nrbVar.a;
                                        int i8 = textPaint != null ? textPaint.baselineShift : 0;
                                        b2.o = i8 != 0 ? i8 + pl.M(i8 > 0 ? 5.0f : -2.0f) : 0;
                                        staticLayout.getSelectionPath(spanStart, spanEnd, b2);
                                        view.invalidate();
                                    } catch (Exception e2) {
                                        ve4.g(e2, true);
                                    }
                                }
                                ArrayList arrayList = owVar.J;
                                if (arrayList != null && !arrayList.isEmpty() && (qsbVarArr = (qsb[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, qsb.class)) != null) {
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= qsbVarArr.length) {
                                            break;
                                        }
                                        if (qsbVarArr[i9].b()) {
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
                    pa6 pa6Var3 = tm5Var.b;
                    if (pa6Var3 != null) {
                        tm5Var.a(qxVar, (nrb) pa6Var3.i);
                        R(tm5Var);
                    }
                } else if (motionEvent.getAction() == 3) {
                    m8 m8Var = tm5Var.I;
                    if (m8Var != null) {
                    }
                    R(tm5Var);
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
                        oVar2.N0 = new nw(oVar2, b);
                    }
                    if (view.getTag() == null || view.getTag() != obj || (zrbVar2 = oVar2.R0) == null) {
                        oVar2.Q0.j0(view, (int) x2, (int) y2);
                    } else {
                        zrbVar2.j0(view, (int) x2, (int) y2);
                    }
                    oVar2.g0.postDelayed(oVar2.N0, ViewConfiguration.getTapTimeout());
                    if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                        oVar2.h();
                    }
                    if (view instanceof bv) {
                        if (tm5Var.d != null) {
                            return b;
                        }
                        return false;
                    }
                    if (tm5Var.b != null) {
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
            if (view instanceof bv) {
            }
        }
        oVar = oVar3;
        obj = "bottomSheet";
        if (motionEvent.getAction() == 0) {
        }
        b = 1;
        if (motionEvent.getAction() != 0) {
        }
        if (view instanceof bv) {
        }
    }

    public static ow m(tm5 tm5Var, View view, CharSequence charSequence, TL_iv.RichText richText, int i, int i2, TL_iv.PageBlock pageBlock, qx qxVar) {
        return n(tm5Var, view, charSequence, richText, i, i2, pageBlock, Layout.Alignment.ALIGN_NORMAL, 0, qxVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:51|(3:52|53|(3:57|(3:(2:61|62)(2:64|65)|63|58)|66))|68|(2:69|70)|(11:74|75|76|(5:79|(1:81)(1:91)|(3:(1:84)(1:88)|85|86)(2:89|90)|87|77)|92|93|94|95|(7:99|100|101|(5:104|(1:106)(1:116)|(3:(1:109)(1:113)|110|111)(2:114|115)|112|102)|117|118|119)|152|119)|157|94|95|(8:97|99|100|101|(1:102)|117|118|119)|152|119) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x039a A[Catch: Exception -> 0x03d0, TryCatch #0 {Exception -> 0x03d0, blocks: (B:101:0x0394, B:102:0x0397, B:104:0x039a, B:106:0x03af, B:110:0x03bc, B:112:0x03c4, B:118:0x03cc), top: B:100:0x0394 }] */
    /* JADX WARN: Type inference failed for: r10v13, types: [android.text.Spanned, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.graphics.Path, ea6] */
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
    /* JADX WARN: Type inference failed for: r9v11, types: [android.graphics.Path, ea6] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ow n(tm5 tm5Var, View view, CharSequence charSequence, TL_iv.RichText richText, int i, int i2, TL_iv.PageBlock pageBlock, Layout.Alignment alignment, int i3, qx qxVar) {
        tm5 tm5Var2;
        CharSequence z;
        TL_iv.RichText richText2;
        TL_iv.PageBlock pageBlock2;
        TextPaint B;
        ?? r4;
        int i4;
        CharSequence charSequence2;
        StaticLayout staticLayout;
        ?? r12;
        ea6 ea6Var;
        ea6 ea6Var2;
        View view2;
        TL_iv.RichText richText3;
        TL_iv.PageBlock pageBlock3;
        int i5;
        int i6;
        ?? r13;
        ?? r9;
        lrb[] lrbVarArr;
        int i7;
        rrb[] rrbVarArr;
        qx qxVar2;
        if (charSequence != null || (richText != null && !(richText instanceof TL_iv.textEmpty))) {
            int M = i < 0 ? pl.M(10.0f) : i;
            if (charSequence != null) {
                tm5Var2 = tm5Var;
                richText2 = richText;
                z = charSequence;
                pageBlock2 = pageBlock;
            } else {
                tm5Var2 = tm5Var;
                z = z(tm5Var2, qxVar != null ? qxVar.F : null, view, richText, richText, pageBlock, M);
                richText2 = richText;
                pageBlock2 = pageBlock;
            }
            if (!TextUtils.isEmpty(z)) {
                int M2 = pl.M(mka.U0 - 16);
                if ((pageBlock2 instanceof TL_iv.pageBlockEmbedPost) && richText2 == null) {
                    if (((TL_iv.pageBlockEmbedPost) pageBlock2).author == charSequence) {
                        if (i1 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            i1 = textPaint;
                            ((o) tm5Var2).getClass();
                            textPaint.setColor(wtb.w0(null, wtb.G6, false));
                        }
                        i1.setTextSize(pl.M(15.0f) + M2);
                        B = i1;
                    } else {
                        if (j1 == null) {
                            TextPaint textPaint2 = new TextPaint(1);
                            j1 = textPaint2;
                            ((o) tm5Var2).getClass();
                            textPaint2.setColor(wtb.w0(null, wtb.y6, false));
                        }
                        j1.setTextSize(pl.M(14.0f) + M2);
                        B = j1;
                    }
                } else if (pageBlock2 instanceof TL_iv.pageBlockChannel) {
                    if (k1 == null) {
                        TextPaint textPaint3 = new TextPaint(1);
                        k1 = textPaint3;
                        TextPaint h = ep9.h(textPaint3, 1);
                        l1 = h;
                        h.setTypeface(pl.o());
                    }
                    TextPaint textPaint4 = k1;
                    ((o) tm5Var2).getClass();
                    textPaint4.setColor(wtb.w0(null, wtb.G6, false));
                    k1.setTextSize(pl.M(15.0f));
                    l1.setColor(-1);
                    l1.setTextSize(pl.M(15.0f));
                    B = (qxVar == null || qxVar.G == null) ? k1 : l1;
                } else if (pageBlock2 instanceof mx) {
                    mx mxVar = (mx) pageBlock2;
                    if (charSequence == mxVar.a.articles.get(mxVar.b).title) {
                        if (m1 == null) {
                            TextPaint textPaint5 = new TextPaint(1);
                            m1 = textPaint5;
                            textPaint5.setTypeface(pl.o());
                        }
                        TextPaint textPaint6 = m1;
                        ((o) tm5Var2).getClass();
                        textPaint6.setColor(wtb.w0(null, wtb.G6, false));
                        m1.setTextSize(pl.M(15.0f) + M2);
                        B = m1;
                    } else {
                        TextPaint textPaint7 = n1;
                        if (textPaint7 == null) {
                            textPaint7 = new TextPaint(1);
                            n1 = textPaint7;
                        }
                        ((o) tm5Var2).getClass();
                        textPaint7.setColor(wtb.w0(null, wtb.y6, false));
                        n1.setTextSize(pl.M(14.0f) + M2);
                        B = n1;
                    }
                } else if (!I(pageBlock2) || charSequence == null) {
                    B = B(tm5Var2, richText2, richText2, pageBlock2);
                } else {
                    if (o1 == null) {
                        TextPaint textPaint8 = new TextPaint(1);
                        o1 = textPaint8;
                        ((o) tm5Var2).getClass();
                        textPaint8.setColor(wtb.w0(null, wtb.G6, false));
                    }
                    if (p1 == null) {
                        TextPaint textPaint9 = new TextPaint(1);
                        p1 = textPaint9;
                        ((o) tm5Var2).getClass();
                        textPaint9.setColor(wtb.w0(null, wtb.G6, false));
                    }
                    o1.setTextSize(pl.M(19.0f) + M2);
                    p1.setTextSize(pl.M(16.0f) + M2);
                    B = (!(pageBlock2 instanceof ix) || ((ix) pageBlock2).c.a.ordered) ? p1 : o1;
                }
                CharSequence m = tx3.m(z, B.getFontMetricsInt(), false, null, 2);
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
                        staticLayout = new StaticLayout(charSequence2, textPaint10, M, alignment, 1.0f, pl.M(4.0f), false);
                    }
                    r12 = staticLayout;
                    m = charSequence2;
                } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                    i4 = 1;
                    TextPaint textPaint11 = B;
                    r4 = 0;
                    r12 = g6b.c(m, textPaint11, M, Layout.Alignment.ALIGN_CENTER, 0.0f, TextUtils.TruncateAt.END, M, i3, true);
                } else {
                    TextPaint textPaint12 = B;
                    r4 = 0;
                    i4 = 1;
                    r12 = g6b.c(m, textPaint12, M, alignment, pl.M(4.0f), TextUtils.TruncateAt.END, M, i3, true);
                }
                if (r12 != 0) {
                    CharSequence text = r12.getText();
                    if (i2 >= 0 && !tm5Var2.F.isEmpty() && tm5Var2.G != null && (qxVar2 = ((o) tm5Var2).v0[r4].c) != null) {
                        String lowerCase = m.toString().toLowerCase();
                        int i8 = r4;
                        while (true) {
                            int indexOf = lowerCase.indexOf(tm5Var2.G, i8);
                            if (indexOf < 0) {
                                break;
                            }
                            int length = tm5Var2.G.length() + indexOf;
                            if (indexOf == 0 || pl.K1(lowerCase.charAt(indexOf - 1))) {
                                qxVar2.E.put(tm5Var2.G + pageBlock2 + richText2 + indexOf, Integer.valueOf(r12.getLineTop(r12.getLineForOffset(indexOf)) + i2));
                            }
                            i8 = length;
                        }
                    }
                    boolean z2 = text instanceof Spanned;
                    if (z2) {
                        ?? r10 = (Spanned) text;
                        try {
                            ek[] ekVarArr = (ek[]) r10.getSpans(r4, r10.length(), ek.class);
                            int lineCount = r12.getLineCount();
                            if (ekVarArr != null && ekVarArr.length > 0) {
                                for (int i9 = r4; i9 < ekVarArr.length; i9++) {
                                    if (lineCount <= i4) {
                                        qxVar.n.put(ekVarArr[i9].a, Integer.valueOf(i2));
                                    } else {
                                        HashMap hashMap = qxVar.n;
                                        ek ekVar = ekVarArr[i9];
                                        hashMap.put(ekVar.a, Integer.valueOf(i2 + r12.getLineTop(r12.getLineForOffset(r10.getSpanStart(ekVar)))));
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                        try {
                            rrbVarArr = (rrb[]) r10.getSpans(r4, r10.length(), rrb.class);
                        } catch (Exception unused2) {
                        }
                        if (rrbVarArr != null && rrbVarArr.length > 0) {
                            r13 = new ea6(i4);
                            try {
                                r13.n = r4;
                                for (int i10 = r4; i10 < rrbVarArr.length; i10++) {
                                    int spanStart = r10.getSpanStart(rrbVarArr[i10]);
                                    int spanEnd = r10.getSpanEnd(rrbVarArr[i10]);
                                    r13.d(r12, spanStart, 0.0f);
                                    TextPaint textPaint13 = rrbVarArr[i10].a;
                                    int i11 = textPaint13 != null ? textPaint13.baselineShift : r4;
                                    r13.o = i11 != 0 ? i11 + pl.M(i11 > 0 ? 5.0f : -2.0f) : r4;
                                    r12.getSelectionPath(spanStart, spanEnd, r13);
                                }
                                r13.n = i4;
                            } catch (Exception unused3) {
                            }
                            lrbVarArr = (lrb[]) r10.getSpans(r4, r10.length(), lrb.class);
                            if (lrbVarArr != null && lrbVarArr.length > 0) {
                                r9 = new ea6(i4);
                                try {
                                    r9.n = r4;
                                    for (i7 = r4; i7 < lrbVarArr.length; i7++) {
                                        int spanStart2 = r10.getSpanStart(lrbVarArr[i7]);
                                        int spanEnd2 = r10.getSpanEnd(lrbVarArr[i7]);
                                        r9.d(r12, spanStart2, 0.0f);
                                        TextPaint textPaint14 = lrbVarArr[i7].a;
                                        int i12 = textPaint14 != null ? textPaint14.baselineShift : 0;
                                        r9.o = i12 != 0 ? i12 + pl.M(i12 > 0 ? 5.0f : -2.0f) : 0;
                                        r12.getSelectionPath(spanStart2, spanEnd2, r9);
                                    }
                                    r9.n = i4;
                                } catch (Exception unused4) {
                                }
                                ea6Var = r9;
                                ea6Var2 = r13;
                            }
                            r9 = 0;
                            ea6Var = r9;
                            ea6Var2 = r13;
                        }
                        r13 = 0;
                        lrbVarArr = (lrb[]) r10.getSpans(r4, r10.length(), lrb.class);
                        if (lrbVarArr != null) {
                            r9 = new ea6(i4);
                            r9.n = r4;
                            while (i7 < lrbVarArr.length) {
                            }
                            r9.n = i4;
                            ea6Var = r9;
                            ea6Var2 = r13;
                        }
                        r9 = 0;
                        ea6Var = r9;
                        ea6Var2 = r13;
                    } else {
                        ea6Var = null;
                        ea6Var2 = null;
                    }
                    ow owVar = new ow(tm5Var2);
                    owVar.d = r12;
                    owVar.e = ea6Var2;
                    owVar.f = ea6Var;
                    owVar.n = pageBlock2;
                    owVar.r = richText2;
                    owVar.K = new Stack();
                    owVar.J = new ArrayList();
                    owVar.L = new AtomicReference();
                    if (z2) {
                        richText3 = richText;
                        pageBlock3 = pageBlock;
                        i5 = i4;
                        i6 = 0;
                        view2 = view;
                        fva.a(view2, r12, -1, -1, (Spanned) text, owVar.K, owVar.J, null);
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
                            int i13 = i6;
                            while (i13 < arrayList.size()) {
                                ow owVar2 = (ow) arrayList.get(i13);
                                if (owVar2.n != pageBlock3 || (richText3 != null && owVar2.r == richText3)) {
                                    owVar2.h(view2);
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
                            arrayList.add(owVar);
                        }
                        if (view2.isAttachedToWindow()) {
                            owVar.k(view2);
                        }
                    }
                    return owVar;
                }
            }
        }
        return null;
    }

    public static void o(tm5 tm5Var, boolean z) {
        if (s1 == null) {
            s1 = new Paint();
            r1 = new Paint();
            Paint paint = new Paint(1);
            u1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            u1.setStrokeWidth(pl.M(1.0f));
            Paint paint2 = new Paint();
            v1 = paint2;
            paint2.setStyle(style);
            v1.setStrokeWidth(pl.M(1.0f) / 2.0f);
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
        int w0 = wtb.w0(null, wtb.d6, false);
        A1.setColor(a10.z((float) Color.blue(w0), 0.0722f, (((float) Color.green(w0)) * 0.7152f) + (((float) Color.red(w0)) * 0.2126f), 255.0f) <= 0.705f ? -3041234 : -6551);
        Paint paint3 = z1;
        int i = wtb.K6;
        paint3.setColor(wtb.w0(null, i, false) & 872415231);
        z1.setPathEffect(ea6.c());
        y1.setColor(wtb.w0(null, i, false) & 872415231);
        y1.setPathEffect(ea6.c());
        Paint paint4 = v1;
        int i2 = wtb.k6;
        paint4.setColor(wtb.w0(null, i2, false));
        u1.setColor(wtb.w0(null, i2, false));
        q1.setColor(251658240);
        t1.setColor(wtb.w0(null, wtb.d7, false));
        B1.setColor(wtb.w0(null, i, false) & 872415231);
        B1.setPathEffect(ea6.c());
        int w02 = wtb.w0(null, wtb.M6, false);
        int red = Color.red(w02);
        int green = Color.green(w02);
        int blue = Color.blue(w02);
        x1.setColor(Color.argb(20, red, green, blue));
        w1.setColor(Color.argb(34, red, green, blue));
        int w03 = wtb.w0(null, i, false);
        r1.setColor(Color.argb(20, Color.red(w03), Color.green(w03), Color.blue(w03)));
        s1.setColor(wtb.w0(null, wtb.Ld, false));
    }

    public static void r(Canvas canvas, tm5 tm5Var, TL_iv.PageBlock pageBlock, int i) {
        if (pageBlock == null || tm5Var == null || s1 == null) {
            return;
        }
        int i2 = 0;
        int M = i - (pageBlock.bottom ? pl.M(6.0f) : 0);
        int i3 = pageBlock.quoteLevels;
        if (i3 == 0) {
            if (pageBlock.level > 0) {
                canvas.drawRect(pl.M(18.0f), 0.0f, pl.M(2.0f) + r0, M, s1);
                return;
            }
            return;
        }
        while (i3 != 0) {
            if ((i3 & 1) != 0) {
                canvas.drawRect(pl.M((i2 * 14) + 18), 0.0f, pl.M(2.0f) + r0, M, s1);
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
    public static void s(tm5 tm5Var, Canvas canvas, yrb yrbVar, int i) {
        zrb zrbVar;
        View view = (View) yrbVar;
        o oVar = (o) tm5Var;
        if (view != null) {
            oVar.getClass();
            if (view.getTag() != null) {
                if (view.getTag() == "bottomSheet") {
                    zrbVar = oVar.R0;
                }
            }
        }
        zrbVar = oVar.Q0;
        if (zrbVar != null) {
            zrbVar.Y(canvas, yrbVar, i);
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
        wb9 wb9Var;
        if (!(view instanceof kv)) {
            return (!(view instanceof nv) || (wb9Var = ((nv) view).d) == null) ? view : v(wb9Var.a);
        }
        wb9 wb9Var2 = ((kv) view).d;
        return wb9Var2 != null ? v(wb9Var2.a) : view;
    }

    public static TL_iv.PageBlock w(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof ix) {
            TL_iv.PageBlock pageBlock2 = ((ix) pageBlock).d;
            return pageBlock2 != null ? w(pageBlock2) : pageBlock2;
        }
        if (!(pageBlock instanceof kx)) {
            return pageBlock;
        }
        TL_iv.PageBlock pageBlock3 = ((kx) pageBlock).d;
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

    public static CharSequence z(tm5 tm5Var, TLRPC.WebPage webPage, View view, TL_iv.RichText richText, TL_iv.RichText richText2, TL_iv.PageBlock pageBlock, int i) {
        TextPaint B;
        if (richText2 == null) {
            return null;
        }
        if (richText2 instanceof TL_iv.textFixed) {
            return z(tm5Var, webPage, view, richText, ((TL_iv.textFixed) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textItalic) {
            return z(tm5Var, webPage, view, richText, ((TL_iv.textItalic) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textBold) {
            return z(tm5Var, webPage, view, richText, ((TL_iv.textBold) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textUnderline) {
            return z(tm5Var, webPage, view, richText, ((TL_iv.textUnderline) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textStrike) {
            return z(tm5Var, webPage, view, richText, ((TL_iv.textStrike) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textEmail) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z(tm5Var, webPage, view, richText, ((TL_iv.textEmail) richText2).text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class);
            if (spannableStringBuilder.length() != 0) {
                spannableStringBuilder.setSpan(new nrb((metricAffectingSpanArr == null || metricAffectingSpanArr.length == 0) ? B(tm5Var, richText, richText2, pageBlock) : null, "mailto:" + C(richText2)), 0, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = 0;
        if (richText2 instanceof TL_iv.textUrl) {
            TL_iv.textUrl texturl = (TL_iv.textUrl) richText2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z(tm5Var, webPage, view, richText, texturl.text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr2 = (MetricAffectingSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), MetricAffectingSpan.class);
            B = (metricAffectingSpanArr2 == null || metricAffectingSpanArr2.length == 0) ? B(tm5Var, richText, richText2, pageBlock) : null;
            Object rrbVar = texturl.webpage_id != 0 ? new rrb(B, C(richText2)) : new nrb(B, C(richText2));
            if (spannableStringBuilder2.length() != 0) {
                spannableStringBuilder2.setSpan(rrbVar, 0, spannableStringBuilder2.length(), 33);
            }
            return spannableStringBuilder2;
        }
        if (richText2 instanceof TL_iv.textPlain) {
            return ((TL_iv.textPlain) richText2).text;
        }
        if (richText2 instanceof TL_iv.textAnchor) {
            TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText2;
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(z(tm5Var, webPage, view, richText, textanchor.text, pageBlock, i));
            String str = textanchor.name;
            ek ekVar = new ek();
            ekVar.a = str.toLowerCase();
            spannableStringBuilder3.setSpan(ekVar, 0, spannableStringBuilder3.length(), 17);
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
                        spannableStringBuilder4.setSpan(new bsb(), spannableStringBuilder4.length() - i2, spannableStringBuilder4.length(), 33);
                    }
                    int i5 = i3;
                    int i6 = i2;
                    CharSequence z = z(tm5Var, webPage, view, richText, richText3, pageBlock, i);
                    int A = A(x);
                    int length = spannableStringBuilder4.length();
                    spannableStringBuilder4.append(z);
                    if (A != 0 && !(z instanceof SpannableStringBuilder)) {
                        if ((A & 8) != 0 || (A & 512) != 0) {
                            String C = C(richText3);
                            if (C == null) {
                                C = C(richText);
                            }
                            Object rrbVar2 = (A & 512) != 0 ? new rrb(B(tm5Var, richText, x, pageBlock), C) : new nrb(B(tm5Var, richText, x, pageBlock), C);
                            if (length != spannableStringBuilder4.length()) {
                                spannableStringBuilder4.setSpan(rrbVar2, length, spannableStringBuilder4.length(), 33);
                            }
                        } else if (length != spannableStringBuilder4.length()) {
                            TextPaint B2 = B(tm5Var, richText, x, pageBlock);
                            mrb mrbVar = new mrb();
                            mrbVar.a = B2;
                            spannableStringBuilder4.setSpan(mrbVar, length, spannableStringBuilder4.length(), 33);
                        }
                    }
                    if (i4 != 0 && i5 != size - 1) {
                        spannableStringBuilder4.append((CharSequence) " ");
                        spannableStringBuilder4.setSpan(new bsb(), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    i3 = i5 + 1;
                    i2 = i6;
                    c = '\n';
                    j = 0;
                }
                return spannableStringBuilder4;
            }
            if (richText2 instanceof TL_iv.textSubscript) {
                return z(tm5Var, webPage, view, richText, ((TL_iv.textSubscript) richText2).text, pageBlock, i);
            }
            if (richText2 instanceof TL_iv.textSuperscript) {
                return z(tm5Var, webPage, view, richText, ((TL_iv.textSuperscript) richText2).text, pageBlock, i);
            }
            if (richText2 instanceof TL_iv.textMarked) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(z(tm5Var, webPage, view, richText, ((TL_iv.textMarked) richText2).text, pageBlock, i));
                MetricAffectingSpan[] metricAffectingSpanArr3 = (MetricAffectingSpan[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), MetricAffectingSpan.class);
                if (spannableStringBuilder5.length() != 0) {
                    B = (metricAffectingSpanArr3 == null || metricAffectingSpanArr3.length == 0) ? B(tm5Var, richText, richText2, pageBlock) : null;
                    lrb lrbVar = new lrb();
                    lrbVar.a = B;
                    spannableStringBuilder5.setSpan(lrbVar, 0, spannableStringBuilder5.length(), 33);
                }
                return spannableStringBuilder5;
            }
            if (richText2 instanceof TL_iv.textSpoiler) {
                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(z(tm5Var, webPage, view, richText, ((TL_iv.textSpoiler) richText2).text, pageBlock, i));
                if (spannableStringBuilder6.length() != 0) {
                    psb psbVar = new psb();
                    psbVar.a |= 256;
                    spannableStringBuilder6.setSpan(new qsb(psbVar, 0), 0, spannableStringBuilder6.length(), 33);
                }
                return spannableStringBuilder6;
            }
            if (richText2 instanceof TL_iv.textPhone) {
                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(z(tm5Var, webPage, view, richText, ((TL_iv.textPhone) richText2).text, pageBlock, i));
                MetricAffectingSpan[] metricAffectingSpanArr4 = (MetricAffectingSpan[]) spannableStringBuilder7.getSpans(0, spannableStringBuilder7.length(), MetricAffectingSpan.class);
                if (spannableStringBuilder7.length() != 0) {
                    spannableStringBuilder7.setSpan(new nrb((metricAffectingSpanArr4 == null || metricAffectingSpanArr4.length == 0) ? B(tm5Var, richText, richText2, pageBlock) : null, "tel:" + C(richText2)), 0, spannableStringBuilder7.length(), 33);
                }
                return spannableStringBuilder7;
            }
            if (richText2 instanceof TL_iv.textImage) {
                TL_iv.textImage textimage = (TL_iv.textImage) richText2;
                TLRPC.Document a = px.a(webPage, textimage.document_id);
                TLRPC.Photo e = px.e(webPage, textimage.photo_id);
                if (a != null) {
                    SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("*");
                    int M = pl.M(textimage.w);
                    int M2 = pl.M(textimage.h);
                    int abs = Math.abs(i);
                    if (M > abs) {
                        M2 = (int) (M2 * (abs / M));
                        M = abs;
                    }
                    if (view != null) {
                        int i7 = wtb.d6;
                        ((o) tm5Var).getClass();
                        boolean z2 = pl.B(wtb.w0(null, i7, false)) <= 0.705f;
                        krb krbVar = new krb();
                        Locale locale = Locale.US;
                        String str2 = M + "_" + M2 + "_i";
                        krbVar.b = M;
                        krbVar.c = M2;
                        boolean z3 = z2;
                        ImageReceiver imageReceiver = new ImageReceiver(view);
                        krbVar.a = imageReceiver;
                        imageReceiver.K0 = true;
                        if (z3) {
                            imageReceiver.h1 = new knb((byte) 9);
                        }
                        imageReceiver.Z(er5.b(a), str2, er5.c(qe4.x(a.thumbs, 90, false, null, false), a), str2, null, -1L, null, webPage, 1);
                        spannableStringBuilder8.setSpan(krbVar, 0, spannableStringBuilder8.length(), 33);
                    }
                    return spannableStringBuilder8;
                }
                if (e instanceof i4d) {
                    i4d i4dVar = (i4d) e;
                    SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder("*");
                    int M3 = pl.M(textimage.w);
                    int M4 = pl.M(textimage.h);
                    int abs2 = Math.abs(i);
                    if (M3 > abs2) {
                        M4 = (int) (M4 * (abs2 / M3));
                        M3 = abs2;
                    }
                    if (view != null) {
                        krb krbVar2 = new krb();
                        krbVar2.b = M3;
                        krbVar2.c = M4;
                        ImageReceiver imageReceiver2 = new ImageReceiver(view);
                        krbVar2.a = imageReceiver2;
                        imageReceiver2.K0 = true;
                        j4d.g(i4dVar, imageReceiver2, new sc((byte) 10));
                        spannableStringBuilder9.setSpan(krbVar2, 0, spannableStringBuilder9.length(), 33);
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
                    o36 a2 = o36.a(textmath.source, pl.M(20.0f), true);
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
                    int i10 = wtb.G6;
                    ((o) tm5Var).getClass();
                    spannableStringBuilder10.setSpan(new krb(view, bitmap, i8, i9, wtb.w0(null, i10, false), textmath.depth), 0, spannableStringBuilder10.length(), 33);
                    String str3 = textmath.source;
                    if (str3 != null && !str3.isEmpty()) {
                        spannableStringBuilder10.setSpan(new esb(textmath.source), 0, spannableStringBuilder10.length(), 33);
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
        fx fxVar = this.L;
        boolean z = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            float width = fxVar != null ? fxVar.J * fxVar.c.getWidth() : this.h0.getX();
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = r0.getMeasuredWidth() - width;
            if (fxVar != null) {
                animatorSet.playTogether(fxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<a, Float>) View.TRANSLATION_X, r0.getMeasuredWidth()), ObjectAnimator.ofFloat(this.g0, f1, r0.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / r0.getMeasuredWidth()) * measuredWidth), es7.Y3));
            animatorSet.setInterpolator(k63.h);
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
        this.v0[0].setBackgroundColor(fxVar == null ? 0 : this.m0.getColor());
        c0(-1, arrayList.get(arrayList.size() - 2), true);
        m mVar = this.v0[0];
        mVar.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        mVar.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.v0[0], (Property<m, Float>) View.TRANSLATION_X, mVar.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(k63.h);
        animatorSet2.addListener(new e(this));
        animatorSet2.start();
        ju juVar = this.i0;
        m mVar2 = this.v0[0];
        juVar.setMenuColors((mVar2 == null || !mka.r0) ? wtb.w0(null, wtb.Gl, false) : mVar2.getBackgroundColor());
        ju juVar2 = this.i0;
        m mVar3 = this.v0[0];
        juVar2.d((mVar3 == null || !mka.r0) ? wtb.w0(null, wtb.Gl, false) : mVar3.getActionBarColor(), true);
        ju juVar3 = this.i0;
        m mVar4 = this.v0[0];
        juVar3.setIsTonsite(mVar4 != null && mVar4.d());
        ju juVar4 = this.i0;
        m mVar5 = this.v0[0];
        if (mVar5 != null && mVar5.c()) {
            z = true;
        }
        juVar4.setIsLocal(z);
        this.V0 = true;
    }

    public final void E(int i) {
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.g0;
        fx fxVar = this.L;
        boolean z = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            float width = fxVar != null ? fxVar.J * fxVar.c.getWidth() : this.h0.getX();
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = r9.getMeasuredWidth() - width;
            if (fxVar != null) {
                animatorSet.playTogether(fxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<a, Float>) View.TRANSLATION_X, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(this.g0, f1, r9.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / r9.getMeasuredWidth()) * measuredWidth), es7.Y3));
            animatorSet.setInterpolator(k63.h);
            animatorSet.addListener(new f(this));
            animatorSet.start();
            this.V0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        this.v0[1].setVisibility(0);
        this.v0[1].setAlpha(1.0f);
        this.v0[1].setTranslationX(0.0f);
        this.v0[0].setBackgroundColor(fxVar == null ? 0 : this.m0.getColor());
        c0(-1, arrayList.get(i), true);
        m mVar = this.v0[0];
        mVar.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        mVar.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.v0[0], (Property<m, Float>) View.TRANSLATION_X, mVar.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(k63.h);
        animatorSet2.addListener(new g(this, i));
        animatorSet2.start();
        ju juVar = this.i0;
        m mVar2 = this.v0[0];
        juVar.setMenuColors((mVar2 == null || !mka.r0) ? wtb.w0(null, wtb.Gl, false) : mVar2.getBackgroundColor());
        ju juVar2 = this.i0;
        m mVar3 = this.v0[0];
        juVar2.d((mVar3 == null || !mka.r0) ? wtb.w0(null, wtb.Gl, false) : mVar3.getActionBarColor(), true);
        ju juVar3 = this.i0;
        m mVar4 = this.v0[0];
        juVar3.setIsTonsite(mVar4 != null && mVar4.d());
        ju juVar4 = this.i0;
        m mVar5 = this.v0[0];
        if (mVar5 != null && mVar5.c()) {
            z = true;
        }
        juVar4.setIsLocal(z);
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
                    ve4.g(e, true);
                }
            }
        }
        this.M.getWindow().clearFlags(128);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.O;
            if (i2 >= arrayList.size()) {
                this.h0.post(new lt(this, (byte) 11));
                es7.f(this.Y).k(es7.d1, new Object[0]);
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
    public final boolean L(u87 u87Var, TLRPC.TL_webPage tL_webPage, String str, String str2) {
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
        fx fxVar = this.L;
        if (fxVar == null && this.W) {
            return false;
        }
        org.telegram.ui.ActionBar.e eVar = this.N;
        if (eVar != null && (eVar.getParentLayout() instanceof ActionBarLayout)) {
            pl.v1((ActionBarLayout) this.N.getParentLayout());
        }
        if (u87Var != null) {
            tL_webPage2 = tL_webPage == null ? u87Var.k.media.webpage : tL_webPage;
            z = (tL_webPage2 == null || (page = tL_webPage2.cached_page) == null || page.local == null) ? false : true;
            for (int i = 0; i < u87Var.k.entities.size(); i++) {
                TLRPC.MessageEntity messageEntity = u87Var.k.entities.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                    try {
                        String str3 = u87Var.k.message;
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
                        ve4.g(e, true);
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
        if (fxVar == null || arrayList.isEmpty()) {
            z2 = z;
            r5 = 0;
        } else {
            z2 = z;
            r5 = 1;
        }
        if (r5 == 0) {
            arrayList.clear();
            this.h0.setTranslationX(0.0f);
            if (fxVar != null) {
                fxVar.J = 0.0f;
                fxVar.c.invalidate();
                fxVar.u();
                fxVar.r();
            }
            this.h0.setTranslationY(0.0f);
            this.v0[0].setTranslationY(0.0f);
            this.v0[0].setTranslationX(0.0f);
            this.v0[1].setTranslationX(0.0f);
            this.v0[0].setAlpha(1.0f);
            this.g0.setInnerTranslationX(0.0f);
            this.v0[0].f();
            V(pl.M(56.0f));
        }
        if (fxVar != null && pw0.R0) {
            fxVar.a.d();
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
                int i3 = u87Var != null ? u87Var.K1 : ygc.t0;
                ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getWebPage, new au((o) this, i3, tL_webPage2, u87Var, (boolean) r5, str4));
            }
        } else {
            d(r5, str2);
        }
        ju juVar = this.i0;
        if (juVar != null && r5 == 0) {
            juVar.setIsLocal(this.v0[0].c());
        }
        this.U = null;
        if (fxVar != null) {
            if (r5 == 0) {
                pl.D2(this.g0);
                fxVar.d = this.g0;
                fxVar.A();
                fxVar.c.addView(this.g0, sye.c(-1.0f, -1));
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
                ve4.g(e3, true);
                return false;
            }
        }
        this.W = true;
        this.a0 = (byte) 1;
        if (r5 == 0) {
            if (fxVar == null) {
                this.g0.setAlpha(0.0f);
                this.h0.setAlpha(0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                ArticleViewer$WindowView articleViewer$WindowView = this.g0;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, (Property<ArticleViewer$WindowView, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.h0, (Property<a, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.g0, (Property<ArticleViewer$WindowView, Float>) View.TRANSLATION_X, pl.M(56.0f), 0.0f));
                this.b0 = new lt(this, (byte) 9);
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(this.d0);
                animatorSet.addListener(new nu(this));
                this.c0 = System.currentTimeMillis();
                pl.e3(new mg2(this, animatorSet, (byte) 26));
            } else if (r5 != 0) {
                fxVar.a.e();
            } else if (!fxVar.h) {
                fxVar.q(fxVar.b);
                fxVar.o();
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
        ((LaunchActivity) this.M).u0(new cw1(bundle), false, true);
        l(false, true);
    }

    public final void O(String str, String str2, iu iuVar) {
        Activity activity = this.M;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        m mVar = this.v0[0];
        if (mVar == null || !mVar.c()) {
            P(str, str2, iuVar);
            return;
        }
        String M0 = qf6.M0(2131747496, null);
        int indexOf = M0.indexOf("%");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(M0, str));
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new URLSpan(str), indexOf, str.length() + indexOf, 33);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, this.M);
        String M02 = qf6.M0(2131747493, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M02;
        qdVar.U = spannableStringBuilder;
        qdVar.i0 = false;
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.j(qf6.M0(2131747531, null), new bu((Object) this, (Object) str, (Object) str2, (Object) iuVar, (byte) 0));
        alertDialog$Builder.o();
    }

    public final void P(String str, String str2, iu iuVar) {
        fx fxVar;
        iu iuVar2 = this.O0;
        if (iuVar2 != null) {
            iuVar2.a(false);
        }
        this.O0 = iuVar;
        if (this.H0 != 0) {
            ConnectionsManager.getInstance(this.Y).cancelRequest(this.H0, false);
            this.H0 = 0;
        }
        boolean[] zArr = new boolean[1];
        if (l11.n(this.M, str, false)) {
            if (!this.e0.isEmpty() || (fxVar = this.L) == null) {
                return;
            }
            fxVar.a(false);
            return;
        }
        cu cuVar = new cu(this, str, zArr, iuVar);
        int i = this.J0 + 1;
        this.J0 = i;
        Z(true);
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = str;
        tL_messages_getWebPage.hash = 0;
        this.H0 = ConnectionsManager.getInstance(this.Y).sendRequest(tL_messages_getWebPage, new du(this, i, iuVar, str2, cuVar, tL_messages_getWebPage));
        if (iuVar != null) {
            iuVar.b = new fj7((Object) this, i, (Object) iuVar, (byte) 5);
            iuVar.d();
        }
    }

    public final void Q() {
        TextView textView = this.D0;
        if (textView != null) {
            int i = wtb.i6;
            fg0 f0 = wtb.f0(wtb.w0(null, i, false), 2, -1);
            qub M = uub.M(i);
            textView.setBackground(f0);
            uub.j(textView, f0, null, M, null);
            uub.X(this.D0, wtb.E8, null);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.C0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            uub.h(wtb.G8, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
        ImageView imageView = this.s0;
        if (imageView != null) {
            uub.s(imageView, wtb.G6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.s0;
            int i2 = wtb.z8;
            uub.R(imageView2, wtb.f0(wtb.w0(null, i2, false), 1, -1), null, uub.M(i2), null);
        }
        ImageView imageView3 = this.t0;
        if (imageView3 != null) {
            uub.s(imageView3, wtb.G6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView4 = this.t0;
            int i3 = wtb.z8;
            uub.R(imageView4, wtb.f0(wtb.w0(null, i3, false), 1, -1), null, uub.M(i3), null);
        }
        vn vnVar = this.u0;
        if (vnVar != null) {
            uub.U(vnVar, wtb.G6, null);
        }
        ju juVar = this.i0;
        if (juVar != null) {
            m mVar = this.v0[0];
            juVar.setMenuColors((mVar == null || !mka.r0) ? wtb.w0(null, wtb.Gl, false) : mVar.getBackgroundColor());
            ju juVar2 = this.i0;
            m mVar2 = this.v0[0];
            juVar2.d((mVar2 == null || !mka.r0) ? wtb.w0(null, wtb.Gl, false) : mVar2.getActionBarColor(), true);
        }
        this.m0.setColor(wtb.w0(null, wtb.Gl, false));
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
        Point point = pl.q;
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
                    pageblockparagraph.text = j4d.d(textanchor.text, !isEmpty ? mVarArr[0].c.F.cached_page.url.toLowerCase() : mVarArr[0].c.F.url.toLowerCase(), lowerCase);
                    this.v0[0].c.getClass();
                    int I = qx.I(pageblockparagraph);
                    pd9 x = this.v0[0].c.x(null, I);
                    View view = x.a;
                    this.v0[0].c.H(I, x, pageblockparagraph, 0, 0, false);
                    ly0 i = op8.i(this.M, false, 1, null);
                    i.t0 = false;
                    i.u0 = false;
                    LinearLayout linearLayout = new LinearLayout(this.M);
                    linearLayout.setOrientation(1);
                    zrb zrbVar = new zrb();
                    this.R0 = zrbVar;
                    zrbVar.Q(linearLayout);
                    this.R0.D = new lu(this, b2);
                    xb xbVar = new xb(this.M, (byte) 11);
                    xbVar.setTextSize(1, 16.0f);
                    xbVar.setTypeface(pl.o());
                    xbVar.setText(qf6.M0(2131748938, null));
                    xbVar.setGravity((this.v0[0].c.H ? 5 : 3) | 16);
                    xbVar.setTextColor(wtb.w0(null, wtb.G6, false));
                    xbVar.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                    linearLayout.addView(xbVar, new LinearLayout.LayoutParams(-1, pl.M(48.0f) + 1));
                    view.setTag("bottomSheet");
                    linearLayout.addView(view, sye.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                    ksb m = this.R0.m(this.M);
                    fu fuVar = new fu(this, this.M, linearLayout, b);
                    i.x0 = new gu(this, b);
                    fuVar.addView(linearLayout, -1, -2);
                    fuVar.addView(m, -1, -2);
                    i.N = fuVar;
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
                    if ((w instanceof gx) && M((gx) w)) {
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
                            int I2 = qx.I(pageBlock);
                            pd9 x2 = this.v0[0].c.x(null, I2);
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
                        this.v0[0].d.g1(num2.intValue(), (-pl.M(56.0f)) - num.intValue());
                        return true;
                    }
                    hu huVar = new hu(this.v0[0].getContext());
                    huVar.a = num2.intValue();
                    huVar.s = (-pl.M(56.0f)) - num.intValue();
                    this.v0[0].d.v0(huVar);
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
        gx gxVar;
        TL_iv.PageBlock pageBlock2;
        if (i < 0 || i >= this.F.size()) {
            f0();
            return;
        }
        this.H = i;
        f0();
        bx bxVar = (bx) this.F.get(i);
        TL_iv.PageBlock w = w(bxVar.c);
        int size2 = this.v0[0].c.e.size();
        for (int i3 = 0; i3 < size2; i3++) {
            TL_iv.PageBlock pageBlock3 = (TL_iv.PageBlock) this.v0[0].c.e.get(i3);
            if ((pageBlock3 instanceof gx) && ((pageBlock2 = (gxVar = (gx) pageBlock3).b) == bxVar.c || pageBlock2 == w)) {
                if (M(gxVar)) {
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
                    TL_iv.PageBlock pageBlock5 = bxVar.c;
                    if (pageBlock4 == pageBlock5 || pageBlock4 == w || ((pageBlock4 instanceof gx) && ((pageBlock = ((gx) pageBlock4).b) == pageBlock5 || pageBlock == w))) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    return;
                }
                if ((w instanceof gx) && M((gx) w)) {
                    this.v0[0].c.M();
                    this.v0[0].c.f();
                }
                String str = this.G + bxVar.c + bxVar.b + bxVar.a;
                Integer num = (Integer) this.v0[0].c.E.get(str);
                if (num == null) {
                    qx qxVar = this.v0[0].c;
                    TL_iv.PageBlock pageBlock6 = bxVar.c;
                    qxVar.getClass();
                    int I = qx.I(pageBlock6);
                    pd9 x = this.v0[0].c.x(null, I);
                    this.v0[0].c.H(I, x, bxVar.c, 0, 0, false);
                    x.a.measure(View.MeasureSpec.makeMeasureSpec(this.v0[0].b.getMeasuredWidth(), TLObject.FLAG_30), 0);
                    num = (Integer) this.v0[0].c.E.get(str);
                    if (num == null) {
                        num = 0;
                    }
                }
                mu muVar = new mu(this.v0[0].getContext());
                if (this.v0[0].c.J) {
                    i2++;
                }
                muVar.a = i2;
                muVar.s = -(pl.M(100.0f) + ((this.K0 - pl.M(56.0f)) - num.intValue()));
                muVar.t = 1.2f;
                this.v0[0].d.v0(muVar);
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
        ju juVar = this.i0;
        if (juVar == null || juVar.U || juVar.a0) {
            return;
        }
        int j = Utilities.j(i, pl.M(56.0f), pl.M(24.0f));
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
        fx fxVar;
        c66 c66Var = this.W0;
        if (c66Var != null) {
            c66Var.a();
            this.W0 = null;
        }
        this.W0 = LaunchActivity.c0();
        this.N = eVar;
        int currentAccount = !(eVar instanceof w44) ? eVar.getCurrentAccount() : ygc.t0;
        this.Y = currentAccount;
        es7.f(currentAccount).b(this, es7.e2);
        es7.f(this.Y).b(this, es7.f2);
        es7.f(this.Y).b(this, es7.g2);
        es7.f(this.Y).b(this, es7.h2);
        es7.f(this.Y).b(this, es7.l4);
        Activity activity2 = this.M;
        if (activity2 == activity || !(activity2 == null || !this.K || (fxVar = this.L) == null || fxVar.e == null)) {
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
        this.g0.addView(aVar, sye.e(-1, -1, 51));
        if (this.L == null) {
            this.g0.setFitsSystemWindows(true);
            this.h0.setOnApplyWindowInsetsListener(new gt(b));
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Q = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        this.Q.setVisibility(4);
        this.g0.addView(this.Q, sye.c(-1.0f, -1));
        vx vxVar = new vx(activity);
        this.S = vxVar;
        vxVar.setVisibility(0);
        this.S.setBackgroundColor(-16777216);
        byte b3 = 17;
        this.Q.addView(this.S, sye.e(-1, -1, 17));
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
            this.h0.addView(mVar, sye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
            mVar.b.setOnItemLongClickListener(new kt(this));
            mVar.b.setOnItemClickListener(new o(this, mVar, b5));
            i++;
        }
        this.h0.addView(new FrameLayout(activity), sye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.x0.setColor(-16777216);
        this.y0.setColor(-16777216);
        this.B0.setColor(-14408666);
        this.z0.setColor(-16777216);
        ju juVar = new ju(this, activity);
        this.i0 = juVar;
        juVar.f0 = this.L != null;
        this.h0.addView(juVar, sye.e(-1, -2, 48));
        this.i0.setOnClickListener(new t(this, activity, b3));
        this.i0.c0.addTextChangedListener(new b7(this, b2));
        fb fbVar = new fb(activity);
        this.j0 = fbVar;
        fbVar.setOpenProgress(0.0f);
        byte b6 = 3;
        this.j0.x.j(new y(this, b6));
        this.h0.addView(this.j0, sye.c(-1.0f, -1));
        this.k0 = new lt(this, b);
        this.i0.M.setOnClickListener(new jt(this, b4));
        this.i0.M.setOnLongClickListener(new mt(this, b));
        this.i0.setMenuListener(new y0(this, activity, b2));
        this.i0.P.setOnClickListener(new jt(this, b6));
        b6 b6Var = new b6(this.M, b2);
        this.r0 = b6Var;
        b6Var.setOnTouchListener(new p8((byte) 14));
        this.r0.setWillNotDraw(false);
        this.r0.setTranslationY(pl.M(51.0f));
        this.r0.setVisibility(4);
        this.r0.setFocusable(true);
        this.r0.setFocusableInTouchMode(true);
        this.r0.setClickable(true);
        this.r0.setPadding(0, pl.M(3.0f), 0, 0);
        this.h0.addView(this.r0, sye.e(-1, 51, 80));
        new o16(this.g0, false, new ht(this, b));
        ImageView imageView = new ImageView(this.M);
        this.s0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.s0.setImageResource(R.drawable.msg_go_up);
        ImageView imageView2 = this.s0;
        int i2 = wtb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView2, i2, null, mode);
        ImageView imageView3 = this.s0;
        int i3 = wtb.z8;
        uub.R(imageView3, wtb.f0(wtb.w0(null, i3, false), 1, -1), null, uub.M(i3), null);
        this.r0.addView(this.s0, sye.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
        this.s0.setOnClickListener(new jt(this, b));
        this.s0.setContentDescription(qf6.M0(2131754774, null));
        ImageView imageView4 = new ImageView(this.M);
        this.t0 = imageView4;
        imageView4.setScaleType(scaleType);
        this.t0.setImageResource(R.drawable.msg_go_down);
        uub.s(this.t0, i2, null, mode);
        uub.R(this.t0, wtb.f0(wtb.w0(null, i3, false), 1, -1), null, uub.M(i3), null);
        this.r0.addView(this.t0, sye.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        this.t0.setOnClickListener(new jt(this, b2));
        this.t0.setContentDescription(qf6.M0(2131754773, null));
        vn vnVar = new vn(this.M, true, true, true);
        this.u0 = vnVar;
        vnVar.setScaleProperty(0.6f);
        this.u0.b(0.4f, 350L, k63.h);
        uub.U(this.u0, i2, null);
        this.u0.setTextSize(pl.M(15.0f));
        this.u0.setTypeface(pl.o());
        this.u0.setGravity(3);
        this.u0.getDrawable().N = pl.q.x;
        this.r0.addView(this.u0, sye.d(-2, -2.0f, 19, 18.0f, 0.0f, 108.0f, 0.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f0 = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 98;
        layoutParams.softInputMode = 48;
        layoutParams.flags = 131072;
        int w0 = this.L == null ? wtb.w0(null, wtb.a7, true) : wtb.w0(null, wtb.a7, false);
        int i4 = (pl.B(w0) < 0.721f || Build.VERSION.SDK_INT < 26) ? 1792 : 1808;
        this.z0.setColor(w0);
        this.A0 = true;
        WindowManager.LayoutParams layoutParams2 = this.f0;
        layoutParams2.systemUiVisibility = i4;
        layoutParams2.flags |= -2147417856;
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams2.layoutInDisplayCutoutMode = 1;
        }
        zrb zrbVar = new zrb();
        this.Q0 = zrbVar;
        zrbVar.Q(this.v0[0].b);
        if (ah7.s1(this.Y).l4.r()) {
            this.Q0.k0 = new kt(this);
        }
        zrb zrbVar2 = this.Q0;
        zrbVar2.z0 = this.v0[0].d;
        zrbVar2.D = new lu(this, b);
        this.h0.addView(zrbVar2.m(activity));
        a aVar2 = this.h0;
        ij8 ij8Var = new ij8(aVar2, aVar2);
        this.S0 = ij8Var;
        ij8Var.F = new kt(this);
        ij8Var.E = new rfd(this);
        this.m0.setColor(wtb.w0(null, wtb.Gl, false));
        e0(this);
    }

    public final void X(String str) {
        String str2;
        if (this.M == null) {
            return;
        }
        ly0 ly0Var = this.J;
        if (ly0Var != null) {
            ly0Var.dismiss();
            this.J = null;
        }
        byte b = 1;
        ly0 i = op8.i(this.M, false, 1, null);
        try {
            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e) {
            ve4.g(e, true);
            str2 = str;
        }
        i.O = str2;
        i.P = false;
        i.Q = true;
        CharSequence[] charSequenceArr = {qf6.M0(2131747531, null), qf6.M0(2131751724, null)};
        wh whVar = new wh(this, str, b);
        i.L = charSequenceArr;
        i.K = whVar;
        i.G0 = new xt(this, b);
        Y(i);
    }

    public final void Y(ly0 ly0Var) {
        if (this.M != null) {
            try {
                ly0 ly0Var2 = this.l0;
                if (ly0Var2 != null) {
                    ly0Var2.dismiss();
                    this.l0 = null;
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
            try {
                this.l0 = ly0Var;
                ly0Var.setCanceledOnTouchOutside(true);
                this.l0.setOnDismissListener(new xt(this, (byte) 0));
                ly0Var.show();
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
    }

    public final void Z(boolean z) {
        pl.r(this.k0);
        ju juVar = this.i0;
        if (!z) {
            juVar.e0.a(true, 1.0f);
            return;
        }
        juVar.e0.a(false, 0.0f);
        this.i0.e0.a(true, 0.3f);
        pl.f3(this.k0, 100L);
    }

    @Override // tm5
    public final void a(qx qxVar, nrb nrbVar) {
        String str;
        String str2;
        pa6 pa6Var;
        if (nrbVar == null || (str = nrbVar.b) == null) {
            return;
        }
        ly0 ly0Var = this.J;
        iu iuVar = null;
        if (ly0Var != null) {
            ly0Var.dismiss();
            this.J = null;
        }
        int lastIndexOf = str.lastIndexOf(35);
        boolean z = false;
        if (lastIndexOf != -1) {
            boolean isEmpty = TextUtils.isEmpty(qxVar.F.cached_page.url);
            TLRPC.WebPage webPage = qxVar.F;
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
        ow owVar = this.d;
        if (owVar != null && (pa6Var = this.b) != null) {
            iuVar = new iu(this, owVar, pa6Var);
        }
        O(str, str2, iuVar);
    }

    public final void a0() {
        LaunchActivity launchActivity;
        FrameLayout frameLayout;
        if (!this.X || (launchActivity = LaunchActivity.H1) == null || launchActivity.isFinishing()) {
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
        new c41(frameLayout, null).G(R.raw.chats_infotip, 4, pl.P2(qf6.M0(2131752847, null), -1, 0, new lt(this, (byte) 8), null)).k(true);
    }

    @Override // tm5
    public final boolean b(qx qxVar, TL_iv.PageBlock pageBlock) {
        int indexOf;
        List list;
        org.telegram.ui.ActionBar.e eVar = this.N;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (!(pageBlock instanceof TL_iv.pageBlockVideo) || px.g(qxVar.F, pageBlock)) {
                ArrayList arrayList = new ArrayList(qxVar.f);
                indexOf = qxVar.f.indexOf(pageBlock);
                list = arrayList;
            } else {
                list = Collections.singletonList(pageBlock);
                indexOf = 0;
            }
            PhotoViewer r0 = PhotoViewer.r0();
            r0.T1(null, this.N, null);
            if (r0.m1(null, null, null, null, null, null, null, indexOf, new rw(this, list), null, 0L, 0L, 0L, true, new yw(this, qxVar.F, list), null)) {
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
        ofFloat.addUpdateListener(new ut(this, (byte) 1));
        this.Z0.addListener(new y7((byte) 2, (Object) this, z));
        this.Z0.setDuration(320L);
        this.Z0.setInterpolator(k63.h);
        this.Z0.start();
    }

    public final void c0(int i, Object obj, boolean z) {
        if (obj != null) {
            if ((!(obj instanceof TLRPC.WebPage) || ((TLRPC.WebPage) obj).cached_page == null) && !(obj instanceof mw)) {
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
                fx fxVar = this.L;
                if (fxVar != null) {
                    fxVar.z();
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
                    Point point = pl.q;
                    mVar2.setTranslationX(point.x);
                    this.w0.playTogether(ObjectAnimator.ofFloat(this.v0[0], (Property<m, Float>) View.TRANSLATION_X, point.x, 0.0f));
                } else if (i == -1) {
                    this.v0[0].setTranslationX(0.0f);
                    this.w0.playTogether(ObjectAnimator.ofFloat(this.v0[1], (Property<m, Float>) View.TRANSLATION_X, 0.0f, pl.q.x));
                }
                this.w0.setDuration(320L);
                this.w0.setInterpolator(k63.h);
                this.w0.addListener(new c(this, i2));
                this.g0.f = true;
                ju juVar = this.i0;
                m mVar3 = this.v0[0];
                juVar.setMenuColors((mVar3 == null || !mka.r0) ? wtb.w0(null, wtb.Gl, false) : mVar3.getBackgroundColor());
                ju juVar2 = this.i0;
                m mVar4 = this.v0[0];
                juVar2.d((mVar4 == null || !mka.r0) ? wtb.w0(null, wtb.Gl, false) : mVar4.getActionBarColor(), true);
                ju juVar3 = this.i0;
                m mVar5 = this.v0[0];
                juVar3.setIsTonsite(mVar5 != null && mVar5.d());
                ju juVar4 = this.i0;
                m mVar6 = this.v0[0];
                juVar4.setIsLocal(mVar6 != null && mVar6.c());
                AnimatorSet animatorSet = this.w0;
                Objects.requireNonNull(animatorSet);
                pl.e3(new nt(animatorSet, (byte) 0));
            }
            if (!z) {
                this.Q0.e(true);
            }
            qx qxVar = this.v0[z ? 1 : 0].c;
            if (z) {
                obj = a10.g(2, this.e0);
            }
            this.v0[z ? 1 : 0].a();
            if (obj instanceof TLRPC.WebPage) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj;
                this.v0[z ? 1 : 0].setWeb(null);
                this.v0[z ? 1 : 0].setType(0);
                TL_iv.Page page = webPage.cached_page;
                qxVar.H = page.rtl;
                qxVar.F = webPage;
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
                                    qxVar.G = (TL_iv.pageBlockChannel) pageBlock2;
                                }
                            }
                        }
                    } else if (i3 == 1 && qxVar.G != null) {
                        i3++;
                    }
                    qxVar.F(qxVar, pageBlock, 0, 0, i3 == size + (-1) ? i3 : 0);
                    i3++;
                }
                qxVar.f();
                if (this.e0.size() == 1 || i == -1) {
                    SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("articles", 0);
                    String str = "article" + webPage.id;
                    int i4 = sharedPreferences.getInt(str, -1);
                    boolean z2 = sharedPreferences.getBoolean(str.concat("r"), true);
                    Point point2 = pl.q;
                    int i5 = z2 == (point2.x <= point2.y ? 0 : 1) ? sharedPreferences.getInt(str.concat("o"), 0) - this.v0[z ? 1 : 0].b.getPaddingTop() : pl.M(10.0f);
                    if (i4 != -1) {
                        this.v0[z ? 1 : 0].d.g1(i4, i5);
                    }
                } else {
                    w86 w86Var = this.v0[z ? 1 : 0].d;
                    fx fxVar2 = this.L;
                    w86Var.g1(fxVar2 == null ? 0 : 1, fxVar2 != null ? pl.M(32.0f) : 0);
                }
            } else if (obj instanceof mw) {
                this.v0[z ? 1 : 0].setType(1);
                this.v0[z ? 1 : 0].f();
                this.v0[z ? 1 : 0].setWeb((mw) obj);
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
        mw mwVar = new mw();
        mwVar.x = str;
        this.e0.add(mwVar);
        this.i0.h(false);
        c0(i, mwVar, false);
    }

    public final void d0() {
        m[] mVarArr;
        m mVar;
        if (this.i0 == null || (mVar = (mVarArr = this.v0)[0]) == null || mVarArr[1] == null) {
            return;
        }
        float translationX = mVar.getVisibility() != 0 ? 0.0f : 1.0f - (this.v0[0].getTranslationX() / this.v0[0].getWidth());
        float f = 1.0f - translationX;
        ju juVar = this.i0;
        juVar.d[0] = this.v0[0].getProgress();
        juVar.invalidate();
        ju juVar2 = this.i0;
        juVar2.d[1] = this.v0[1].getProgress();
        juVar2.invalidate();
        this.i0.setTransitionProgress(f);
        ju juVar3 = this.i0;
        if (!juVar3.a0 && !juVar3.U) {
            ArticleViewer$WindowView articleViewer$WindowView = this.g0;
            if (articleViewer$WindowView.e || articleViewer$WindowView.f) {
                boolean G = G();
                ArrayList arrayList = this.e0;
                if (G || arrayList.size() > 1) {
                    float T1 = pl.T1((this.v0[0].s || arrayList.size() > 1) ? 1.0f : 0.0f, (this.v0[1].s || arrayList.size() > 2) ? 1.0f : 0.0f, f);
                    this.i0.N.c(false, 1.0f - T1);
                    this.i0.Q.a();
                    this.i0.setBackButtonCached(T1 > 0.5f);
                } else {
                    this.i0.Q.a();
                    this.i0.setBackButtonCached(false);
                }
                this.i0.setHasForward(this.v0[0].w);
                this.i0.setIsLocal(this.v0[0].c());
                this.i0.setIsLoaded(this.v0[0].getWebView() != null && this.v0[0].getWebView().b);
            }
        }
        ju juVar4 = this.i0;
        int actionBarColor = this.v0[0].getActionBarColor();
        ArticleViewer$WindowView articleViewer$WindowView2 = this.g0;
        juVar4.b(0, this.b1.a(actionBarColor, articleViewer$WindowView2.e || articleViewer$WindowView2.f));
        ju juVar5 = this.i0;
        int actionBarColor2 = this.v0[1].getActionBarColor();
        ArticleViewer$WindowView articleViewer$WindowView3 = this.g0;
        juVar5.b(1, this.c1.a(actionBarColor2, articleViewer$WindowView3.e || articleViewer$WindowView3.f));
        this.i0.d(mo2.f(f, this.v0[0].getActionBarColor(), this.v0[1].getActionBarColor()), false);
        ju juVar6 = this.i0;
        m[] mVarArr2 = this.v0;
        juVar6.setMenuType((translationX > 0.5f ? mVarArr2[0] : mVarArr2[1]).a);
        fx fxVar = this.L;
        if (fxVar != null) {
            fxVar.c.invalidate();
            return;
        }
        ArticleViewer$WindowView articleViewer$WindowView4 = this.g0;
        if (articleViewer$WindowView4 != null) {
            articleViewer$WindowView4.invalidate();
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ou ouVar;
        u87 messageObject;
        if (i == es7.h2) {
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
                    if (childAt instanceof ou) {
                        ((ou) childAt).a(true);
                    }
                }
                i3++;
            }
        } else if (i == es7.f2 || i == es7.g2) {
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
                    if (childAt2 instanceof ou) {
                        ou ouVar2 = (ou) childAt2;
                        if (ouVar2.getMessageObject() != null) {
                            ouVar2.a(true);
                        }
                    }
                }
                i5++;
            }
        } else if (i == es7.e2) {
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
                        if ((childAt3 instanceof ou) && (messageObject = (ouVar = (ou) childAt3).getMessageObject()) != null && messageObject.f1() == num.intValue()) {
                            u87 u87Var = MediaController.z().v0;
                            if (u87Var != null) {
                                messageObject.b0 = u87Var.b0;
                                messageObject.i0 = u87Var.i0;
                                messageObject.j0 = u87Var.j0;
                                ouVar.b();
                            }
                        } else {
                            i8++;
                        }
                    }
                }
                i7++;
            }
        } else {
            if (i != es7.l4 || this.v0 == null) {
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
                    if (childAt4 instanceof hw) {
                        ((hw) childAt4).e.invalidate();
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
        vn vnVar = this.u0;
        if (size == 0) {
            vnVar.setText(qf6.M0(2131747885, null));
        } else if (size == 1) {
            vnVar.setText(qf6.M0(2131747541, null));
        } else {
            vnVar.setText(String.format(qf6.J0(size, "CountOfResults"), Integer.valueOf(i + 1), Integer.valueOf(size)));
        }
    }

    public final void g0(boolean z) {
        boolean z2 = false;
        this.i0.g(0, this.v0[0].getTitle(), z);
        this.i0.f(0, this.v0[0].getSubtitle());
        this.i0.e(0, this.v0[0].e() && this.v0[0].getWebView() != null && this.v0[0].getWebView().F);
        this.i0.g(1, this.v0[1].getTitle(), z);
        this.i0.f(1, this.v0[1].getSubtitle());
        ju juVar = this.i0;
        if (this.v0[1].e() && this.v0[1].getWebView() != null && this.v0[1].getWebView().F) {
            z2 = true;
        }
        juVar.e(1, z2);
    }

    public final void h() {
        this.L0 = false;
        nw nwVar = this.M0;
        if (nwVar != null) {
            this.g0.removeCallbacks(nwVar);
            this.M0 = null;
        }
        nw nwVar2 = this.N0;
        if (nwVar2 != null) {
            this.g0.removeCallbacks(nwVar2);
            this.N0 = null;
        }
    }

    public final void j(qt qtVar) {
        if (this.K0 == pl.M(56.0f)) {
            if (qtVar != null) {
                qtVar.run();
                return;
            }
            return;
        }
        ValueAnimator duration = ValueAnimator.ofObject(new IntEvaluator(), Integer.valueOf(this.K0), Integer.valueOf(pl.M(56.0f))).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new ut(this, (byte) 0));
        duration.addListener(new h0(qtVar, (byte) 11));
        if (qtVar != null) {
            duration.setDuration(duration.getDuration() / 2);
        }
        duration.start();
    }

    public final void k() {
        kw kwVar;
        uw uwVar = this.v0[0].b;
        if (uwVar == null || !this.X) {
            return;
        }
        float measuredHeight = uwVar.getMeasuredHeight() / 2.0f;
        float f = 0.0f;
        kw kwVar2 = null;
        for (int i = 0; i < uwVar.getChildCount(); i++) {
            View childAt = uwVar.getChildAt(i);
            if (childAt instanceof kw) {
                float measuredHeight2 = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop();
                if (kwVar2 == null || Math.abs(measuredHeight - measuredHeight2) < Math.abs(measuredHeight - f)) {
                    kwVar2 = (kw) childAt;
                    f = measuredHeight2;
                }
            }
        }
        boolean z = PhotoViewer.r0().f;
        if (z || ((kwVar = this.y) != null && kwVar != kwVar2 && this.x != null)) {
            VideoPlayerHolderBase videoPlayerHolderBase = this.x;
            if (videoPlayerHolderBase != null) {
                kw kwVar3 = this.y;
                long j = kwVar3.M.video_id;
                lw a = lw.a(videoPlayerHolderBase, kwVar3);
                kwVar3.c(a);
                this.E.k(j, a);
                kw kwVar4 = this.y;
                lw lwVar = kwVar4.N;
                if (lwVar != null) {
                    Bitmap bitmap = lwVar.b;
                    if (bitmap != null) {
                        kwVar4.e.f0(bitmap);
                    }
                    this.y.e(false);
                }
                this.x.release(null);
            }
            this.x = null;
            this.y = null;
        }
        if (z || kwVar2 == null) {
            return;
        }
        int i2 = kw.W;
        tm5 tm5Var = kwVar2.a;
        if (kwVar2.P != null && tm5Var.x == null) {
            tm5Var.x = new jw(kwVar2).with(kwVar2.n);
            TLRPC.Document document = kwVar2.P;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                if (document.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i3);
                    kwVar2.h.a(tL_documentAttributeVideo.w / tL_documentAttributeVideo.h, 0);
                }
            }
            TLRPC.WebPage webPage = kwVar2.b.F;
            Uri j2 = webPage != null ? bg4.j(((o) tm5Var).Y, webPage, document) : null;
            if (j2 != null) {
                VideoPlayerHolderBase videoPlayerHolderBase2 = tm5Var.x;
                lw lwVar2 = kwVar2.N;
                videoPlayerHolderBase2.seekTo(lwVar2 == null ? 0L : lwVar2.a);
                tm5Var.x.preparePlayer(j2, true, 1.0f);
                tm5Var.x.play();
            }
        }
        this.y = kwVar2;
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
        fx fxVar = this.L;
        if (fxVar != null) {
            fxVar.a(false);
            return;
        }
        if (this.Q.getVisibility() == 0) {
            if (this.P != null) {
                this.Q.setVisibility(4);
                this.T.onCustomViewHidden();
                this.Q.removeView(this.P);
                this.P = null;
            } else {
                z4d z4dVar = this.G0;
                if (z4dVar != null && z4dVar.U) {
                    z4dVar.U = false;
                    z4dVar.m();
                    z4dVar.l(false);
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
        ju juVar = this.i0;
        if (juVar.U) {
            juVar.h(false);
            return;
        }
        if (juVar.a0) {
            juVar.k(false);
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
                Object l = en4.l(1, arrayList);
                if (l instanceof mw) {
                    ((mw) l).a();
                }
                if (l instanceof TLRPC.WebPage) {
                    j4d.o((TLRPC.WebPage) l);
                }
                c0(-1, arrayList.get(arrayList.size() - 1), false);
                return;
            }
        }
        es7.f(this.Y).n(this, es7.e2);
        es7.f(this.Y).n(this, es7.f2);
        es7.f(this.Y).n(this, es7.g2);
        es7.f(this.Y).n(this, es7.h2);
        es7.f(this.Y).n(this, es7.l4);
        c66 c66Var = this.W0;
        if (c66Var != null) {
            c66Var.a();
            this.W0 = null;
        }
        this.N = null;
        try {
            ly0 ly0Var = this.l0;
            if (ly0Var != null) {
                ly0Var.dismiss();
                this.l0 = null;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ArticleViewer$WindowView articleViewer$WindowView = this.g0;
        Property property = View.ALPHA;
        animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, (Property<ArticleViewer$WindowView, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.h0, (Property<a, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.g0, (Property<ArticleViewer$WindowView, Float>) View.TRANSLATION_X, 0.0f, pl.M(56.0f)));
        this.a0 = (byte) 2;
        this.b0 = new lt(this, (byte) 6);
        animatorSet.setDuration(150L);
        animatorSet.setInterpolator(this.d0);
        animatorSet.addListener(new h0(this, (byte) 12));
        this.c0 = System.currentTimeMillis();
        this.h0.setLayerType(2, null);
        animatorSet.start();
        while (true) {
            bm6 bm6Var = this.E;
            if (i >= bm6Var.m()) {
                bm6Var.b();
                return;
            }
            lw lwVar = (lw) bm6Var.n(i);
            Bitmap bitmap = lwVar.b;
            if (bitmap != null) {
                bitmap.recycle();
                lwVar.b = null;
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
            if (obj instanceof mw) {
                m mVar = this.v0[0];
                if (mVar != null && mVar.L == obj) {
                    ((mw) obj).c(mVar);
                }
                m mVar2 = this.v0[1];
                if (mVar2 != null && mVar2.L == obj) {
                    ((mw) obj).c(mVar2);
                }
                ((mw) obj).a();
            } else if (obj instanceof TLRPC.WebPage) {
                j4d.o((TLRPC.WebPage) obj);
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
                ve4.g(e, true);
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
            ve4.g(e2, true);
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
        this.T0 = new co(new int[]{es7.r, es7.s});
        this.U0 = new hd[2];
        this.Y0 = -1;
        lt ltVar = new lt(this, (byte) 1);
        k63 k63Var = k63.h;
        this.b1 = new tl(ltVar, 320L, k63Var);
        this.c1 = new tl(new lt(this, (byte) 4), 320L, k63Var);
        this.K = false;
        this.L = null;
    }
}
