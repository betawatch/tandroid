// default package

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.LongFunction;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class rj {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static qd A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder U2 = pl.U2(qf6.M0(2131747018, null));
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = U2;
        int i = wtb.L5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, wtb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(qf6.M0(2131747014, null), new we(activity, (byte) 0));
        alertDialog$Builder.g(qf6.M0(2131751729, null), null);
        return qdVar;
    }

    public static qd B(Activity activity, boolean z, TLRPC.User user, ij7 ij7Var, stb stbVar) {
        int[] iArr = new int[1];
        String[] strArr = {qf6.M0(2131745330, null), qf6.M0(2131745329, null), qf6.M0(2131745328, null), qf6.M0(2131745327, null)};
        LinearLayout l = zt2.l(activity, 1);
        l.setPadding(0, 0, 0, pl.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(qf6.M0(2131748587, null));
        } else if (user != null) {
            textView.setText(qf6.a0(null, null, 2131748584, mhc.k(user, true)));
        } else {
            textView.setText(qf6.M0(2131748585, null));
        }
        uub.X(textView, wtb.j5, stbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((qf6.a0 ? 5 : 3) | 48);
        l.addView(textView, sye.t(-2, -2, (qf6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.d = (byte) 42;
            t79Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
            t79Var.setTag(Integer.valueOf(i));
            a(t79Var, wtb.g7, wtb.E5, stbVar);
            t79Var.b(strArr[i], iArr[0] == i);
            l.addView(t79Var);
            t79Var.setOnClickListener(new vf(iArr, l));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        qd qdVar = alertDialog$Builder.a;
        if (z) {
            qdVar.S = qf6.M0(2131748586, null);
        } else {
            int i2 = wtb.L5;
            int g = stbVar != null ? stbVar.g(i2) : wtb.w0(null, i2, false);
            qdVar.c0 = new dka(activity, 0);
            qdVar.d0 = g;
            qdVar.e0 = -1;
            if (stbVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(qf6.M0(2131745172, null), new o(iArr, ij7Var, (byte) 7));
        alertDialog$Builder.h(qf6.M0(2131752562, null), null);
        return qdVar;
    }

    public static ly0 C(final long j, final long j2, final stb stbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        ly0 i = op8.i(eVar.getParentActivity(), false, 1, stbVar);
        i.O = qf6.M0(2131747638, null);
        i.P = true;
        CharSequence[] charSequenceArr = {qf6.a0("MuteFor", null, 2131748055, qf6.G(1, "Hours", new Object[0])), qf6.a0("MuteFor", null, 2131748055, qf6.G(8, "Hours", new Object[0])), qf6.a0("MuteFor", null, 2131748055, qf6.G(2, "Days", new Object[0])), qf6.M0(2131748056, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: bh
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3;
                if (i2 == 0) {
                    i3 = 0;
                } else {
                    int i4 = 1;
                    if (i2 != 1) {
                        i4 = 2;
                        if (i2 != 2) {
                            i4 = 3;
                        }
                    }
                    i3 = i4;
                }
                fu7.n(ygc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (c41.a(eVar2)) {
                    c41.z(eVar2, i3, 0, stbVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, stb stbVar, pj pjVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = wtb.j5;
        if (stbVar != null) {
            w0 = stbVar.g(i);
            w02 = stbVar.g(wtb.h5);
            stbVar.g(wtb.Aj);
            stbVar.g(wtb.Ej);
            stbVar.g(wtb.E8);
            stbVar.g(wtb.G8);
            stbVar.g(wtb.i6);
            w03 = stbVar.g(wtb.Ji);
            w04 = stbVar.g(wtb.Fi);
            w05 = stbVar.g(wtb.Hi);
        } else {
            w0 = wtb.w0(null, i, false);
            w02 = wtb.w0(null, wtb.h5, false);
            wtb.w0(null, wtb.Aj, false);
            wtb.w0(null, wtb.Ej, false);
            wtb.w0(null, wtb.E8, false);
            wtb.w0(null, wtb.G8, false);
            wtb.w0(null, wtb.i6, false);
            w03 = wtb.w0(null, wtb.Ji, false);
            w04 = wtb.w0(null, wtb.Fi, false);
            w05 = wtb.w0(null, wtb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        rfd rfdVar = new rfd(context, stbVar);
        ((ly0) rfdVar.a).u0 = false;
        int[] iArr = {30, 60, es7.E1, es7.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        ej ejVar = new ej(context, stbVar, iArr);
        ejVar.setMinValue(0);
        ejVar.setMaxValue(20);
        ejVar.setTextColor(w0);
        ejVar.setValue(0);
        byte b = 1;
        ejVar.setFormatter(new xg(iArr, b));
        zi ziVar = new zi(context, ejVar, b);
        ziVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ziVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131748053, null));
        textView.setTextColor(w0);
        zt2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ziVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        xb xbVar = new xb(context, (byte) 6);
        linearLayout.addView(ejVar, sye.l(1.0f, 0, es7.s4));
        ejVar.setOnValueChangedListener(new jg((byte) 18));
        xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(pl.o());
        int M = pl.M(8.0f);
        xbVar.setBackgroundDrawable(wtb.i0(M, M, M, M, i2, i3, i3));
        xbVar.setText(qf6.M0(2131753851, null));
        ziVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new kg((Object) iArr, (Object) ejVar, (Object) pjVar, (Object) rfdVar, (byte) 2));
        ly0 ly0Var = (ly0) rfdVar.a;
        ly0Var.N = ziVar;
        ly0Var.show();
        ly0Var.o0(w02);
        ly0Var.H(w02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = str;
        HashMap hashMap = new HashMap();
        int i = wtb.L5;
        hashMap.put("info1", Integer.valueOf(wtb.w0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(wtb.w0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, wtb.w0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        qdVar.X = true;
        alertDialog$Builder.j(qf6.M0(2131751998, null), null);
        qdVar.U = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static qd F(Activity activity, long j, final long j2, int i, final Runnable runnable, stb stbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = ah7.s1(ygc.t0).Z3;
        final int[] iArr = new int[1];
        if (j3 != 0) {
            i3 = 0;
            int i5 = sharedPreferences.getInt("priority_" + j3, 3);
            iArr[0] = i5;
            if (i5 == 3) {
                iArr[0] = 0;
            } else if (i5 == 4) {
                iArr[0] = 1;
            } else if (i5 == 5) {
                iArr[0] = 2;
            } else if (i5 == 0) {
                iArr[0] = 3;
            } else {
                iArr[0] = 4;
            }
            charSequenceArr = new String[]{qf6.M0(2131747594, null), qf6.M0(2131747596, null), qf6.M0(2131747595, null), qf6.M0(2131747597, null), qf6.M0(2131747593, null)};
            i2 = 1;
        } else {
            i2 = 1;
            i3 = 0;
            if (i4 == 1) {
                iArr[0] = sharedPreferences.getInt("priority_messages", 1);
            } else if (i4 == 0) {
                iArr[0] = sharedPreferences.getInt("priority_group", 1);
            } else if (i4 == 2) {
                iArr[0] = sharedPreferences.getInt("priority_channel", 1);
            } else if (i4 == 3) {
                iArr[0] = sharedPreferences.getInt("priority_stories", 1);
            } else if (i4 == 4 || i4 == 5) {
                iArr[0] = sharedPreferences.getInt("priority_react", 1);
            }
            int i6 = iArr[0];
            if (i6 == 4) {
                iArr[0] = 0;
            } else if (i6 == 5) {
                iArr[0] = 1;
            } else {
                c = 2;
                if (i6 == 0) {
                    iArr[0] = 2;
                } else {
                    iArr[0] = 3;
                }
                CharSequence[] charSequenceArr2 = new String[4];
                charSequenceArr2[0] = qf6.M0(2131747596, null);
                charSequenceArr2[1] = qf6.M0(2131747595, null);
                charSequenceArr2[c] = qf6.M0(2131747597, null);
                charSequenceArr2[3] = qf6.M0(2131747593, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = qf6.M0(2131747596, null);
            charSequenceArr22[1] = qf6.M0(2131747595, null);
            charSequenceArr22[c] = qf6.M0(2131747597, null);
            charSequenceArr22[3] = qf6.M0(2131747593, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout l = zt2.l(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, stbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.setPadding(pl.M(4.0f), i7, pl.M(4.0f), i7);
            t79Var.setTag(Integer.valueOf(i8));
            a(t79Var, wtb.g7, wtb.E5, stbVar);
            t79Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            l.addView(t79Var);
            t79Var.setOnClickListener(new View.OnClickListener() { // from class: gg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ah7.s1(ygc.t0).Z3.edit();
                    long j4 = j3;
                    if (j4 != 0) {
                        int i10 = iArr2[0];
                        if (i10 == 0) {
                            i9 = 3;
                        } else if (i10 == 1) {
                            i9 = 4;
                        } else if (i10 == 2) {
                            i9 = 5;
                        } else if (i10 != 3) {
                            i9 = 1;
                        }
                        edit.putInt("priority_" + j4, i9);
                        fu7.n(ygc.t0).f(j4, j2);
                    } else {
                        int i11 = iArr2[0];
                        int i12 = i11 == 0 ? 4 : i11 == 1 ? 5 : i11 == 2 ? 0 : 1;
                        int i13 = i4;
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        if (i13 == 1) {
                            edit.putInt("priority_messages", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_messages", 1);
                        } else if (i13 == 0) {
                            edit.putInt("priority_group", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_group", 1);
                        } else if (i13 == 2) {
                            edit.putInt("priority_channel", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_channel", 1);
                        } else if (i13 == 3) {
                            edit.putInt("priority_stories", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_stories", 1);
                        } else if (i13 == 4 || i13 == 5) {
                            edit.putInt("priority_react", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_react", 1);
                        }
                        fu7.n(ygc.t0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = qf6.M0(2131747620, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(qf6.M0(2131752562, null), null);
        return qdVar;
    }

    public static void G(int i, long j, x73 x73Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            vg vgVar = new vg(i, j, x73Var, context, photo);
            ly0 ly0Var = new ly0(1, (stb) x73Var, context, true);
            ly0Var.F();
            ly0Var.O = qf6.M0(2131745924, null);
            ly0Var.P = true;
            CharSequence[] charSequenceArr = {qf6.M0(2131745933, null), qf6.M0(2131745939, null), qf6.M0(2131745932, null), qf6.M0(2131745941, null), qf6.M0(2131745938, null), qf6.M0(2131745936, null), qf6.M0(2131745935, null), qf6.M0(2131745937, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            wg wgVar = new wg(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, x73Var, vgVar, (byte) 0);
            ly0Var.L = charSequenceArr;
            ly0Var.M = iArr;
            ly0Var.K = wgVar;
            ly0Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r2v45, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [dd7] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static rfd H(final Context context, final long j, long j2, int i, boolean z, final pj pjVar, Runnable runnable, oj ojVar, stb stbVar) {
        ?? r22;
        ii iiVar;
        Context context2;
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        boolean[] zArr;
        fv7 fv7Var;
        long j3;
        int i2;
        r7 r7Var;
        boolean[] zArr2;
        int[] iArr;
        String[] strArr;
        TextView textView;
        Calendar calendar;
        boolean[] zArr3;
        int i3;
        int i4;
        ii iiVar2;
        String[] strArr2;
        int[] iArr2;
        r7 r7Var2;
        TextView textView2;
        TextView textView3;
        ?? r8;
        ly0 ly0Var;
        final r7 r7Var3;
        int i5;
        o79 o79Var;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = ygc.h(ygc.t0).e();
        final rfd rfdVar = new rfd(context, stbVar);
        ((ly0) rfdVar.a).u0 = false;
        fv7 fv7Var2 = new fv7(context, stbVar);
        int i6 = ojVar.a;
        int i7 = ojVar.c;
        int i8 = ojVar.b;
        fv7Var2.setTextColor(i6);
        fv7Var2.setTextOffset(pl.M(10.0f));
        fv7Var2.setItemCount(5);
        final li liVar = new li(context, stbVar);
        liVar.setWrapSelectorWheel(true);
        liVar.setAllItemsCount(24);
        liVar.setItemCount(5);
        liVar.setTextColor(i6);
        liVar.setTextOffset(-pl.M(10.0f));
        final mi miVar = new mi(context, stbVar);
        miVar.setWrapSelectorWheel(true);
        miVar.setAllItemsCount(60);
        miVar.setItemCount(5);
        miVar.setTextColor(i6);
        miVar.setTextOffset(-pl.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        ii iiVar3 = new ii(context, fv7Var2, liVar, miVar, (byte) 1);
        iiVar3.setClipToPadding(false);
        iiVar3.setClipChildren(false);
        iiVar3.setOrientation(1);
        frameLayout2.addView(iiVar3, sye.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        iiVar3.addView(frameLayout4, sye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView4.setText(qf6.M0(2131745227, null));
        } else {
            r22 = 0;
            textView4.setText(qf6.M0(2131745572, null));
        }
        textView4.setTextColor(i6);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(pl.o());
        frameLayout4.addView(textView4, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new p8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[r22] = true;
        if (!vh3.D(j) || j == e || (X1 = ah7.s1(ygc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            iiVar = iiVar3;
            context2 = context;
            viewGroup = frameLayout4;
            frameLayout = frameLayout3;
            zArr = zArr4;
            fv7Var = fv7Var2;
            j3 = e;
            i2 = -1;
            r7Var = null;
        } else {
            String k = mhc.k(X1, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            frameLayout = frameLayout3;
            zArr = zArr4;
            iiVar = iiVar3;
            fv7Var = fv7Var2;
            j3 = e;
            i2 = -1;
            r7 r7Var4 = new r7(context, null, 0, ojVar.a, false, stbVar);
            context2 = context;
            r7Var4.setLongClickEnabled(z2);
            r7Var4.setSubMenuOpenSide(2);
            r7Var4.setIcon(R.drawable.ic_ab_other);
            r7Var4.setBackground(wtb.f0(i7, 1, -1));
            viewGroup = frameLayout4;
            viewGroup.addView(r7Var4, sye.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var4.g(1, qf6.a0(null, null, 2131745563, str));
            r7Var4.setContentDescription(qf6.M0(2131754834, null));
            r7Var = r7Var4;
        }
        byte b = 13;
        if (r7Var != null) {
            r7Var.setOnClickListener(new t(r7Var, ojVar, b));
            zArr2 = zArr;
            r7Var.setDelegate(new qe((Object) pjVar, (Object) zArr2, (Object) rfdVar, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        o79 o79Var2 = new o79(context2);
        final l79 l79Var = new l79(R.raw.notify_toggle, pl.M(24.0f), pl.M(24.0f), true, null);
        l79Var.F(true);
        l79Var.h = true;
        l79Var.start();
        l79Var.I(40);
        l79Var.L(40);
        o79Var2.setScaleType(ImageView.ScaleType.CENTER);
        o79Var2.setAnimation(l79Var);
        o79Var2.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
        o79Var2.setBackground(wtb.f0(i7, 1, i2));
        viewGroup.addView(o79Var2, sye.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ii iiVar4 = iiVar;
        iiVar4.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final xb xbVar = new xb(context2, (byte) 1);
        linearLayout.addView(fv7Var, sye.l(0.5f, 0, es7.s4));
        fv7Var.setMinValue(0);
        fv7Var.setMaxValue(365);
        fv7Var.setWrapSelectorWheel(false);
        fv7Var.setFormatter(new e((byte) 18));
        final fv7 fv7Var3 = fv7Var;
        final long j4 = j3;
        dv7 dv7Var = new dv7() { // from class: ff
            @Override // dv7
            public final void e(fv7 fv7Var4, int i9) {
                rj.g(xb.this, null, 0L, 0L, j4 == j ? 1 : 0, fv7Var3, liVar, miVar);
            }
        };
        fv7Var3.setOnValueChangedListener(dv7Var);
        liVar.setMinValue(0);
        liVar.setMaxValue(23);
        linearLayout.addView(liVar, sye.l(0.2f, 0, es7.s4));
        liVar.setFormatter(new e((byte) 20));
        liVar.setOnValueChangedListener(dv7Var);
        miVar.setMinValue(0);
        miVar.setMaxValue(59);
        miVar.setValue(0);
        miVar.setFormatter(new e((byte) 21));
        linearLayout.addView(miVar, sye.l(0.3f, 0, es7.s4));
        miVar.setOnValueChangedListener(dv7Var);
        if (j2 > 0 && j2 != 2147483646) {
            long j5 = 1000 * j2;
            calendar2.setTimeInMillis(System.currentTimeMillis());
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            calendar2.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar2.getTimeInMillis()) / 86400000);
            calendar2.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                miVar.setValue(calendar2.get(12));
                liVar.setValue(calendar2.get(11));
                fv7Var3 = fv7Var3;
                fv7Var3.setValue(timeInMillis);
            } else {
                fv7Var3 = fv7Var3;
            }
        }
        final boolean[] zArr5 = {true};
        g(xbVar, null, 0L, 0L, j4 == j ? 1 : 0, fv7Var3, liVar, miVar);
        if (ConnectionsManager.getInstance(ygc.t0).isTestBackend()) {
            iArr = new int[]{0, 60, es7.W4, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{qf6.M0(2131748243, null), "Every minute", "Every 5 minutes", qf6.M0(2131748245, null), qf6.M0(2131748242, null), qf6.M0(2131748246, null), qf6.M0(2131748244, null), qf6.M0(2131748248, null), qf6.M0(2131748247, null), qf6.M0(2131748241, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{qf6.M0(2131748243, null), qf6.M0(2131748245, null), qf6.M0(2131748242, null), qf6.M0(2131748246, null), qf6.M0(2131748244, null), qf6.M0(2131748248, null), qf6.M0(2131748247, null), qf6.M0(2131748241, null)};
        }
        if (z) {
            calendar = calendar2;
            zArr3 = zArr2;
            i3 = i8;
            i4 = 0;
            iiVar2 = iiVar4;
            strArr2 = strArr;
            iArr2 = iArr;
            r7Var2 = r7Var;
            textView2 = textView;
            textView3 = textView2;
            r8 = textView3;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            int v = wtb.v(i8, wtb.p1(0.075f, i6));
            String[] strArr3 = strArr;
            int p1 = wtb.p1(0.1f, i6);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i6);
            i4 = 0;
            textView3.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
            int M = pl.M(14.0f);
            int v2 = wtb.v(v, p1);
            textView3.setBackground(wtb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i3 = i8;
            strArr2 = strArr3;
            dd7 dd7Var = new dd7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            dd7Var.run();
            frameLayout5.addView(textView3, sye.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ?? r2 = iiVar4;
            r2.addView(frameLayout5, sye.o(-1, -2));
            r7Var2 = r7Var;
            r8 = dd7Var;
            textView2 = frameLayout5;
            iiVar2 = r2;
        }
        xbVar.setPadding(pl.M(34.0f), i4, pl.M(34.0f), i4);
        xbVar.setGravity(17);
        xbVar.setTextColor(ojVar.g);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(pl.o());
        int i9 = ojVar.h;
        float[] fArr = new float[1];
        fArr[i4] = 24.0f;
        xbVar.setBackground(otb.e(i9, fArr));
        iiVar2.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
        int i10 = i3;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        xbVar.setOnClickListener(new View.OnClickListener() { // from class: bg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr5[0] = false;
                int i11 = j4 == j ? 1 : 0;
                fv7 fv7Var4 = fv7Var3;
                li liVar2 = liVar;
                mi miVar2 = miVar;
                boolean g = rj.g(null, null, 0L, 0L, i11, fv7Var4, liVar2, miVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, fv7Var4.getValue());
                calendar4.set(11, liVar2.getValue());
                calendar4.set(12, miVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                pjVar.y((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr6[0]);
                ((ly0) rfdVar.a).w0.run();
            }
        });
        ly0 ly0Var2 = (ly0) rfdVar.a;
        ly0Var2.N = frameLayout2;
        ly0Var2.show();
        ly0Var2.setOnDismissListener(new eg(runnable, zArr5));
        ly0Var2.o0(i10);
        ly0Var2.H(i10);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            r7Var3 = r7Var2;
            i5 = 1;
            o79Var = o79Var2;
            ly0Var = ly0Var2;
            textView3.setOnClickListener(new gh(frameLayout, stbVar, ly0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (dd7) r8));
        } else {
            ly0Var = ly0Var2;
            r7Var3 = r7Var2;
            i5 = 1;
            o79Var = o79Var2;
        }
        final gk5[] gk5VarArr = new gk5[i5];
        final ly0 ly0Var3 = ly0Var;
        final boolean[] zArr7 = zArr3;
        o79Var.setOnClickListener(new View.OnClickListener() { // from class: ee
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr8 = zArr7;
                byte b2 = 0;
                boolean z3 = zArr8[0];
                zArr8[0] = !z3;
                l79 l79Var2 = l79Var;
                int i11 = l79Var2.b0;
                if (z3) {
                    if (i11 < 40) {
                        l79Var2.I(40);
                    }
                    l79Var2.L(80);
                    l79Var2.start();
                } else {
                    if (i11 >= 40) {
                        l79Var2.I(0);
                    }
                    l79Var2.L(40);
                    l79Var2.start();
                }
                gk5[] gk5VarArr2 = gk5VarArr;
                gk5 gk5Var = gk5VarArr2[0];
                if (gk5Var != null) {
                    gk5Var.f(true);
                    gk5VarArr2[0] = null;
                }
                ah7 s1 = ah7.s1(ygc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = ah7.s1(ygc.t0).M0(Long.valueOf(-j6));
                gk5 gk5Var2 = new gk5(context, 3);
                gk5VarArr2[0] = gk5Var2;
                gk5Var2.s();
                gk5Var2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                gk5Var2.r(20.0f);
                gk5Var2.t(pl.M(12.0f), pl.M(4.0f), wtb.p1(0.25f, -16777216));
                if (oe2.V(M02)) {
                    M0 = qf6.M0(zArr8[0] ? 2131745567 : 2131745571, null);
                } else if (M02 != null || X12 == null) {
                    M0 = qf6.M0(zArr8[0] ? 2131745565 : 2131745569, null);
                } else if (j6 == j4) {
                    M0 = qf6.M0(zArr8[0] ? 2131745564 : 2131745568, null);
                } else {
                    M0 = qf6.a0(null, null, zArr8[0] ? 2131745566 : 2131745570, mhc.l(X12));
                }
                gk5Var2.u(M0);
                gk5Var2.d = 5000L;
                gk5Var2.o(1.0f, -((r7Var3 != null ? 42 : -8) + 20));
                gk5Var2.r0 = new ch(gk5Var2, b2);
                ly0 ly0Var4 = ly0Var3;
                ly0Var4.b.setClipToPadding(false);
                ly0Var4.b.setClipChildren(false);
                ly0Var4.b.addView(gk5Var2, sye.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                gk5Var2.w();
            }
        });
        return rfdVar;
    }

    public static rfd I(Context context, long j, pj pjVar, stb stbVar) {
        return H(context, j, -1L, 0, false, pjVar, null, new oj(stbVar), stbVar);
    }

    public static void J(Context context, long j, pj pjVar) {
        H(context, j, -1L, 0, false, pjVar, null, new oj(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, stb stbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        if (str == null) {
            str = qf6.M0(R.string.AppName, null);
        }
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = str;
        qdVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.j(str3, new be(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static qd M(Context context, stb stbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = str;
        qdVar.U = charSequence;
        alertDialog$Builder.j(str2, new be(runnable, (byte) 4));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        return qdVar;
    }

    public static m8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view == null) {
            return null;
        }
        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        m8Var.e = true;
        m8Var.c = (short) 220;
        m8Var.setOutsideTouchable(true);
        m8Var.setClippingEnabled(true);
        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
        m8Var.setFocusable(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
        m8Var.setInputMethodMode(2);
        m8Var.getContentView().setFocusableInTouchMode(true);
        float f3 = 0.0f;
        View view2 = view;
        float f4 = 0.0f;
        while (view2 != view.getRootView()) {
            f3 += view2.getX();
            f4 += view2.getY();
            view2 = (View) view2.getParent();
            if (view2 == null) {
                break;
            }
        }
        m8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
        m8Var.b();
        return m8Var;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, stb stbVar, nj7 nj7Var) {
        Activity X = pl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        qd[] qdVarArr = new qd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = str;
        qdVar.U = str2;
        qj qjVar = new qj(context);
        qjVar.setTextSize(1, 16.0f);
        int i2 = wtb.j5;
        uub.X(qjVar, i2, stbVar);
        uub.D(qjVar, wtb.Oi, stbVar);
        qjVar.setHint(str3);
        qjVar.setFocusable(true);
        qjVar.setInputType(147457);
        qjVar.setImeOptions(6);
        qjVar.setMaxLines(10);
        qjVar.setPadding(pl.M(16.0f), pl.M(11.0f), pl.M(16.0f), pl.M(11.0f));
        qjVar.setCursorWidth(1.5f);
        qjVar.B(wtb.q6, stbVar);
        if (str4 != null) {
            qjVar.setText(str4);
        }
        qjVar.setOnEditorActionListener(new jf(qjVar, i, nj7Var, qdVarArr, currentFocus, (byte) 0));
        qjVar.addTextChangedListener(new oi(i, qjVar));
        ShapeDrawable b0 = wtb.b0(pl.M(22.0f), wtb.p1(0.06f, wtb.v0(i2, stbVar)));
        qub K = uub.K(0.06f, i2);
        qjVar.setBackground(b0);
        uub.j(qjVar, b0, K, null, stbVar);
        LinearLayout i3 = ep9.i(context, 1);
        i3.addView(qjVar, sye.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(i3);
        qdVar.a = Math.min(pl.M(320.0f), (pl.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new kf(qjVar, i, nj7Var, b));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new e((byte) 19));
        qdVarArr[0] = qdVar;
        if (eVar != null) {
            pl.W2(X, eVar.getClassGuid());
        }
        qd qdVar2 = qdVarArr[0];
        qdVar2.k0 = false;
        qdVar2.setOnDismissListener(new lf(qjVar, eVar, X, b));
        qdVarArr[0].setOnShowListener(new mf(qjVar, b));
        qdVarArr[0].show();
        qjVar.setSelection(qjVar.getText().length());
    }

    public static void P(Context context, e eVar, stb stbVar, nj7 nj7Var) {
        O(context, eVar, qf6.M0(2131744440, null), qf6.M0(2131744447, null), qf6.M0(2131744421, null), null, 12, qf6.M0(2131751710, null), stbVar, nj7Var);
    }

    public static rfd Q(Context context, long j, final pj pjVar, stb stbVar, int i) {
        int i2;
        int i3;
        int w0 = wtb.w0(null, wtb.j5, false);
        int w02 = wtb.w0(null, wtb.h5, false);
        wtb.w0(null, wtb.Aj, false);
        wtb.w0(null, wtb.Ej, false);
        wtb.w0(null, wtb.E8, false);
        wtb.w0(null, wtb.G8, false);
        int i4 = wtb.i6;
        wtb.w0(null, i4, false);
        int w03 = wtb.w0(null, wtb.Ji, false);
        int w04 = wtb.w0(null, wtb.Fi, false);
        wtb.w0(null, wtb.Hi, false);
        if (context == null) {
            return null;
        }
        final rfd rfdVar = new rfd(context, stbVar);
        ((ly0) rfdVar.a).u0 = false;
        final fv7 fv7Var = new fv7(context, stbVar);
        fv7Var.setTextColor(w0);
        fv7Var.setTextOffset(pl.M(10.0f));
        fv7Var.setItemCount(5);
        final jj jjVar = new jj(context, stbVar);
        jjVar.setWrapSelectorWheel(true);
        jjVar.setAllItemsCount(24);
        jjVar.setItemCount(5);
        jjVar.setTextColor(w0);
        jjVar.setTextOffset(-pl.M(10.0f));
        final kj kjVar = new kj(context, stbVar);
        kjVar.setWrapSelectorWheel(true);
        kjVar.setAllItemsCount(60);
        kjVar.setItemCount(5);
        kjVar.setTextColor(w0);
        kjVar.setTextOffset(-pl.M(34.0f));
        ii iiVar = new ii(context, fv7Var, jjVar, kjVar, (byte) 7);
        iiVar.setOrientation(1);
        LinearLayout i5 = ep9.i(context, 1);
        iiVar.addView(i5, sye.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(i == 1 ? 2131744011 : 2131746809, null));
        textView.setTextColor(w0);
        zt2.s(textView, 1, 20.0f);
        i5.addView(textView, sye.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new p8((byte) 2));
        TextView textView2 = new TextView(context);
        uub.X(textView2, wtb.z6, stbVar);
        zt2.q(14.0f, 1, 2131746808, textView2, null);
        i5.addView(textView2, sye.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new p8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        iiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i6 = calendar.get(1);
        ku2 ku2Var = ah7.s1(ygc.t0).n4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ku2Var.g(timeUnit) << 1;
        final long g2 = ah7.s1(ygc.t0).n4.j.g(timeUnit) - 86400;
        final xb xbVar = new xb(context, (byte) 8);
        linearLayout.addView(fv7Var, sye.l(0.5f, 0, es7.s4));
        fv7Var.setMinValue(0);
        fv7Var.setMaxValue(365);
        fv7Var.setWrapSelectorWheel(false);
        fv7Var.setFormatter(new ge(i6, (byte) 1));
        final int i7 = i == 1 ? 5 : 3;
        dv7 dv7Var = new dv7() { // from class: cg
            @Override // dv7
            public final void e(fv7 fv7Var2, int i8) {
                rj.g(xb.this, null, g, g2, i7, fv7Var, jjVar, kjVar);
            }
        };
        fv7Var.setOnValueChangedListener(dv7Var);
        jjVar.setMinValue(0);
        jjVar.setMaxValue(23);
        linearLayout.addView(jjVar, sye.l(0.2f, 0, es7.s4));
        jjVar.setFormatter(new e((byte) 23));
        jjVar.setOnValueChangedListener(dv7Var);
        kjVar.setMinValue(0);
        kjVar.setMaxValue(59);
        kjVar.setValue(0);
        kjVar.setFormatter(new e((byte) 24));
        linearLayout.addView(kjVar, sye.l(0.3f, 0, es7.s4));
        kjVar.setOnValueChangedListener(dv7Var);
        if (j <= 0 || j == 2147483646) {
            i2 = w02;
            i3 = i4;
        } else {
            long j2 = 1000 * j;
            i2 = w02;
            i3 = i4;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                kjVar.setValue(calendar.get(12));
                jjVar.setValue(calendar.get(11));
                fv7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(xbVar, null, g, g2, i7, fv7Var, jjVar, kjVar);
        xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(pl.o());
        xbVar.setBackground(otb.e(w04, 8.0f));
        iiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 4));
        final int i8 = i7;
        xbVar.setOnClickListener(new View.OnClickListener() { // from class: dg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j3 = g;
                long j4 = g2;
                byte b = i8;
                fv7 fv7Var2 = fv7Var;
                jj jjVar2 = jjVar;
                kj kjVar2 = kjVar;
                boolean g3 = rj.g(null, null, j3, j4, b, fv7Var2, jjVar2, kjVar2);
                long epochMilli = LocalDate.now().plusDays(fv7Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, jjVar2.getValue());
                calendar2.set(12, kjVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                pjVar.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((ly0) rfdVar.a).w0.run();
            }
        });
        d5f.b(xbVar, 0.02f, 1.2f);
        xb xbVar2 = new xb(context, (byte) 9);
        xbVar2.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        xbVar2.setGravity(17);
        xbVar2.setText(qf6.M0(i == 1 ? 2131748214 : 2131746806, null));
        xbVar2.setTextColor(w04);
        xbVar2.setTextSize(1, 14.0f);
        int M = pl.M(8.0f);
        int i9 = wtb.d6;
        int w05 = wtb.w0(null, i9, false);
        int w06 = wtb.w0(null, i3, false);
        fg0 i0 = wtb.i0(M, M, M, M, w05, w06, w06);
        qub M2 = uub.M(i9);
        qub M3 = uub.M(i3);
        xbVar2.setBackground(i0);
        uub.j(xbVar2, i0, M2, M3, null);
        iiVar.addView(xbVar2, sye.t(-1, 48, 83, 16, 0, 16, 16));
        xbVar2.setOnClickListener(new c0(zArr, pjVar, rfdVar, (byte) 3));
        d5f.b(xbVar2, 0.02f, 1.2f);
        ly0 ly0Var = (ly0) rfdVar.a;
        ly0Var.N = iiVar;
        ly0Var.show();
        ly0Var.setOnDismissListener(new h5(zArr));
        ly0Var.o0(i2);
        ly0Var.H(i2);
        return rfdVar;
    }

    public static qd R(e eVar, stb stbVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        oa6 oa6Var = new oa6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(qf6.M0(2131753970, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new dj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        oa6Var.setText(spannableString);
        oa6Var.setTextSize(1, 16.0f);
        uub.G(oa6Var, wtb.k5, stbVar);
        uub.C(oa6Var, wtb.l5, stbVar);
        oa6Var.setPadding(pl.M(23.0f), 0, pl.M(23.0f), 0);
        oa6Var.setMovementMethod(new ll(b));
        uub.X(oa6Var, wtb.j5, stbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, eVar.getParentActivity());
        alertDialog$Builder.n(oa6Var);
        String M0 = qf6.M0(2131753971, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.j(qf6.M0(2131753969, null), new h6(eVar, (byte) 3));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        return qdVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, stb stbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        alertDialog$Builder.a.S = qf6.M0(2131748330, null);
        fv7 fv7Var = new fv7(context, null);
        fv7Var.setMinValue(0);
        fv7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            fv7Var.setValue(i);
        } else if (i == 30) {
            fv7Var.setValue(16);
        } else if (i == 60) {
            fv7Var.setValue(17);
        } else if (i == 3600) {
            fv7Var.setValue(18);
        } else if (i == 86400) {
            fv7Var.setValue(19);
        } else if (i == 604800) {
            fv7Var.setValue(20);
        } else if (i == 0) {
            fv7Var.setValue(0);
        }
        fv7Var.setFormatter(new jg((byte) 8));
        alertDialog$Builder.n(fv7Var);
        alertDialog$Builder.g(qf6.M0(2131751311, null), new o(encryptedChat, fv7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, vtb vtbVar, utb utbVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        qj qjVar = new qj(parentActivity);
        String str2 = null;
        qjVar.setBackground(null);
        uub.F(qjVar, wtb.u5, wtb.v5, wtb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = qf6.M0(2131748001, null);
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.j(qf6.M0(2131751710, null), new dx9((byte) 26));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(pl.U2(qf6.M0(2131751071, null)));
        } else {
            textView.setText(qf6.M0(2131751072, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(pl.M(23.0f), pl.M(12.0f), pl.M(23.0f), pl.M(6.0f));
        int i3 = wtb.j5;
        uub.X(textView, i3, null);
        linearLayout.addView(textView, sye.o(-1, -2));
        qjVar.setTextSize(1, 16.0f);
        uub.X(qjVar, i3, null);
        qjVar.setMaxLines(1);
        qjVar.setLines(1);
        qjVar.setInputType(16385);
        qjVar.setGravity(51);
        qjVar.setSingleLine(true);
        qjVar.setImeOptions(6);
        qjVar.B(wtb.G6, null);
        qjVar.setCursorSize(pl.M(20.0f));
        qjVar.setCursorWidth(1.5f);
        qjVar.setPadding(0, pl.M(4.0f), 0, 0);
        linearLayout.addView(qjVar, sye.t(-1, 36, 51, 24, 6, 24, 0));
        qjVar.setOnEditorActionListener(new uh((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        a10.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        a10.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        a10.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        a10.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        a10.r(16711680, hashMap, "Red", 16711807, "Rose");
        a10.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        a10.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        a10.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        a10.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        a10.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        a10.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        a10.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        a10.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        a10.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        a10.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        a10.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        a10.r(65280, hashMap, "Green", 43115, "Jade");
        a10.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        a10.r(776785, hashMap, "Malachite", 10026904, "Mint");
        a10.r(11394989, hashMap, "Moss", 3234721, "Azure");
        a10.r(es7.d4, hashMap, "Blue", 18347, "Cobalt");
        a10.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        a10.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        a10.r(128, hashMap, "Navy", 3101086, "Sapphire");
        a10.r(7788522, hashMap, "Sky", 32896, "Teal");
        a10.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        a10.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        a10.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        a10.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        a10.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        a10.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        a10.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        a10.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        a10.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        a10.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        a10.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        a10.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        a10.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        a10.r(15653316, hashMap, "Almond", 16776656, "Cream");
        a10.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        a10.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        a10.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        a10.r(16777215, hashMap, "White", 8421504, "Gray");
        a10.r(0, hashMap, "Black", 15266260, "Chrome");
        a10.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        a10.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        a10.r(2499381, hashMap, "Steel", 5220413, "Apple");
        a10.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        a10.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        utb i4 = utbVar == null ? wtb.B0().i(false) : utbVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = pl.q(wtb.r0())[0];
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        Iterator it = hashMap.entrySet().iterator();
        int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        while (true) {
            b = 2;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Integer num = (Integer) entry.getKey();
            int red2 = Color.red(num.intValue());
            int i6 = (red + red2) / 2;
            int i7 = red - red2;
            int green2 = green - Color.green(num.intValue());
            int blue2 = blue - Color.blue(num.intValue());
            int i8 = ((green2 << 2) * green2) + ((((i6 + 512) * i7) * i7) >> 8) + ((((767 - i6) * blue2) * blue2) >> 8);
            if (i8 < i5) {
                str2 = (String) entry.getValue();
                i5 = i8;
            }
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = x07.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        qjVar.setText(str);
        qjVar.setSelection(qjVar.length());
        mf mfVar = new mf(qjVar, b);
        qd qdVar = alertDialog$Builder.a;
        qdVar.setOnShowListener(mfVar);
        eVar.showDialog(qdVar);
        qjVar.requestFocus();
        qdVar.c(-1).setOnClickListener(new vh(eVar, qjVar, utbVar, vtbVar, qdVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, qic qicVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int w0 = wtb.w0(null, wtb.j5, false);
        int w02 = wtb.w0(null, wtb.h5, false);
        wtb.w0(null, wtb.Aj, false);
        wtb.w0(null, wtb.Ej, false);
        wtb.w0(null, wtb.E8, false);
        wtb.w0(null, wtb.G8, false);
        wtb.w0(null, wtb.i6, false);
        wtb.w0(null, wtb.Ji, false);
        wtb.w0(null, wtb.Fi, false);
        wtb.w0(null, wtb.Hi, false);
        final byte b2 = 1;
        ly0 i4 = op8.i(activity, false, 1, null);
        i4.u0 = false;
        hi hiVar = new hi(activity, null);
        ii iiVar = new ii(activity, hiVar);
        iiVar.setOrientation(0);
        iiVar.setWeightSum(1.0f);
        hiVar.setAllItemsCount(24);
        hiVar.setItemCount(5);
        hiVar.setTextColor(w0);
        hiVar.setGravity(5);
        hiVar.setTextOffset(-pl.M(12.0f));
        ji jiVar = new ji(activity, null);
        jiVar.setWrapSelectorWheel(true);
        jiVar.setAllItemsCount(60);
        jiVar.setItemCount(5);
        jiVar.setTextColor(w0);
        jiVar.setGravity(3);
        jiVar.setTextOffset(pl.M(12.0f));
        final rg rgVar = new rg(i2, i3, hiVar, jiVar, i, iiVar);
        iiVar.addView(hiVar, sye.l(0.5f, 0, es7.s4));
        hiVar.setFormatter(new jg((byte) 9));
        hiVar.setOnValueChangedListener(new dv7() { // from class: sg
            @Override // dv7
            public final void e(fv7 fv7Var, int i5) {
                byte b3 = b;
                rg rgVar2 = rgVar;
                switch (b3) {
                    case 0:
                        rgVar2.a(Boolean.TRUE);
                        break;
                    default:
                        rgVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        iiVar.addView(jiVar, sye.l(0.5f, 0, es7.s4));
        jiVar.setFormatter(new jg((byte) 10));
        jiVar.setOnValueChangedListener(new dv7() { // from class: sg
            @Override // dv7
            public final void e(fv7 fv7Var, int i5) {
                byte b3 = b2;
                rg rgVar2 = rgVar;
                switch (b3) {
                    case 0:
                        rgVar2.a(Boolean.TRUE);
                        break;
                    default:
                        rgVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        rgVar.a(Boolean.FALSE);
        ki kiVar = new ki(activity, hiVar, jiVar);
        kiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 8));
        kiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
        kiVar.addView(iiVar, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        b61 b61Var = new b61(null, activity, true);
        b61Var.setRoundRadius(24);
        b61Var.i(qf6.M0(2131745385, null), false, true);
        b61Var.setOnClickListener(new g5(r1, b2));
        kiVar.addView(b61Var, sye.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = kiVar;
        i4.show();
        i4.setOnDismissListener(new lf(qicVar, hiVar, jiVar, b2));
        i4.o0(w02);
        i4.H(w02);
        ly0[] ly0VarArr = {i4};
    }

    public static qd V(Activity activity, final long j, final long j2, String str, final Runnable runnable, stb stbVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = ah7.s1(ygc.t0).Z3;
        boolean z = true;
        final int[] iArr = new int[1];
        if (j != 0) {
            int i = sharedPreferences.getInt(str2, 0);
            iArr[0] = i;
            if (i == 3) {
                iArr[0] = 2;
            } else if (i == 2) {
                iArr[0] = 3;
            }
            strArr = new String[]{qf6.M0(2131743252, null), qf6.M0(2131745079, null), qf6.M0(2131748466, null), qf6.M0(2131743251, null)};
        } else {
            int i2 = sharedPreferences.getInt(str2, 0);
            iArr[0] = i2;
            if (i2 == 0) {
                iArr[0] = 1;
            } else if (i2 == 1) {
                iArr[0] = 2;
            } else if (i2 == 2) {
                iArr[0] = 0;
            }
            strArr = new String[]{qf6.M0(2131743251, null), qf6.M0(2131743252, null), qf6.M0(2131745079, null), qf6.M0(2131748466, null), qf6.M0(2131747535, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout l = zt2.l(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
            t79Var.setTag(Integer.valueOf(i3));
            a(t79Var, wtb.g7, wtb.E5, stbVar);
            t79Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            l.addView(t79Var);
            t79Var.setOnClickListener(new View.OnClickListener() { // from class: xf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ah7.s1(ygc.t0).Z3.edit();
                    long j3 = j;
                    String str3 = str2;
                    if (j3 != 0) {
                        int i4 = iArr2[0];
                        if (i4 == 0) {
                            edit.putInt(str3, 0);
                        } else if (i4 == 1) {
                            edit.putInt(str3, 1);
                        } else if (i4 == 2) {
                            edit.putInt(str3, 3);
                        } else if (i4 == 3) {
                            edit.putInt(str3, 2);
                        }
                        fu7.n(ygc.t0).f(j3, j2);
                    } else {
                        int i5 = iArr2[0];
                        if (i5 == 0) {
                            edit.putInt(str3, 2);
                        } else if (i5 == 1) {
                            edit.putInt(str3, 0);
                        } else if (i5 == 2) {
                            edit.putInt(str3, 1);
                        } else if (i5 == 3) {
                            edit.putInt(str3, 3);
                        } else if (i5 == 4) {
                            edit.putInt(str3, 4);
                        }
                        if (str3.equals("vibrate_channel")) {
                            fu7.n(ygc.t0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            fu7.n(ygc.t0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = ygc.t0;
                            if (equals) {
                                fu7.n(i6).g(4);
                            } else {
                                fu7.n(i6).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z = true;
        }
        String M0 = qf6.M0(2131743253, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(qf6.M0(2131752562, null), null);
        return qdVar;
    }

    public static qd W(Context context, stb stbVar, String[] strArr, int i, String str, String str2, mv2 mv2Var) {
        stb stbVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    stbVar2 = stbVar;
                    z = true;
                    break;
                }
            }
        }
        stbVar2 = stbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, context);
        int i2 = wtb.L5;
        alertDialog$Builder.l(i, 72, wtb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder U2 = pl.U2(str);
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = U2;
        alertDialog$Builder.j(qf6.M0(z ? 2131747014 : 2131752882, null), new ig(z, (Object) context, (Object) atomicBoolean, (Object) mv2Var, (byte) 0));
        alertDialog$Builder.g(qf6.M0(2131752877, null), new o(atomicBoolean, mv2Var, (byte) 6));
        qdVar.setOnDismissListener(new pf(atomicBoolean, mv2Var, b));
        return qdVar;
    }

    public static void X(int i, long j, int i2, qic qicVar) {
        Y(i, j, i2, qicVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, qic qicVar, long j2) {
        stb x73Var;
        stb stbVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long M1 = ah7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = vh3.j(ah7.s1(i).P2(j));
        }
        long j3 = i2 * M1;
        c3b.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            qicVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = M1;
        final ke keVar = new ke(i, j3, j, qicVar, j4, (byte) 1);
        if (j4 <= ah7.s1(i).a4.getLong(op8.n(j, "ask_paid_message_", "_price"), 0L)) {
            keVar.run();
            return true;
        }
        Activity v0 = pl.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                stbVar = null;
                String r = vh3.r(i, j);
                if (oe2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) pl.U2(qf6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, qf6.M0(2131748297, null), spannableStringBuilder, qf6.M0(2131748310, null), qf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new qic() { // from class: ue
                    @Override // qic
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = ah7.s1(i4).a4.edit();
                            long j5 = j;
                            edit.putLong(op8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            c3b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        pl.e3(keVar);
                    }
                }, stbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                x73Var = S.getResourceProvider();
                stbVar = x73Var;
                String r2 = vh3.r(i, j);
                if (oe2.o0(i, j)) {
                    r2 = lr4.i(i, j);
                } else if (S instanceof cw1) {
                    cw1 cw1Var = (cw1) S;
                    if (cw1Var.v4 && cw1Var.a() == j && (chat = cw1Var.u4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = vh3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) pl.U2(qf6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) pl.U2(qf6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) pl.U2(qf6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) pl.U2(qf6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, qf6.M0(2131748297, null), spannableStringBuilder2, qf6.M0(2131748310, null), qf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new qic() { // from class: ue
                            @Override // qic
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = ah7.s1(i4).a4.edit();
                                    long j5 = j;
                                    edit.putLong(op8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    c3b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                pl.e3(keVar);
                            }
                        }, stbVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) pl.U2(qf6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, qf6.M0(2131748297, null), spannableStringBuilder22, qf6.M0(2131748310, null), qf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new qic() { // from class: ue
                    @Override // qic
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = ah7.s1(i4).a4.edit();
                            long j5 = j;
                            edit.putLong(op8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            c3b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        pl.e3(keVar);
                    }
                }, stbVar, true);
                return true;
            }
        }
        x73Var = new x73();
        stbVar = x73Var;
        String r22 = vh3.r(i, j);
        if (oe2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) pl.U2(qf6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, qf6.M0(2131748297, null), spannableStringBuilder222, qf6.M0(2131748310, null), qf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new qic() { // from class: ue
            @Override // qic
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = ah7.s1(i4).a4.edit();
                    long j5 = j;
                    edit.putLong(op8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    c3b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                pl.e3(keVar);
            }
        }, stbVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, qic qicVar) {
        stb x73Var;
        stb stbVar;
        if (arrayList.isEmpty()) {
            qicVar.a(new HashMap());
            return false;
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        long j2 = 0;
        boolean z = true;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Long l = (Long) obj;
            int i5 = i3;
            long longValue = l.longValue();
            long M1 = ah7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = vh3.j(ah7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            c3b.v(i, false).P.put(l, Integer.valueOf(i2));
            if (M1 > j3) {
                i5++;
            }
            if (M1 > j3 && z && ah7.s1(i).a4.getLong(op8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            qicVar.a(hashMap);
            return false;
        }
        Activity v0 = pl.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                stbVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) pl.U2(qf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) pl.U2(qf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', qf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, qf6.M0(2131748297, null), spannableStringBuilder, qf6.M0(2131748310, null), qf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new te(i, max, stbVar, qicVar, v0, arrayList, hashMap), stbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                x73Var = S.getResourceProvider();
                stbVar = x73Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) pl.U2(qf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) pl.U2(qf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', qf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, qf6.M0(2131748297, null), spannableStringBuilder2, qf6.M0(2131748310, null), qf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new te(i, max, stbVar, qicVar, v0, arrayList, hashMap), stbVar, true);
                return true;
            }
        }
        x73Var = new x73();
        stbVar = x73Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) pl.U2(qf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) pl.U2(qf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', qf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, qf6.M0(2131748297, null), spannableStringBuilder22, qf6.M0(2131748310, null), qf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new te(i, max, stbVar, qicVar, v0, arrayList, hashMap), stbVar, true);
        return true;
    }

    public static void a(t79 t79Var, int i, int i2, stb stbVar) {
        for (int i3 = 0; i3 < t79Var.getChildCount(); i3++) {
            View childAt = t79Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                uub.O((RadioButton) childAt, i, i2, stbVar);
                return;
            }
        }
        t79Var.a(wtb.v0(i, stbVar), wtb.v0(i2, stbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = ah7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = vh3.j(ah7.s1(i).P2(j));
        }
        return M1 > 0 && M1 > ah7.s1(i).a4.getLong(op8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = 1;
        int i2 = calendar.get(1);
        int i3 = calendar.get(2);
        int i4 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i5 = calendar.get(1);
        int i6 = calendar.get(2);
        int i7 = calendar.get(5);
        fv7Var3.setMaxValue(i5);
        fv7Var3.setMinValue(i2);
        int value = fv7Var3.getValue();
        fv7Var2.setMaxValue(value == i5 ? i6 : 11);
        fv7Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = fv7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        fv7Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        fv7Var.setMinValue(i);
    }

    public static void b0(qj qjVar, qd qdVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            pl.v1(qjVar);
            String obj = qjVar.getText().toString();
            int i = wtb.a;
            vtb vtbVar = new vtb();
            vtbVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            vtbVar.a = obj;
            wtb.g0 = wtb.Z0(wtb.I.j0);
            vtbVar.F = ygc.t0;
            wtb.v1(vtbVar, true, true, false);
            es7.e().k(es7.r4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), vtbVar);
            qdVar.dismiss();
            SharedPreferences e1 = ah7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), qf6.M0(2131751667, null), 1).show();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public static long c(b61 b61Var, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3, fv7 fv7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((fv7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (fv7Var2.getValue() - 120) % 12);
        fv7Var.setMinValue(1);
        fv7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = fv7Var.getValue();
        int value3 = fv7Var3.getValue();
        int value4 = fv7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (b61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            b61Var.setText(qf6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qd c0(final int i, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (tL_error != null && tL_error.code != 406 && (str = tL_error.text) != null) {
            if ("BALANCE_TOO_LOW".equalsIgnoreCase(str)) {
                final long l = c3b.l(tLObject);
                if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                    m = vh3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                    m = vh3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) {
                    m = vh3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_forwardMessages) {
                    m = vh3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                    m = vh3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                } else {
                    j = 0;
                    if (l > 0) {
                        c3b.v(i, false).n(new Runnable() { // from class: ah
                            @Override // java.lang.Runnable
                            public final void run() {
                                stb x73Var;
                                Activity v0 = pl.v0();
                                e S = LaunchActivity.S();
                                if (!PhotoViewer.r0().V0()) {
                                    if (S == null) {
                                        x73Var = null;
                                    } else if (!S.hasShownSheet()) {
                                        x73Var = S.getResourceProvider();
                                    }
                                    stb stbVar = x73Var;
                                    int i2 = i;
                                    long j2 = j;
                                    new v4b(v0, stbVar, l, 13, vh3.r(i2, j2), new sc((byte) 10), j2).show();
                                }
                                x73Var = new x73();
                                stb stbVar2 = x73Var;
                                int i22 = i;
                                long j22 = j;
                                new v4b(v0, stbVar2, l, 13, vh3.r(i22, j22), new sc((byte) 10), j22).show();
                            }
                        }, true, true);
                        return null;
                    }
                }
                j = m;
                if (l > 0) {
                }
            } else {
                if (tL_error.text.equals("JOIN_GUARD_TIMEOUT")) {
                    r0(eVar, qf6.M0(2131749112, null), qf6.M0(2131749113, null), null);
                    return null;
                }
                boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                    long m2 = vh3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    if (m2 >= 0) {
                        str2 = mhc.k(ah7.s1(i).X1(Long.valueOf(m2)), true);
                    } else {
                        TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-m2));
                        str2 = M0 != null ? M0.title : "";
                    }
                    r0(eVar == null ? LaunchActivity.Q() : eVar, qf6.M0(2131748282, null), qf6.a0(null, null, 2131748283, str2), null);
                    ah7.s1(i).k2(0, m2);
                    return null;
                }
                boolean z2 = tLObject instanceof TLRPC.TL_messages_initHistoryImport;
                if (z2 || (tLObject instanceof TLRPC.TL_messages_checkHistoryImportPeer) || (tLObject instanceof TLRPC.TL_messages_checkHistoryImport) || (tLObject instanceof TLRPC.TL_messages_startHistoryImport)) {
                    TLRPC.InputPeer inputPeer = z2 ? ((TLRPC.TL_messages_initHistoryImport) tLObject).peer : tLObject instanceof TLRPC.TL_messages_startHistoryImport ? ((TLRPC.TL_messages_startHistoryImport) tLObject).peer : null;
                    e Q = eVar == null ? LaunchActivity.Q() : eVar;
                    if (tL_error.text.contains("USER_IS_BLOCKED")) {
                        r0(Q, qf6.M0(2131748999, null), qf6.M0(2131748998, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                        r0(Q, qf6.M0(2131748999, null), qf6.M0(2131748990, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            r0(Q, qf6.M0(2131748999, null), qf6.M0(2131749004, null), null);
                            return null;
                        }
                        r0(Q, qf6.M0(2131748999, null), qf6.M0(2131749005, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                        r0(Q, qf6.M0(2131748999, null), qf6.M0(2131749001, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                        r0(Q, qf6.M0(2131748999, null), qf6.M0(2131749003, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                        r0(Q, qf6.M0(2131748999, null), qf6.M0(2131749000, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                        r0(Q, qf6.M0(2131748999, null), qf6.M0(2131749002, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                        r0(Q, qf6.M0(2131748999, null), qf6.M0(2131748997, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        j0(tL_error.text, Q);
                        return null;
                    }
                    r0(Q, qf6.M0(2131748999, null), qf6.M0(2131751062, null) + "\n" + tL_error.text, null);
                } else {
                    if ((tLObject instanceof TL_account.saveSecureValue) || (tLObject instanceof TL_account.getAuthorizationForm)) {
                        e Q2 = eVar == null ? LaunchActivity.Q() : eVar;
                        if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                            r0(Q2, null, qf6.M0(2131748925, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            r0(Q2, null, qf6.M0(2131750639, null), null);
                            return null;
                        }
                        if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                            u0(Q2.getParentActivity(), qf6.M0(2131743459, null), true);
                            return null;
                        }
                        r0(Q2, null, qf6.M0(2131751062, null) + "\n" + tL_error.text, null);
                        return null;
                    }
                    boolean z3 = tLObject instanceof TLRPC.TL_channels_joinChannel;
                    int i2 = es7.M0;
                    if (z3 || (tLObject instanceof TLRPC.TL_channels_editAdmin) || (tLObject instanceof TLRPC.TL_channels_inviteToChannel) || (tLObject instanceof TLRPC.TL_messages_addChatUser) || (tLObject instanceof TLRPC.TL_messages_startBot) || (tLObject instanceof TLRPC.TL_channels_editBanned) || (tLObject instanceof TLRPC.TL_messages_editChatDefaultBannedRights) || (tLObject instanceof TLRPC.TL_messages_editChatAdmin) || (tLObject instanceof TLRPC.TL_messages_migrateChat) || (tLObject instanceof TL_phone.inviteToGroupCall)) {
                        String str3 = tL_error.text;
                        if (eVar != null) {
                            if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                return null;
                            }
                            if (eVar.getParentActivity() != null) {
                                eVar.showDialog(new k86(5, i, null, eVar.getParentActivity(), eVar));
                                return null;
                            }
                            if (z3 || (tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                eVar.presentFragment(new a3c(0));
                                return null;
                            }
                            eVar.presentFragment(new a3c(1));
                            return null;
                        }
                        if (str3.equals("PEER_FLOOD")) {
                            es7.f(i).k(i2, 1);
                            return null;
                        }
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_createChat) {
                            e Q3 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q3.getParentActivity() != null) {
                                    Q3.showDialog(new k86(5, i, null, Q3.getParentActivity(), Q3));
                                    return null;
                                }
                                Q3.presentFragment(new a3c(2));
                                return null;
                            }
                            e eVar2 = Q3;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                j0(tL_error.text, eVar2);
                                return null;
                            }
                            e0(tL_error, eVar2, false, false, tLObject);
                            return null;
                        }
                        if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                            e Q4 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q4.getParentActivity() != null) {
                                    Q4.showDialog(new k86(5, i, null, Q4.getParentActivity(), Q4));
                                    return null;
                                }
                                Q4.presentFragment(new a3c(2));
                                return null;
                            }
                            e eVar3 = Q4;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                j0(tL_error.text, eVar3);
                                return null;
                            }
                            e0(tL_error, eVar3, false, false, tLObject);
                            return null;
                        }
                        if (tLObject instanceof TLRPC.TL_messages_editMessage) {
                            if (!tL_error.text.equals("MESSAGE_NOT_MODIFIED")) {
                                if (eVar != null) {
                                    r0(eVar, null, qf6.M0(2131751228, null), null);
                                    return null;
                                }
                                t0(qf6.M0(2131751228, null), null);
                                return null;
                            }
                        } else {
                            if (z || (tLObject instanceof TL_ephemeral.TL_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) || (tLObject instanceof TLRPC.TL_messages_forwardMessages) || (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) || (tLObject instanceof TLRPC.TL_messages_sendScheduledMessages)) {
                                long m3 = z ? vh3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? vh3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof TL_ephemeral.TL_sendMessage ? vh3.m(((TL_ephemeral.TL_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendInlineBotResult ? vh3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_forwardMessages ? vh3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer) : tLObject instanceof TLRPC.TL_messages_sendMultiMedia ? vh3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendScheduledMessages ? vh3.m(((TLRPC.TL_messages_sendScheduledMessages) tLObject).peer) : 0L;
                                String str4 = tL_error.text;
                                if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                    String str5 = tL_error.text;
                                    str5.getClass();
                                    switch (str5) {
                                        case "USER_BANNED_IN_CHANNEL":
                                            es7.f(i).k(i2, 5);
                                            break;
                                        case "PEER_FLOOD":
                                            es7.f(i).k(i2, 0);
                                            break;
                                        case "SCHEDULE_TOO_MUCH":
                                            t0(qf6.M0(2131748272, null), eVar);
                                            break;
                                    }
                                    return null;
                                }
                                String str6 = tL_error.text;
                                TLRPC.Chat M02 = m3 < 0 ? ah7.s1(i).M0(Long.valueOf(-m3)) : null;
                                String str7 = tL_error.text;
                                str7.getClass();
                                switch (str7.hashCode()) {
                                    case -1813346101:
                                        if (str7.equals("CHAT_SEND_VOICES_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case -1755013292:
                                        if (str7.equals("CHAT_SEND_PLAIN_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case -1463451737:
                                        if (str7.equals("CHAT_SEND_AUDIOS_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case -446466679:
                                        if (str7.equals("CHAT_SEND_POLL_FORBIDDEN")) {
                                            c = 3;
                                            break;
                                        }
                                        break;
                                    case 469767429:
                                        if (str7.equals("CHAT_SEND_DOCS_FORBIDDEN")) {
                                            c = 4;
                                            break;
                                        }
                                        break;
                                    case 788688112:
                                        if (str7.equals("CHAT_SEND_ROUNDVIDEOS_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case 963091938:
                                        if (str7.equals("CHAT_SEND_VIDEOS_FORBIDDEN")) {
                                            c = 6;
                                            break;
                                        }
                                        break;
                                    case 1100757753:
                                        if (str7.equals("CHAT_SEND_GIFS_FORBIDDEN")) {
                                            c = 7;
                                            break;
                                        }
                                        break;
                                    case 1146489803:
                                        if (str7.equals("CHAT_SEND_PHOTOS_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case 1701620704:
                                        if (str7.equals("CHAT_SEND_STICKERS_FORBIDDEN")) {
                                            c = '\t';
                                            break;
                                        }
                                        break;
                                }
                                /*  JADX ERROR: Method code generation error
                                    java.lang.NullPointerException: Switch insn not found in header
                                    	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
                                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
                                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                    	at jadx.core.ProcessClass.process(ProcessClass.java:79)
                                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
                                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
                                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
                                    */
                                /*
                                    Method dump skipped, instructions count: 2628
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: rj.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):qd");
                            }

                            public static void d(fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i = 1;
                                int i2 = calendar.get(1);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(5);
                                fv7Var3.setMinValue(i2);
                                int value = fv7Var3.getValue();
                                fv7Var2.setMinValue(value == i2 ? i3 : 0);
                                int value2 = fv7Var2.getValue();
                                if (value == i2 && value2 == i3) {
                                    i = i4;
                                }
                                fv7Var.setMinValue(i);
                            }

                            public static void d0(Context context, stb stbVar, String str, TLRPC.WebPage webPage, final qic qicVar, t72 t72Var) {
                                Activity X = pl.X(context);
                                final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                final qd[] qdVarArr = new qd[1];
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                                String M0 = qf6.M0(2131746867, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = qf6.M0(2131746868, null);
                                final vi viVar = new vi(context);
                                viVar.setTextSize(1, 16.0f);
                                int i = wtb.j5;
                                uub.X(viVar, i, stbVar);
                                uub.D(viVar, wtb.Oi, stbVar);
                                viVar.setHint(qf6.M0(2131746866, null));
                                viVar.setInputType(17);
                                viVar.setImeOptions(6);
                                viVar.setMaxLines(10);
                                viVar.setSingleLine(false);
                                viVar.setPadding(pl.M(16.0f), pl.M(13.0f), pl.M(16.0f), pl.M(13.0f));
                                viVar.setCursorWidth(1.5f);
                                viVar.B(wtb.q6, stbVar);
                                if (str != null) {
                                    viVar.setText(str);
                                    viVar.setSelection(str.length());
                                }
                                viVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: pg
                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                        if (i2 != 6) {
                                            return false;
                                        }
                                        vi viVar2 = vi.this;
                                        String trim = viVar2.getText().toString().trim();
                                        if (!(TextUtils.isEmpty(trim) ? false : rj.a.matcher(trim.trim()).matches())) {
                                            pl.B3(viVar2);
                                            return true;
                                        }
                                        qicVar.a(trim);
                                        qd qdVar2 = qdVarArr[0];
                                        if (qdVar2 != null) {
                                            qdVar2.dismiss();
                                        }
                                        View view = currentFocus;
                                        if (view != null) {
                                            view.requestFocus();
                                        }
                                        return true;
                                    }
                                });
                                ShapeDrawable b0 = wtb.b0(pl.M(22.0f), wtb.p1(0.06f, wtb.v0(i, stbVar)));
                                qub K = uub.K(0.06f, i);
                                viVar.setBackground(b0);
                                uub.j(viVar, b0, K, null, stbVar);
                                LinearLayout i2 = ep9.i(context, 1);
                                i2.addView(viVar, sye.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                int i3 = q4d.f;
                                if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                    q4d q4dVar = new q4d(context, stbVar);
                                    q4dVar.setWebPage(webPage);
                                    i2.addView(q4dVar, sye.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                }
                                alertDialog$Builder.b();
                                alertDialog$Builder.n(i2);
                                qdVar.a = Math.min(pl.M(320.0f), (pl.q.x * 85) / 100);
                                alertDialog$Builder.j(qf6.M0(2131751311, null), new o(viVar, qicVar, (byte) 8));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), new jg((byte) 7));
                                if (t72Var != null) {
                                    alertDialog$Builder.h(qf6.M0(2131751555, null), new m0(t72Var, (byte) 14));
                                }
                                qdVarArr[0] = qdVar;
                                qdVar.k0 = false;
                                qdVar.setOnDismissListener(new o1(viVar, (byte) 2));
                                qdVarArr[0].setOnShowListener(new qg(viVar, b));
                                qdVarArr[0].show();
                                TextView textView = (TextView) qdVarArr[0].c(-3);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, null);
                                }
                            }

                            public static void e(TextView textView, fv7 fv7Var, ti tiVar, ui uiVar) {
                                int value = fv7Var.getValue();
                                int value2 = tiVar.getValue();
                                int value3 = uiVar.getValue();
                                Calendar calendar = Calendar.getInstance();
                                long currentTimeMillis = System.currentTimeMillis();
                                calendar.setTimeInMillis(currentTimeMillis);
                                calendar.add(6, value);
                                calendar.set(11, value2);
                                calendar.set(12, value3);
                                calendar.set(13, 0);
                                calendar.set(14, 0);
                                int timeInMillis = (int) ((calendar.getTimeInMillis() - currentTimeMillis) / 1000);
                                int i = timeInMillis / 86400;
                                int i2 = (timeInMillis % 86400) / 3600;
                                int i3 = (timeInMillis % 3600) / 60;
                                textView.setText(qf6.a0(null, null, 2131746888, qf6.a0(null, null, 2131746887, i > 0 ? qf6.G(i, "Days", new Object[0]) : "", i2 > 0 ? qf6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? qf6.G(i3, "Minutes", new Object[0]) : "").trim()));
                            }

                            public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                AlertDialog$Builder alertDialog$Builder;
                                qd qdVar;
                                byte b;
                                if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = qf6.M0(R.string.AppName, null);
                                qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                String str = tL_error.text;
                                str.getClass();
                                b = 2;
                                switch (str) {
                                    case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                        qdVar.U = qf6.M0(2131748501, null);
                                        break;
                                    case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                        qdVar.U = qf6.M0(2131746306, null);
                                        break;
                                    case "USERS_TOO_FEW":
                                        qdVar.U = qf6.M0(2131751705, null);
                                        break;
                                    case "USER_BLOCKED":
                                    case "USER_BOT":
                                    case "USER_ID_INVALID":
                                        if (!z) {
                                            qdVar.U = qf6.M0(2131749135, null);
                                            break;
                                        } else {
                                            qdVar.U = qf6.M0(2131752228, null);
                                            break;
                                        }
                                    case "USER_RESTRICTED":
                                        qdVar.U = qf6.M0(2131743367, null);
                                        break;
                                    case "PEER_FLOOD":
                                        qdVar.U = qf6.M0(2131747844, null);
                                        alertDialog$Builder.g(qf6.M0(2131748074, null), new h6(eVar, b));
                                        break;
                                    case "BOTS_TOO_MUCH":
                                        if (!z) {
                                            qdVar.U = qf6.M0(2131749133, null);
                                            break;
                                        } else {
                                            qdVar.U = qf6.M0(2131752226, null);
                                            break;
                                        }
                                    case "USER_KICKED":
                                    case "CHAT_ADMIN_BAN_REQUIRED":
                                        if (!(tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                            qdVar.U = qf6.M0(2131754470, null);
                                            break;
                                        } else {
                                            qdVar.U = qf6.M0(2131754357, null);
                                            break;
                                        }
                                    case "YOU_BLOCKED_USER":
                                        qdVar.U = qf6.M0(2131742384, null);
                                        break;
                                    case "USER_ADMIN_INVALID":
                                        qdVar.U = qf6.M0(2131754458, null);
                                        break;
                                    case "USERS_TOO_MUCH":
                                        if (!z) {
                                            qdVar.U = qf6.M0(2131749136, null);
                                            break;
                                        } else {
                                            qdVar.U = qf6.M0(2131752229, null);
                                            break;
                                        }
                                    case "ADMINS_TOO_MUCH":
                                        if (!z) {
                                            qdVar.U = qf6.M0(2131749134, null);
                                            break;
                                        } else {
                                            qdVar.U = qf6.M0(2131752227, null);
                                            break;
                                        }
                                    case "CHANNELS_TOO_MUCH":
                                        qdVar.S = qf6.M0(2131752240, null);
                                        if (!(tLObject instanceof TLRPC.TL_channels_createChannel)) {
                                            qdVar.U = qf6.M0(2131752241, null);
                                            break;
                                        } else {
                                            qdVar.U = qf6.M0(2131752242, null);
                                            break;
                                        }
                                    case "USER_CHANNELS_TOO_MUCH":
                                        qdVar.S = qf6.M0(2131752240, null);
                                        qdVar.U = qf6.M0(2131743396, null);
                                        break;
                                    case "USER_NOT_MUTUAL_CONTACT":
                                        if (!z) {
                                            qdVar.U = qf6.M0(2131749132, null);
                                            break;
                                        } else {
                                            qdVar.U = qf6.M0(2131752225, null);
                                            break;
                                        }
                                    case "CHAT_ADMIN_INVITE_REQUIRED":
                                        qdVar.U = qf6.M0(2131754469, null);
                                        break;
                                    case "USER_PRIVACY_RESTRICTED":
                                        if (!z2) {
                                            if (!z) {
                                                qdVar.U = qf6.M0(2131748855, null);
                                                break;
                                            } else {
                                                qdVar.U = qf6.M0(2131748858, null);
                                                break;
                                            }
                                        } else {
                                            qdVar.U = qf6.M0(2131748857, null);
                                            break;
                                        }
                                    case "USER_ALREADY_PARTICIPANT":
                                        qdVar.S = qf6.M0(2131742942, null);
                                        qdVar.U = qf6.M0(2131743012, null);
                                        break;
                                    default:
                                        qdVar.U = qf6.M0(2131751062, null) + "\n" + tL_error.text;
                                        break;
                                }
                                a10.u(null, 2131747545, alertDialog$Builder, null);
                            }

                            public static void f(int i, TLRPC.Chat chat, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers) {
                                TLRPC.User user;
                                if (tL_messages_invitedUsers == null || tL_messages_invitedUsers.missing_invitees.isEmpty() || chat == null) {
                                    return;
                                }
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList<TLRPC.TL_missingInvitee> arrayList4 = tL_messages_invitedUsers.missing_invitees;
                                int size = arrayList4.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    TLRPC.TL_missingInvitee tL_missingInvitee = arrayList4.get(i2);
                                    i2++;
                                    TLRPC.TL_missingInvitee tL_missingInvitee2 = tL_missingInvitee;
                                    if (tL_messages_invitedUsers.updates != null) {
                                        for (int i3 = 0; i3 < tL_messages_invitedUsers.updates.users.size(); i3++) {
                                            user = tL_messages_invitedUsers.updates.users.get(i3);
                                            if (user.id == tL_missingInvitee2.user_id) {
                                                break;
                                            }
                                        }
                                    }
                                    user = null;
                                    if (user == null) {
                                        user = ah7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
                                    }
                                    if (user != null) {
                                        arrayList.add(user);
                                        if (tL_missingInvitee2.premium_required_for_pm) {
                                            arrayList2.add(Long.valueOf(user.id));
                                        }
                                        if (tL_missingInvitee2.premium_would_allow_invite) {
                                            arrayList3.add(Long.valueOf(user.id));
                                        }
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    return;
                                }
                                pl.f3(new ob7(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                            }

                            public static qd f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, qic qicVar, stb stbVar, boolean z) {
                                if (activity == null) {
                                    qicVar.a(Boolean.FALSE);
                                    return null;
                                }
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
                                byte b2 = 1;
                                ji2[] ji2VarArr = new ji2[1];
                                boolean[] zArr = {false};
                                xb xbVar = new xb(activity, (byte) 10);
                                es7.i(xbVar);
                                uub.X(xbVar, wtb.j5, stbVar);
                                xbVar.setTextSize(1, 16.0f);
                                xbVar.setGravity((qf6.a0 ? 5 : 3) | 48);
                                xbVar.setText(charSequence);
                                ai aiVar = new ai(activity, ji2VarArr, b2);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.H = (byte) 6;
                                alertDialog$Builder.n(aiVar);
                                TextView textView = new TextView(activity);
                                zt2.t(textView, wtb.E8, stbVar, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((qf6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(str);
                                aiVar.addView(textView, sye.d(-1, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                aiVar.addView(xbVar, sye.d(-2, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                if (!TextUtils.isEmpty(charSequence2)) {
                                    ji2 ji2Var = new ji2(1, stbVar, activity);
                                    ji2VarArr[0] = ji2Var;
                                    int i = wtb.i6;
                                    fg0 f0 = wtb.f0(wtb.v0(i, stbVar), 7, pl.M(12.0f));
                                    qub M = uub.M(i);
                                    ji2Var.setBackground(f0);
                                    uub.j(ji2Var, f0, null, M, stbVar);
                                    ji2VarArr[0].setMultiline(true);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ji2VarArr[0].getCheckBoxView().getLayoutParams();
                                    layoutParams.topMargin = 0;
                                    layoutParams.gravity = (qf6.a0 ? 5 : 3) | 16;
                                    ji2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                    ji2VarArr[0].e(charSequence2, "", false, false, false);
                                    ji2VarArr[0].setPadding(qf6.a0 ? pl.M(4.0f) : 0, pl.M(12.0f), qf6.a0 ? 0 : pl.M(4.0f), pl.M(12.0f));
                                    aiVar.addView(ji2VarArr[0], sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                    ji2VarArr[0].setOnClickListener(new le(zArr, b));
                                }
                                alertDialog$Builder.j(str2, new me(b, qicVar, zArr));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                if (z) {
                                    qdVar.Y0 = true;
                                }
                                qdVar.show();
                                return qdVar;
                            }

                            public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
                                long j3;
                                int i2;
                                long j4;
                                int i3;
                                int i4;
                                int i5;
                                boolean z;
                                boolean z2;
                                String G;
                                int value = fv7Var.getValue();
                                int value2 = fv7Var2.getValue();
                                int value3 = fv7Var3.getValue();
                                Calendar calendar = Calendar.getInstance();
                                long currentTimeMillis = System.currentTimeMillis();
                                calendar.setTimeInMillis(currentTimeMillis);
                                int i6 = calendar.get(1);
                                calendar.get(6);
                                if (j2 > 0) {
                                    i2 = i6;
                                    calendar.setTimeInMillis((j2 * 1000) + currentTimeMillis);
                                    calendar.set(11, 23);
                                    calendar.set(12, 59);
                                    calendar.set(13, 59);
                                    calendar.set(14, 0);
                                    j3 = currentTimeMillis;
                                    i3 = (int) ChronoUnit.DAYS.between(Instant.ofEpochMilli(currentTimeMillis).atZone(ZoneId.systemDefault()).f(), Instant.ofEpochMilli(calendar.getTimeInMillis()).atZone(ZoneId.systemDefault()).f());
                                    j4 = calendar.getTimeInMillis();
                                    i4 = 23;
                                    i5 = 59;
                                } else {
                                    j3 = currentTimeMillis;
                                    i2 = i6;
                                    j4 = j2;
                                    i3 = 0;
                                    i4 = 0;
                                    i5 = 0;
                                }
                                int i7 = i5;
                                long millis = j > 0 ? TimeUnit.SECONDS.toMillis(j) : 60000L;
                                long j5 = j3 + millis;
                                calendar.setTimeInMillis(j5);
                                int i8 = calendar.get(11);
                                int i9 = calendar.get(12);
                                long j6 = j4;
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                calendar.add(6, value);
                                calendar.set(11, value2);
                                calendar.set(12, value3);
                                calendar.set(13, 0);
                                calendar.set(14, 0);
                                long timeInMillis = calendar.getTimeInMillis();
                                fv7Var.setMinValue(0);
                                if (j6 > 0) {
                                    fv7Var.setMaxValue(i3);
                                }
                                int value4 = fv7Var.getValue();
                                fv7Var2.setMinValue(value4 == 0 ? i8 : 0);
                                if (j6 > 0) {
                                    fv7Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                }
                                int value5 = fv7Var2.getValue();
                                fv7Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                if (j6 > 0) {
                                    fv7Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                }
                                int value6 = fv7Var3.getValue();
                                if (timeInMillis <= j5) {
                                    calendar.setTimeInMillis(j5);
                                } else if (j6 > 0 && timeInMillis > j6) {
                                    calendar.setTimeInMillis(j6);
                                }
                                int i10 = calendar.get(1);
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                calendar.add(6, value4);
                                calendar.set(11, value5);
                                calendar.set(12, value6);
                                calendar.set(13, 0);
                                calendar.set(14, 0);
                                long timeInMillis2 = calendar.getTimeInMillis();
                                if (textView != null) {
                                    textView.setText(qf6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                }
                                if (textView2 != null) {
                                    int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                    if (i11 > 86400) {
                                        z2 = false;
                                        G = qf6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                    } else {
                                        z2 = false;
                                        z2 = false;
                                        z2 = false;
                                        G = i11 >= 3600 ? qf6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? qf6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : qf6.G(i11, "SecondsSchedule", new Object[0]);
                                    }
                                    if (textView2.getTag() != null) {
                                        z = true;
                                        Object[] objArr = new Object[1];
                                        objArr[z2 ? 1 : 0] = G;
                                        textView2.setText(qf6.a0("VoipChannelScheduleInfo", null, 2131743099, objArr));
                                    } else {
                                        z = true;
                                        Object[] objArr2 = new Object[1];
                                        objArr2[z2 ? 1 : 0] = G;
                                        textView2.setText(qf6.a0("VoipGroupScheduleInfo", null, 2131742978, objArr2));
                                    }
                                } else {
                                    z = true;
                                    z2 = false;
                                }
                                return timeInMillis - j3 > millis ? z : z2;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
                            /* JADX WARN: Removed duplicated region for block: B:36:0x01c1  */
                            /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:40:0x012b  */
                            /* JADX WARN: Type inference failed for: r0v36, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r0v37, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r0v38, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r10v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
                            /* JADX WARN: Type inference failed for: r13v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
                            /* JADX WARN: Type inference failed for: r14v15 */
                            /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String, nd, stb] */
                            /* JADX WARN: Type inference failed for: r14v7 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r16v3 */
                            /* JADX WARN: Type inference failed for: r17v0, types: [ji2] */
                            /* JADX WARN: Type inference failed for: r23v0, types: [ji2] */
                            /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                            /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r9v0 */
                            /* JADX WARN: Type inference failed for: r9v1 */
                            /* JADX WARN: Type inference failed for: r9v5, types: [ji2[]] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final ij7 ij7Var, stb stbVar) {
                                long j2;
                                boolean z2;
                                String str;
                                String M0;
                                ?? r9;
                                ?? r14;
                                TextView textView;
                                String str2;
                                if (eVar.getParentActivity() == null) {
                                    return;
                                }
                                final k5 accountInstance = eVar.getAccountInstance();
                                ?? alertDialog$Builder = new AlertDialog$Builder(0, stbVar, eVar.getParentActivity());
                                SharedPreferences sharedPreferences = ah7.s1(eVar.getCurrentAccount()).Z3;
                                int i = 1;
                                if (encryptedChat == null) {
                                    j2 = j;
                                    if (!x07.v("dialog_bar_report", j2, sharedPreferences, false)) {
                                        z2 = false;
                                        qd qdVar = alertDialog$Builder.a;
                                        if (user == null) {
                                            qdVar.S = qf6.a0("BlockUserTitle", null, 2131753670, mhc.k(user, true));
                                            qdVar.U = pl.U2(qf6.a0("BlockUserAlert", null, 2131753676, mhc.k(user, true)));
                                            String M02 = qf6.M0(2131753678, null);
                                            int i2 = 2;
                                            r9 = new ji2[2];
                                            int i3 = 0;
                                            ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                            linearLayout.setOrientation(1);
                                            int i4 = 0;
                                            while (i4 < i2) {
                                                if (i4 != 0 || z2) {
                                                    ji2 ji2Var = new ji2(i, stbVar, eVar.getParentActivity());
                                                    r9[i4] = ji2Var;
                                                    ji2Var.setBackgroundDrawable(wtb.L0(i3));
                                                    r9[i4].setTag(Integer.valueOf(i4));
                                                    if (i4 == 0) {
                                                        r9[i4].e(qf6.M0(2131751459, null), "", true, false, false);
                                                        str2 = M02;
                                                    } else {
                                                        str2 = M02;
                                                        r9[i4].e(qf6.a0("DeleteThisChat", null, 2131751439, new Object[i3]), "", true, false, false);
                                                    }
                                                    byte b = 0;
                                                    r9[i4].setPadding(qf6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, qf6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                                                    linearLayout.addView(r9[i4], sye.o(-1, -2));
                                                    r9[i4].setOnClickListener(new re(r9, b));
                                                } else {
                                                    str2 = M02;
                                                }
                                                i4++;
                                                M02 = str2;
                                                i = 1;
                                                i2 = 2;
                                                i3 = 0;
                                            }
                                            alertDialog$Builder.n(linearLayout);
                                            M0 = M02;
                                            r14 = 0;
                                        } else {
                                            if (chat == null || !z) {
                                                str = null;
                                                str = null;
                                                qdVar.S = qf6.M0(2131745912, null);
                                                if (!oe2.T(chat) || chat.megagroup) {
                                                    qdVar.U = qf6.M0(2131745916, null);
                                                } else {
                                                    qdVar.U = qf6.M0(2131745917, null);
                                                }
                                            } else {
                                                qdVar.S = qf6.M0(2131745901, null);
                                                if (chatFull != null) {
                                                    TLRPC.ChannelLocation channelLocation = chatFull.location;
                                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                        str = null;
                                                        qdVar.U = pl.U2(qf6.a0("ReportUnrelatedGroupText", null, 2131745900, ((TLRPC.TL_channelLocation) channelLocation).address));
                                                    }
                                                }
                                                str = null;
                                                qdVar.U = qf6.M0(2131745899, null);
                                            }
                                            M0 = qf6.M0(2131745942, str);
                                            r9 = str;
                                            r14 = str;
                                        }
                                        final ji2[] ji2VarArr = r9;
                                        final long j3 = j2;
                                        alertDialog$Builder.j(M0, new nd() { // from class: se
                                            @Override // nd
                                            public final void n(qd qdVar2, int i5) {
                                                ji2 ji2Var2;
                                                TLRPC.User user2 = TLRPC.User.this;
                                                k5 k5Var = accountInstance;
                                                if (user2 != null) {
                                                    ah7.s1(k5Var.a).u(user2.id);
                                                }
                                                ji2[] ji2VarArr2 = ji2VarArr;
                                                long j4 = j3;
                                                TLRPC.Chat chat2 = chat;
                                                if (ji2VarArr2 == null || ((ji2Var2 = ji2VarArr2[0]) != null && ji2Var2.b())) {
                                                    ah7.s1(k5Var.a).A4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                }
                                                ij7 ij7Var2 = ij7Var;
                                                if (ji2VarArr2 != null && !ji2VarArr2[1].b()) {
                                                    ij7Var2.a(0);
                                                    return;
                                                }
                                                if (chat2 == null) {
                                                    ah7.s1(k5Var.a).V(0, j4, false);
                                                } else if (oe2.r0(chat2)) {
                                                    ah7.s1(k5Var.a).V(0, j4, false);
                                                } else {
                                                    int i6 = k5Var.a;
                                                    ah7.s1(i6).d0(-j4, ah7.s1(i6).X1(Long.valueOf(ygc.h(i6).e())));
                                                }
                                                ij7Var2.a(1);
                                            }
                                        });
                                        alertDialog$Builder.g(qf6.M0(2131752562, r14), r14);
                                        eVar.showDialog(qdVar);
                                        textView = (TextView) qdVar.c(-1);
                                        if (textView == null) {
                                            uub.X(textView, wtb.q7, r14);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    j2 = j;
                                }
                                z2 = true;
                                qd qdVar2 = alertDialog$Builder.a;
                                if (user == null) {
                                }
                                final ji2[] ji2VarArr2 = r9;
                                final long j32 = j2;
                                alertDialog$Builder.j(M0, new nd() { // from class: se
                                    @Override // nd
                                    public final void n(qd qdVar22, int i5) {
                                        ji2 ji2Var2;
                                        TLRPC.User user2 = TLRPC.User.this;
                                        k5 k5Var = accountInstance;
                                        if (user2 != null) {
                                            ah7.s1(k5Var.a).u(user2.id);
                                        }
                                        ji2[] ji2VarArr22 = ji2VarArr2;
                                        long j4 = j32;
                                        TLRPC.Chat chat2 = chat;
                                        if (ji2VarArr22 == null || ((ji2Var2 = ji2VarArr22[0]) != null && ji2Var2.b())) {
                                            ah7.s1(k5Var.a).A4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                        }
                                        ij7 ij7Var2 = ij7Var;
                                        if (ji2VarArr22 != null && !ji2VarArr22[1].b()) {
                                            ij7Var2.a(0);
                                            return;
                                        }
                                        if (chat2 == null) {
                                            ah7.s1(k5Var.a).V(0, j4, false);
                                        } else if (oe2.r0(chat2)) {
                                            ah7.s1(k5Var.a).V(0, j4, false);
                                        } else {
                                            int i6 = k5Var.a;
                                            ah7.s1(i6).d0(-j4, ah7.s1(i6).X1(Long.valueOf(ygc.h(i6).e())));
                                        }
                                        ij7Var2.a(1);
                                    }
                                });
                                alertDialog$Builder.g(qf6.M0(2131752562, r14), r14);
                                eVar.showDialog(qdVar2);
                                textView = (TextView) qdVar2.c(-1);
                                if (textView == null) {
                                }
                            }

                            public static boolean h(Context context, int i, long j, boolean z) {
                                TLRPC.Chat M0;
                                if (!vh3.y(j) || (M0 = ah7.s1(i).M0(Long.valueOf(-j))) == null || !M0.slowmode_enabled || oe2.N(M0)) {
                                    return false;
                                }
                                if (!z) {
                                    TLRPC.ChatFull N0 = ah7.s1(i).N0(M0.id);
                                    if (N0 == null) {
                                        N0 = pj7.a0(i).F0(M0.id, oe2.T(M0), new CountDownLatch(1), false, false, 0);
                                    }
                                    if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    return false;
                                }
                                K(context, M0.title, qf6.M0(2131745015, null)).o();
                                return true;
                            }

                            public static void h0(cw1 cw1Var, u87 u87Var, long j, stb stbVar, jn1 jn1Var) {
                                if (cw1Var.getParentActivity() == null || u87Var == null) {
                                    return;
                                }
                                k5 accountInstance = cw1Var.getAccountInstance();
                                TLRPC.User X1 = j > 0 ? ah7.s1(accountInstance.a).X1(Long.valueOf(j)) : null;
                                TLRPC.Chat M0 = j < 0 ? ah7.s1(accountInstance.a).M0(Long.valueOf(-j)) : null;
                                if (X1 == null && M0 == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, cw1Var.getParentActivity());
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.Q0 = false;
                                qdVar.O = new o1(jn1Var, (byte) 3);
                                qdVar.S = qf6.M0(2131753677, null);
                                byte b = 1;
                                if (X1 != null) {
                                    qdVar.U = pl.U2(qf6.a0("BlockUserReplyAlert", null, 2131753671, mhc.k(X1, true)));
                                } else {
                                    qdVar.U = pl.U2(qf6.a0("BlockUserReplyAlert", null, 2131753671, M0.title));
                                }
                                LinearLayout linearLayout = new LinearLayout(cw1Var.getParentActivity());
                                linearLayout.setOrientation(1);
                                ji2[] ji2VarArr = {new ji2(1, stbVar, cw1Var.getParentActivity())};
                                ji2VarArr[0].setBackgroundDrawable(wtb.L0(false));
                                ji2VarArr[0].setTag(0);
                                ji2VarArr[0].e(qf6.M0(2131751459, null), "", true, false, false);
                                ji2VarArr[0].setPadding(qf6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, qf6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                                linearLayout.addView(ji2VarArr[0], sye.o(-1, -2));
                                ji2VarArr[0].setOnClickListener(new re(ji2VarArr, b));
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(qf6.M0(2131753680, null), new sh(X1, accountInstance, cw1Var, M0, u87Var, ji2VarArr, stbVar));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                cw1Var.showDialog(qdVar);
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, null);
                                }
                            }

                            public static qd i(Activity activity, nj njVar) {
                                if (ygc.c() < 2) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                qd qdVar = alertDialog$Builder.a;
                                cd cdVar = qdVar.M0;
                                qd[] qdVarArr = new qd[1];
                                LinearLayout l = zt2.l(activity, 1);
                                int i = 0;
                                while (true) {
                                    byte b = 4;
                                    if (i >= 4) {
                                        qdVar.S = qf6.M0(2131745384, null);
                                        alertDialog$Builder.n(l);
                                        alertDialog$Builder.j(qf6.M0(2131752562, null), null);
                                        qdVarArr[0] = qdVar;
                                        return qdVar;
                                    }
                                    if (ygc.h(i).f() != null) {
                                        l5 l5Var = new l5(activity, false);
                                        l5Var.f = i;
                                        TLRPC.User f = ygc.h(i).f();
                                        pc0 pc0Var = l5Var.e;
                                        pc0Var.q(f);
                                        l5Var.a.l(jx2.m(0, f.first_name, f.last_name), false);
                                        bf0 bf0Var = l5Var.c;
                                        bf0Var.getImageReceiver().d = i;
                                        bf0Var.g(f, pc0Var);
                                        l5Var.d.setVisibility(4);
                                        l5Var.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
                                        l5Var.setBackgroundDrawable(wtb.L0(false));
                                        l.addView(l5Var, sye.o(-1, 50));
                                        l5Var.setOnClickListener(new c0(qdVarArr, cdVar, njVar, b));
                                    }
                                    i++;
                                }
                            }

                            public static void i0(Context context, int i, long j) {
                                ly0 g = ep9.g(1, null, context, false);
                                LinearLayout i2 = ep9.i(context, 1);
                                i2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(8.0f));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.setClipChildren(false);
                                frameLayout.setClipToPadding(false);
                                i2.addView(frameLayout, sye.t(-1, 92, 17, 0, 0, 0, 0));
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                ImageView imageView = new ImageView(context);
                                imageView.setScaleType(ImageView.ScaleType.CENTER);
                                imageView.setImageResource(R.drawable.story_link);
                                imageView.setScaleX(2.0f);
                                imageView.setScaleY(2.0f);
                                frameLayout2.addView(imageView, sye.e(-1, -1, 17));
                                int M = pl.M(80.0f);
                                int i3 = wtb.Fi;
                                ShapeDrawable K = wtb.K(M, wtb.w0(null, i3, false));
                                qub M2 = uub.M(i3);
                                frameLayout2.setBackground(K);
                                uub.j(frameLayout2, K, M2, null, null);
                                frameLayout.addView(frameLayout2, sye.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                TextView textView = new TextView(context);
                                int i4 = wtb.G6;
                                zt2.t(textView, i4, null, 1, 20.0f);
                                textView.setText(qf6.M0(2131752597, null));
                                textView.setGravity(17);
                                TextView m = op8.m(i2, textView, sye.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                uub.X(m, i4, null);
                                m.setTextSize(1, 14.0f);
                                ep9.q(null, null, 2131752598, new Object[]{vh3.k(i, j)}, m);
                                m.setGravity(17);
                                i2.addView(m, sye.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                b61 b61Var = new b61(null, context, true);
                                b61Var.i(qf6.M0(2131752599, null), false, true);
                                i2.addView(b61Var, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                g.N = i2;
                                b61Var.setOnClickListener(new rh(i, b61Var, g, j));
                                g.F();
                                g.show();
                            }

                            public static qd j(Context context, stb stbVar) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                                String M0 = qf6.M0(2131754228, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.U = M0;
                                int i = wtb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_apk, 72, wtb.w0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.j(qf6.M0(2131747014, null), new yg(context, (byte) 0));
                                alertDialog$Builder.g(qf6.M0(2131751729, null), null);
                                return qdVar;
                            }

                            public static void j0(String str, e eVar) {
                                if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                int intValue = Utilities.z(str).intValue();
                                String G = intValue < 60 ? qf6.G(intValue, "Seconds", new Object[0]) : qf6.G(intValue / 60, "Minutes", new Object[0]);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = qf6.M0(R.string.AppName, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = qf6.a0("FloodWaitTime", null, 2131750638, G);
                                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                eVar.showDialog(qdVar, true, null);
                            }

                            public static void k(Context context, stb stbVar, pj pjVar) {
                                int w0;
                                int w02;
                                int w03;
                                int w04;
                                int w05;
                                if (context == null) {
                                    return;
                                }
                                boolean z = false;
                                int i = wtb.j5;
                                if (stbVar != null) {
                                    w0 = stbVar.g(i);
                                    w02 = stbVar.g(wtb.h5);
                                    stbVar.g(wtb.Aj);
                                    stbVar.g(wtb.Ej);
                                    stbVar.g(wtb.E8);
                                    stbVar.g(wtb.G8);
                                    stbVar.g(wtb.i6);
                                    w03 = stbVar.g(wtb.Ji);
                                    w04 = stbVar.g(wtb.Fi);
                                    w05 = stbVar.g(wtb.Hi);
                                } else {
                                    w0 = wtb.w0(null, i, false);
                                    w02 = wtb.w0(null, wtb.h5, false);
                                    wtb.w0(null, wtb.Aj, false);
                                    wtb.w0(null, wtb.Ej, false);
                                    wtb.w0(null, wtb.E8, false);
                                    wtb.w0(null, wtb.G8, false);
                                    wtb.w0(null, wtb.i6, false);
                                    w03 = wtb.w0(null, wtb.Ji, false);
                                    w04 = wtb.w0(null, wtb.Fi, false);
                                    w05 = wtb.w0(null, wtb.Hi, false);
                                }
                                int i2 = w04;
                                int i3 = w05;
                                int i4 = w02;
                                int i5 = w03;
                                rfd rfdVar = new rfd(context, stbVar);
                                ((ly0) rfdVar.a).u0 = false;
                                int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                yi yiVar = new yi(context, stbVar, iArr);
                                yiVar.setMinValue(0);
                                yiVar.setMaxValue(16);
                                yiVar.setTextColor(w0);
                                yiVar.setValue(0);
                                byte b = 0;
                                yiVar.setFormatter(new xg(iArr, b));
                                zi ziVar = new zi(context, yiVar, b);
                                boolean z2 = true;
                                ziVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                ziVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(qf6.M0(2131753862, null));
                                textView.setTextColor(w0);
                                zt2.s(textView, 1, 20.0f);
                                frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 9));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                ziVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                aj ajVar = new aj(context, z2, z2, z, (byte) 0);
                                linearLayout.addView(yiVar, sye.l(1.0f, 0, es7.s4));
                                ajVar.setPadding(0, 0, 0, 0);
                                ajVar.setGravity(17);
                                ajVar.setTextColor(i5);
                                ajVar.setTextSize(pl.M(14.0f));
                                ajVar.setTypeface(pl.o());
                                int M = pl.M(8.0f);
                                ajVar.setBackgroundDrawable(wtb.i0(M, M, M, M, i2, i3, i3));
                                ziVar.addView(ajVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                ajVar.setText(qf6.M0(2131751391, null));
                                yiVar.setOnValueChangedListener(new m0(ajVar, (byte) 15));
                                ajVar.setOnClickListener(new kg((Object) iArr, (Object) yiVar, (Object) pjVar, (Object) rfdVar, (byte) 1));
                                ly0 ly0Var = (ly0) rfdVar.a;
                                ly0Var.N = ziVar;
                                ly0Var.show();
                                ly0Var.o0(i4);
                                ly0Var.H(i4);
                            }

                            public static void k0(Context context, stb stbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                TLObject b2 = ah7.s1(i).b2(j);
                                LinearLayout i2 = ep9.i(context, 1);
                                i2.addView(new qza(context, starGift, b2), sye.t(-1, -2, 48, 0, -4, 0, 0));
                                TextView textView = new TextView(context);
                                uub.X(textView, wtb.j5, stbVar);
                                textView.setTextSize(1, 16.0f);
                                ep9.q(null, null, 2131749357, new Object[]{vh3.G(null, null, b2)}, textView);
                                i2.addView(textView, sye.t(-1, -2, 48, 24, 0, 24, 4));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                                alertDialog$Builder.n(i2);
                                alertDialog$Builder.j(qf6.M0(2131749358, null), new be(runnable, (byte) 1));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                alertDialog$Builder.o();
                            }

                            public static rfd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, qic qicVar, Runnable runnable, boolean z, boolean z2, stb stbVar) {
                                if (context == null) {
                                    return null;
                                }
                                rfd rfdVar = new rfd(context, stbVar);
                                byte b = 0;
                                ((ly0) rfdVar.a).u0 = false;
                                fv7 fv7Var = new fv7(context, stbVar);
                                fv7Var.setTextOffset(pl.M(10.0f));
                                fv7Var.setItemCount(5);
                                fv7 fv7Var2 = new fv7(context, stbVar);
                                fv7Var2.setItemCount(5);
                                fv7Var2.setTextOffset(-pl.M(10.0f));
                                fv7 fv7Var3 = new fv7(context, stbVar);
                                fv7Var3.setItemCount(5);
                                fv7Var3.setTextOffset(-pl.M(24.0f));
                                qi qiVar = new qi(context, fv7Var, fv7Var2, fv7Var3);
                                qiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                qiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                zt2.t(textView, wtb.j5, stbVar, 1, 20.0f);
                                frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 1));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setGravity(17);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                qiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                int i = calendar.get(1) - 149;
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(5);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(1);
                                int i5 = i4 + 1;
                                fe feVar = new fe(fv7Var3, i5, fv7Var, fv7Var2, i4, i3, i2);
                                System.currentTimeMillis();
                                ri riVar = new ri(context);
                                linearLayout.addView(fv7Var, sye.l(0.25f, 0, es7.s4));
                                fv7Var.setMinValue(1);
                                fv7Var.setMaxValue(31);
                                fv7Var.setWrapSelectorWheel(false);
                                fv7Var.setFormatter(new e((byte) 16));
                                m0 m0Var = new m0(feVar, (byte) 9);
                                fv7Var.setOnScrollListener(m0Var);
                                fv7Var2.setMinValue(0);
                                fv7Var2.setMaxValue(11);
                                fv7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(fv7Var2, sye.l(0.5f, 0, es7.s4));
                                fv7Var2.setFormatter(new e((byte) 17));
                                fv7Var2.setOnScrollListener(m0Var);
                                fv7Var3.setMinValue(i);
                                fv7Var3.setMaxValue(i5);
                                fv7Var3.setWrapSelectorWheel(false);
                                fv7Var3.setFormatter(new ge(i5, b));
                                linearLayout.addView(fv7Var3, sye.l(0.25f, 0, es7.s4));
                                fv7Var3.setOnScrollListener(m0Var);
                                if (tL_birthday != null) {
                                    fv7Var.setValue(tL_birthday.day);
                                    fv7Var2.setValue(tL_birthday.month - 1);
                                    if ((tL_birthday.flags & 1) != 0) {
                                        fv7Var3.setValue(tL_birthday.year);
                                    } else {
                                        fv7Var3.setValue(i5);
                                    }
                                } else {
                                    fv7Var.setValue(calendar.get(5));
                                    fv7Var2.setValue(calendar.get(2));
                                    fv7Var3.setValue(i5);
                                }
                                feVar.run();
                                if (runnable != null) {
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    oa6 oa6Var = new oa6(context, null);
                                    oa6Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                                    oa6Var.setTextSize(1, 13.0f);
                                    uub.X(oa6Var, wtb.q5, stbVar);
                                    uub.G(oa6Var, wtb.Xc, stbVar);
                                    oa6Var.setGravity(17);
                                    frameLayout2.addView(oa6Var, sye.e(-2, -2, 17));
                                    qiVar.addView(frameLayout2, sye.o(-1, -2));
                                    int i6 = ygc.t0;
                                    he heVar = new he(i6, oa6Var, b);
                                    heVar.run();
                                    es7.f(i6).h(frameLayout2, es7.k0, new kg2(heVar, (byte) 3));
                                    jx2.r(i6).D(false);
                                }
                                if (z) {
                                    b61 b61Var = new b61(stbVar, context, false);
                                    b61Var.i(qf6.M0(2131751627, null), false, true);
                                    b61Var.setOnClickListener(new ie(fv7Var3, i5, feVar, b));
                                    qiVar.addView(b61Var, sye.t(-1, 48, 83, 16, 15, 16, 4));
                                }
                                riVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                riVar.setGravity(17);
                                uub.X(riVar, wtb.Ji, stbVar);
                                riVar.setTextSize(1, 14.0f);
                                riVar.setTypeface(pl.o());
                                riVar.setText(str2);
                                int M = pl.M(24.0f);
                                int i7 = wtb.Fi;
                                int v0 = wtb.v0(i7, stbVar);
                                int i8 = wtb.Hi;
                                int v02 = wtb.v0(i8, stbVar);
                                fg0 i0 = wtb.i0(M, M, M, M, v0, v02, v02);
                                qub M2 = uub.M(i7);
                                qub M3 = uub.M(i8);
                                riVar.setBackground(i0);
                                uub.j(riVar, i0, M2, M3, stbVar);
                                d5f.b(riVar, 0.02f, 1.2f);
                                qiVar.addView(riVar, sye.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                riVar.setOnClickListener(new je(fv7Var, fv7Var2, fv7Var3, i5, rfdVar, qicVar));
                                if (z2) {
                                    b61 b61Var2 = new b61(stbVar, context, false);
                                    b61Var2.i(qf6.M0(2131753700, null), false, true);
                                    b61Var2.f();
                                    b61Var2.setOnClickListener(new t(rfdVar, qicVar, (byte) 12));
                                    qiVar.addView(b61Var2, sye.t(-1, 48, 83, 16, 4, 16, 16));
                                }
                                ((ly0) rfdVar.a).N = qiVar;
                                return rfdVar;
                            }

                            public static void l0(Context context, stb stbVar, String str, boolean z, final jic jicVar) {
                                if (pl.E1(context)) {
                                    final byte b = 1;
                                    final qd[] qdVarArr = new qd[1];
                                    final byte b2 = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                                    String M0 = qf6.M0(2131747493, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextSize(1, 14.0f);
                                    int i = wtb.j5;
                                    uub.X(textView, i, stbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(pl.M(14.0f), pl.M(12.0f), pl.M(14.0f), pl.M(12.0f));
                                    ShapeDrawable b0 = wtb.b0(pl.M(22.0f), wtb.p1(0.06f, wtb.v0(i, stbVar)));
                                    qub K = uub.K(0.06f, i);
                                    textView.setBackground(b0);
                                    uub.j(textView, b0, K, null, stbVar);
                                    final ji2 ji2Var = new ji2(1, stbVar, context);
                                    ji2Var.setMultiline(true);
                                    ji2Var.getTextView().getLayoutParams().width = -1;
                                    ji2Var.getTextView().setSingleLine(false);
                                    ji2Var.getTextView().setMaxLines(3);
                                    ji2Var.getTextView().setTextSize(1, 16.0f);
                                    ji2Var.e(qf6.M0(z ? 2131752850 : 2131752849, null), "", false, false, false);
                                    ji2Var.setOnClickListener(new yd(ji2Var, b2));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.addView(textView, sye.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    linearLayout.addView(ji2Var, sye.t(-1, -2, 3, 8, 6, 8, 4));
                                    alertDialog$Builder.n(linearLayout);
                                    qdVar.a = Math.min(pl.M(320.0f), (pl.q.x * 85) / 100);
                                    alertDialog$Builder.j(qf6.M0(2131747531, null), new nd() { // from class: zd
                                        @Override // nd
                                        public final void n(qd qdVar2, int i2) {
                                            byte b3 = b2;
                                            qd[] qdVarArr2 = qdVarArr;
                                            ji2 ji2Var2 = ji2Var;
                                            jic jicVar2 = jicVar;
                                            switch (b3) {
                                                case 0:
                                                    jicVar2.a(Boolean.TRUE, Boolean.valueOf(ji2Var2.b()));
                                                    qd qdVar3 = qdVarArr2[0];
                                                    if (qdVar3 != null) {
                                                        qdVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    jicVar2.a(Boolean.FALSE, Boolean.valueOf(ji2Var2.b()));
                                                    qd qdVar4 = qdVarArr2[0];
                                                    if (qdVar4 != null) {
                                                        qdVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(qf6.M0(2131752562, null), new nd() { // from class: zd
                                        @Override // nd
                                        public final void n(qd qdVar2, int i2) {
                                            byte b3 = b;
                                            qd[] qdVarArr2 = qdVarArr;
                                            ji2 ji2Var2 = ji2Var;
                                            jic jicVar2 = jicVar;
                                            switch (b3) {
                                                case 0:
                                                    jicVar2.a(Boolean.TRUE, Boolean.valueOf(ji2Var2.b()));
                                                    qd qdVar3 = qdVarArr2[0];
                                                    if (qdVar3 != null) {
                                                        qdVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    jicVar2.a(Boolean.FALSE, Boolean.valueOf(ji2Var2.b()));
                                                    qd qdVar4 = qdVarArr2[0];
                                                    if (qdVar4 != null) {
                                                        qdVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    qdVarArr[0] = alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:20:0x0100  */
                            /* JADX WARN: Removed duplicated region for block: B:23:0x014f  */
                            /* JADX WARN: Removed duplicated region for block: B:26:0x015a  */
                            /* JADX WARN: Removed duplicated region for block: B:29:0x0160  */
                            /* JADX WARN: Removed duplicated region for block: B:32:0x017b  */
                            /* JADX WARN: Removed duplicated region for block: B:35:0x0182  */
                            /* JADX WARN: Removed duplicated region for block: B:38:0x0188  */
                            /* JADX WARN: Removed duplicated region for block: B:41:0x01a1  */
                            /* JADX WARN: Removed duplicated region for block: B:44:0x01cd  */
                            /* JADX WARN: Removed duplicated region for block: B:47:0x020c  */
                            /* JADX WARN: Removed duplicated region for block: B:50:0x0219  */
                            /* JADX WARN: Removed duplicated region for block: B:54:0x0256  */
                            /* JADX WARN: Removed duplicated region for block: B:57:0x0265  */
                            /* JADX WARN: Removed duplicated region for block: B:58:0x021f  */
                            /* JADX WARN: Removed duplicated region for block: B:59:0x0211  */
                            /* JADX WARN: Removed duplicated region for block: B:60:0x01a3  */
                            /* JADX WARN: Removed duplicated region for block: B:61:0x0184  */
                            /* JADX WARN: Removed duplicated region for block: B:62:0x017d  */
                            /* JADX WARN: Removed duplicated region for block: B:63:0x0162  */
                            /* JADX WARN: Removed duplicated region for block: B:64:0x015c  */
                            /* JADX WARN: Removed duplicated region for block: B:65:0x0151  */
                            /* JADX WARN: Removed duplicated region for block: B:66:0x0102  */
                            /* JADX WARN: Type inference failed for: r8v7 */
                            /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String, nd, stb] */
                            /* JADX WARN: Type inference failed for: r8v9 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                ji2[] ji2VarArr;
                                ji2 ji2Var;
                                ?? r8;
                                if (eVar == null) {
                                    return;
                                }
                                Context context = eVar.getContext();
                                ji2[] ji2VarArr2 = new ji2[1];
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                lj ljVar = new lj(context, null);
                                es7.i(ljVar);
                                uub.X(ljVar, wtb.j5, null);
                                uub.G(ljVar, wtb.Xc, null);
                                ljVar.setTextSize(1, 16.0f);
                                ljVar.setGravity((qf6.a0 ? 5 : 3) | 48);
                                mj mjVar = new mj(context, ji2VarArr2);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.H = (byte) 6;
                                alertDialog$Builder.n(mjVar);
                                pc0 pc0Var = new pc0((stb) null);
                                pc0Var.s(pl.M(18.0f));
                                bf0 bf0Var = new bf0(context);
                                bf0Var.setRoundRadius(pl.M(20.0f));
                                mjVar.addView(bf0Var, sye.d(40, 40.0f, (qf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                ura uraVar = new ura(context);
                                uub.W(uraVar, wtb.E8, null);
                                uraVar.setTextSize(20);
                                uraVar.setTypeface(pl.o());
                                uraVar.setGravity((qf6.a0 ? 5 : 3) | 16);
                                uraVar.setEllipsizeByGradient(true);
                                uraVar.l(user.first_name, false);
                                if (user.scam) {
                                    uraVar.i(wtb.f1);
                                } else if (user.fake) {
                                    uraVar.i(wtb.g1);
                                } else if (user.verified) {
                                    Drawable e = a10.e(context, R.drawable.verified_area);
                                    int i = wtb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    uub.x(uraVar, e, i, null, mode);
                                    Drawable e2 = a10.e(context, R.drawable.verified_check);
                                    ji2VarArr = ji2VarArr2;
                                    uub.x(uraVar, e2, wtb.A9, null, mode);
                                    uraVar.i(new qo2(e, e2));
                                    TextView textView = new TextView(context);
                                    uub.X(textView, wtb.m5, null);
                                    byte b = 1;
                                    op8.w(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((!qf6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new ae(user, eVar, alertDialog$Builder, b));
                                    SpannableString valueOf = SpannableString.valueOf(qf6.M0(2131748078, null).concat("  "));
                                    no2 no2Var = new no2(R.drawable.attach_arrow_right, 0);
                                    no2Var.n = 1;
                                    no2Var.c(pl.M(10.0f));
                                    valueOf.setSpan(no2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = qf6.a0;
                                    mjVar.addView(uraVar, sye.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                    boolean z2 = qf6.a0;
                                    mjVar.addView(textView, sye.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    mjVar.addView(ljVar, sye.d(-2, -2.0f, (!qf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    ji2Var = new ji2(1, eVar.getResourceProvider(), context);
                                    ji2VarArr[0] = ji2Var;
                                    if (!ji2Var.I) {
                                        vf1 vf1Var = ji2Var.c;
                                        vf1Var.setLines(3);
                                        vf1Var.setMaxLines(3);
                                        vf1Var.setSingleLine(false);
                                    }
                                    ji2VarArr[0].setBackgroundDrawable(wtb.L0(false));
                                    ji2VarArr[0].e(pl.U2(qf6.a0(null, null, 2131747494, mhc.r(user))), "", true, false, false);
                                    ji2VarArr[0].setPadding(!qf6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, !qf6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                                    ji2VarArr[0].c(true, false);
                                    mjVar.addView(ji2VarArr[0], sye.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    ji2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 8));
                                    if (mhc.B(user)) {
                                        r8 = 0;
                                        pc0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        pc0Var.q(user);
                                        bf0Var.g(user, pc0Var);
                                    } else {
                                        pc0Var.p = 0.8f;
                                        pc0Var.f(12);
                                        r8 = 0;
                                        bf0Var.n(null, null, pc0Var, user);
                                    }
                                    alertDialog$Builder.j(qf6.M0(2131744556, r8), new be(runnable, (byte) 2));
                                    alertDialog$Builder.g(qf6.M0(2131752562, r8), r8);
                                    eVar.showDialog(qdVar);
                                    ljVar.setText(pl.P2(qf6.M0(2131752869, r8), -1, 0, new de(qdVar, context, (byte) 1), r8));
                                }
                                ji2VarArr = ji2VarArr2;
                                TextView textView2 = new TextView(context);
                                uub.X(textView2, wtb.m5, null);
                                byte b2 = 1;
                                op8.w(textView2, 1, 14.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setGravity((!qf6.a0 ? 5 : 3) | 16);
                                textView2.setEllipsize(TextUtils.TruncateAt.END);
                                textView2.setOnClickListener(new ae(user, eVar, alertDialog$Builder, b2));
                                SpannableString valueOf2 = SpannableString.valueOf(qf6.M0(2131748078, null).concat("  "));
                                no2 no2Var2 = new no2(R.drawable.attach_arrow_right, 0);
                                no2Var2.n = 1;
                                no2Var2.c(pl.M(10.0f));
                                valueOf2.setSpan(no2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                textView2.setText(valueOf2);
                                boolean z3 = qf6.a0;
                                mjVar.addView(uraVar, sye.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                boolean z22 = qf6.a0;
                                mjVar.addView(textView2, sye.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                mjVar.addView(ljVar, sye.d(-2, -2.0f, (!qf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                atomicBoolean.set(true);
                                ji2Var = new ji2(1, eVar.getResourceProvider(), context);
                                ji2VarArr[0] = ji2Var;
                                if (!ji2Var.I) {
                                }
                                ji2VarArr[0].setBackgroundDrawable(wtb.L0(false));
                                ji2VarArr[0].e(pl.U2(qf6.a0(null, null, 2131747494, mhc.r(user))), "", true, false, false);
                                ji2VarArr[0].setPadding(!qf6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, !qf6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                                ji2VarArr[0].c(true, false);
                                mjVar.addView(ji2VarArr[0], sye.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                ji2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 8));
                                if (mhc.B(user)) {
                                }
                                alertDialog$Builder.j(qf6.M0(2131744556, r8), new be(runnable, (byte) 2));
                                alertDialog$Builder.g(qf6.M0(2131752562, r8), r8);
                                eVar.showDialog(qdVar);
                                ljVar.setText(pl.P2(qf6.M0(2131752869, r8), -1, 0, new de(qdVar, context, (byte) 1), r8));
                            }

                            public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, k11 k11Var, TLRPC.WebPage webPage, stb stbVar) {
                                if (pl.E1(context)) {
                                    String scheme = str == null ? null : Uri.parse(str).getScheme();
                                    if (l11.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                        l11.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), k11Var, null, false, true, false, false);
                                        return;
                                    }
                                    String d = l11.d(str, z);
                                    ig2 ig2Var = new ig2(context, str, j, z2, k11Var);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                                    String M0 = qf6.M0(2131747493, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(d);
                                    textView.setTextSize(1, 14.0f);
                                    int i = wtb.j5;
                                    uub.X(textView, i, stbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(pl.M(14.0f), pl.M(12.0f), pl.M(14.0f), pl.M(12.0f));
                                    ShapeDrawable b0 = wtb.b0(pl.M(22.0f), wtb.p1(0.06f, wtb.v0(i, stbVar)));
                                    qub K = uub.K(0.06f, i);
                                    textView.setBackground(b0);
                                    uub.j(textView, b0, K, null, stbVar);
                                    LinearLayout i2 = ep9.i(context, 1);
                                    i2.addView(textView, sye.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    int i3 = q4d.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        q4d q4dVar = new q4d(context, stbVar);
                                        q4dVar.setWebPage(webPage);
                                        i2.addView(q4dVar, sye.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.n(i2);
                                    qdVar.a = Math.min(pl.M(320.0f), (pl.q.x * 85) / 100);
                                    alertDialog$Builder.j(qf6.M0(2131747531, null), new m0(ig2Var, (byte) 16));
                                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                    alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r5v17 */
                            /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.String, nd, stb] */
                            /* JADX WARN: Type inference failed for: r5v21 */
                            public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                ?? r5;
                                Context context = eVar.getContext();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                hj hjVar = new hj(context, null);
                                es7.i(hjVar);
                                uub.X(hjVar, wtb.j5, null);
                                uub.G(hjVar, wtb.Xc, null);
                                hjVar.setTextSize(1, 16.0f);
                                hjVar.setGravity((qf6.a0 ? 5 : 3) | 48);
                                FrameLayout frameLayout = new FrameLayout(context);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.H = (byte) 6;
                                alertDialog$Builder.n(frameLayout);
                                pc0 pc0Var = new pc0((stb) null);
                                pc0Var.s(pl.M(18.0f));
                                bf0 bf0Var = new bf0(context);
                                bf0Var.setRoundRadius(pl.M(20.0f));
                                frameLayout.addView(bf0Var, sye.d(40, 40.0f, (qf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                ura uraVar = new ura(context);
                                uub.W(uraVar, wtb.E8, null);
                                uraVar.setTextSize(20);
                                uraVar.setTypeface(pl.o());
                                uraVar.setGravity((qf6.a0 ? 5 : 3) | 16);
                                uraVar.setEllipsizeByGradient(true);
                                uraVar.l(user.first_name, false);
                                if (user.scam) {
                                    uraVar.i(wtb.f1);
                                } else if (user.fake) {
                                    uraVar.i(wtb.g1);
                                } else if (user.verified) {
                                    Drawable e = a10.e(context, R.drawable.verified_area);
                                    int i = wtb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    uub.x(uraVar, e, i, null, mode);
                                    Drawable e2 = a10.e(context, R.drawable.verified_check);
                                    uub.x(uraVar, e2, wtb.A9, null, mode);
                                    uraVar.i(new qo2(e, e2));
                                }
                                TextView textView = new TextView(context);
                                uub.X(textView, wtb.m5, null);
                                op8.w(textView, 1, 14.0f, 1, 1);
                                textView.setSingleLine(true);
                                textView.setGravity((qf6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setOnClickListener(new ae(user, eVar, alertDialog$Builder, (byte) 0));
                                SpannableString valueOf = SpannableString.valueOf(qf6.M0(2131748078, null).concat("  "));
                                no2 no2Var = new no2(R.drawable.attach_arrow_right, 0);
                                no2Var.n = 1;
                                no2Var.c(pl.M(10.0f));
                                valueOf.setSpan(no2Var, valueOf.length() - 1, valueOf.length(), 33);
                                textView.setText(valueOf);
                                boolean z = qf6.a0;
                                frameLayout.addView(uraVar, sye.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                boolean z2 = qf6.a0;
                                frameLayout.addView(textView, sye.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(hjVar, sye.d(-2, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                if (mhc.B(user)) {
                                    pc0Var.p = 0.8f;
                                    pc0Var.f(12);
                                    r5 = 0;
                                    bf0Var.n(null, null, pc0Var, user);
                                } else {
                                    r5 = 0;
                                    pc0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    pc0Var.q(user);
                                    bf0Var.g(user, pc0Var);
                                }
                                byte b = 0;
                                alertDialog$Builder.j(qf6.M0(2131744556, r5), new be(runnable, b));
                                alertDialog$Builder.g(qf6.M0(2131752562, r5), r5);
                                eVar.showDialog(qdVar, false, new ce(runnable2, b));
                                hjVar.setText(pl.P2(qf6.M0(2131752869, r5), -1, 0, new de(qdVar, context, b), r5));
                            }

                            public static void n0(e eVar, String str, boolean z, boolean z2) {
                                o0(eVar, str, z, true, z2, false, null, null, null);
                            }

                            public static rfd o(Activity activity, ij7 ij7Var, stb stbVar) {
                                if (activity == null) {
                                    return null;
                                }
                                rfd rfdVar = new rfd(activity, stbVar);
                                ((ly0) rfdVar.a).u0 = false;
                                fv7 fv7Var = new fv7(activity, stbVar);
                                fv7Var.setTextOffset(pl.M(10.0f));
                                fv7Var.setItemCount(5);
                                fv7 fv7Var2 = new fv7(activity, stbVar);
                                fv7Var2.setItemCount(5);
                                fv7Var2.setTextOffset(-pl.M(10.0f));
                                fv7 fv7Var3 = new fv7(activity, stbVar);
                                fv7Var3.setItemCount(5);
                                fv7Var3.setTextOffset(-pl.M(24.0f));
                                ii iiVar = new ii(activity, fv7Var, fv7Var2, fv7Var3, (byte) 6);
                                iiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(activity);
                                iiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(activity);
                                textView.setText(qf6.M0(2131752089, null));
                                zt2.t(textView, wtb.j5, stbVar, 1, 20.0f);
                                frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 10));
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                iiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                System.currentTimeMillis();
                                xb xbVar = new xb(activity, (byte) 7);
                                linearLayout.addView(fv7Var, sye.l(0.25f, 0, es7.s4));
                                fv7Var.setMinValue(1);
                                fv7Var.setMaxValue(31);
                                fv7Var.setWrapSelectorWheel(false);
                                fv7Var.setFormatter(new jg((byte) 11));
                                zf zfVar = new zf(fv7Var, fv7Var2, fv7Var3, (byte) 2);
                                fv7Var.setOnValueChangedListener(zfVar);
                                fv7Var2.setMinValue(0);
                                fv7Var2.setMaxValue(11);
                                fv7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(fv7Var2, sye.l(0.5f, 0, es7.s4));
                                fv7Var2.setFormatter(new jg((byte) 12));
                                fv7Var2.setOnValueChangedListener(zfVar);
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(1375315200000L);
                                int i = calendar.get(1);
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(1);
                                fv7Var3.setMinValue(i);
                                fv7Var3.setMaxValue(i2);
                                fv7Var3.setWrapSelectorWheel(false);
                                fv7Var3.setFormatter(new jg((byte) 13));
                                linearLayout.addView(fv7Var3, sye.l(0.25f, 0, es7.s4));
                                fv7Var3.setOnValueChangedListener(zfVar);
                                fv7Var.setValue(31);
                                fv7Var2.setValue(12);
                                fv7Var3.setValue(i2);
                                b(fv7Var, fv7Var2, fv7Var3);
                                xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                xbVar.setGravity(17);
                                uub.X(xbVar, wtb.Ji, stbVar);
                                xbVar.setTextSize(1, 14.0f);
                                xbVar.setTypeface(pl.o());
                                xbVar.setText(qf6.M0(2131748811, null));
                                int M = pl.M(8.0f);
                                int i3 = wtb.Fi;
                                int v0 = wtb.v0(i3, stbVar);
                                int i4 = wtb.Hi;
                                int v02 = wtb.v0(i4, stbVar);
                                fg0 i0 = wtb.i0(M, M, M, M, v0, v02, v02);
                                qub M2 = uub.M(i3);
                                qub M3 = uub.M(i4);
                                xbVar.setBackground(i0);
                                uub.j(xbVar, i0, M2, M3, stbVar);
                                iiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                xbVar.setOnClickListener(new fg(fv7Var, fv7Var2, fv7Var3, calendar, ij7Var, rfdVar, (byte) 2));
                                ((ly0) rfdVar.a).N = iiVar;
                                return rfdVar;
                            }

                            public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, k11 k11Var, TLRPC.WebPage webPage, stb stbVar) {
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof cw1 ? ((cw1) eVar).y8 : 0L, k11Var, webPage, stbVar);
                            }

                            public static void p(e eVar, TLRPC.User user, boolean z) {
                                String M0;
                                String a0;
                                if (eVar.getParentActivity() == null || user == null || mhc.z(user) || ygc.h(eVar.getCurrentAccount()).e() == user.id) {
                                    return;
                                }
                                eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                FrameLayout frameLayout = new FrameLayout(parentActivity);
                                byte b = 0;
                                if (z) {
                                    M0 = qf6.M0(2131743248, null);
                                    a0 = qf6.a0("VideoCallAlert", null, 2131743249, mhc.r(user));
                                } else {
                                    M0 = qf6.M0(2131752604, null);
                                    a0 = qf6.a0("CallAlert", null, 2131752605, mhc.r(user));
                                }
                                di diVar = new di(parentActivity);
                                es7.i(diVar);
                                uub.X(diVar, wtb.j5, null);
                                diVar.setTextSize(1, 16.0f);
                                diVar.setGravity((qf6.a0 ? 5 : 3) | 48);
                                diVar.setText(pl.U2(a0));
                                pc0 pc0Var = new pc0((stb) null);
                                pc0Var.s(pl.M(12.0f));
                                pc0Var.p = 1.0f;
                                eVar.getCurrentAccount();
                                pc0Var.q(user);
                                bf0 bf0Var = new bf0(parentActivity);
                                bf0Var.setRoundRadius(pl.M(20.0f));
                                bf0Var.g(user, pc0Var);
                                frameLayout.addView(bf0Var, sye.d(40, 40.0f, (qf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                TextView textView = new TextView(parentActivity);
                                zt2.t(textView, wtb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((qf6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(M0);
                                boolean z2 = qf6.a0;
                                frameLayout.addView(textView, sye.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(diVar, sye.d(-2, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(qf6.M0(2131752607, null), new jh(eVar, user, z, b));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                eVar.showDialog(alertDialog$Builder.a);
                            }

                            public static void p0(Activity activity, int i, Runnable runnable, boolean z, stb stbVar) {
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                int i2 = ah7.s1(i).i3;
                                if ((i2 & 1) != 0) {
                                    a10.s(null, 2131748429, arrayList, 0, arrayList2);
                                }
                                if ((i2 & 2) != 0) {
                                    a10.s(null, 2131748431, arrayList, 1, arrayList2);
                                }
                                if ((i2 & 4) != 0) {
                                    a10.s(null, 2131748427, arrayList, 3, arrayList2);
                                }
                                arrayList.add(qf6.M0(2131748430, null));
                                byte b = 2;
                                arrayList2.add(2);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
                                alertDialog$Builder.a.S = qf6.M0(2131748428, null);
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(1);
                                alertDialog$Builder.n(linearLayout);
                                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                    t79 t79Var = new t79(activity, stbVar);
                                    t79Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                                    t79Var.setTag(Integer.valueOf(i3));
                                    a(t79Var, wtb.g7, wtb.E5, null);
                                    t79Var.b((CharSequence) arrayList.get(i3), mka.k0 == ((Integer) arrayList2.get(i3)).intValue());
                                    int i4 = wtb.i6;
                                    fg0 f0 = wtb.f0(wtb.w0(null, i4, false), 2, -1);
                                    qub M = uub.M(i4);
                                    t79Var.setBackground(f0);
                                    uub.j(t79Var, f0, null, M, null);
                                    linearLayout.addView(t79Var);
                                    t79Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, b));
                                }
                                if (!z) {
                                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                }
                                qd o = alertDialog$Builder.o();
                                if (z) {
                                    o.setCanceledOnTouchOutside(false);
                                }
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                            
                                if (oe2.p0(r35) == false) goto L60;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                            
                                r8 = new ji2(1, r38, r6);
                                r11[0] = r8;
                                r8.setBackgroundDrawable(wtb.L0(false));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                            
                                if (r35 == null) goto L63;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                            
                                r11[0].e(qf6.M0(2131751481, null), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                            
                                r2 = r11[0];
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                            
                                if (qf6.a0 == false) goto L67;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                            
                                r4 = pl.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                            
                                if (qf6.a0 == false) goto L72;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                            
                                r5 = pl.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                            
                                r2.setPadding(r4, 0, r5, 0);
                                r15.addView(r11[0], sye.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                r11[0].c(false, false);
                                r11[0].setOnClickListener(new le(r1, 2));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
                            
                                r5 = pl.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
                            
                                r4 = pl.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:66:0x01bf, code lost:
                            
                                r11[0].e(qf6.a0("DeleteMessagesOptionAlso", null, 2131751482, mhc.k(r34, true)), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                            
                                if (oe2.p0(r35) == false) goto L60;
                             */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, gj7 gj7Var, stb stbVar) {
                                boolean z2;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (user == null && chat == null) {
                                    return;
                                }
                                int currentAccount = eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, parentActivity);
                                long e = ygc.h(currentAccount).e();
                                ji2[] ji2VarArr = new ji2[1];
                                bi biVar = new bi(parentActivity);
                                es7.i(biVar);
                                uub.X(biVar, wtb.j5, null);
                                biVar.setTextSize(1, 16.0f);
                                biVar.setGravity((qf6.a0 ? 5 : 3) | 48);
                                ci ciVar = new ci(parentActivity, ji2VarArr);
                                alertDialog$Builder.n(ciVar);
                                TextView textView = new TextView(parentActivity);
                                zt2.t(textView, wtb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((qf6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                ciVar.addView(textView, sye.d(-1, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                ciVar.addView(biVar, sye.d(-2, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                if (i == -1) {
                                    textView.setText(qf6.a0("ClearHistory", null, 2131752046, new Object[0]));
                                    if (user != null) {
                                        biVar.setText(pl.U2(qf6.a0("AreYouSureClearHistoryWithUser", null, 2131754092, mhc.r(user))));
                                    } else if (z) {
                                        if (oe2.V(chat)) {
                                            biVar.setText(pl.U2(qf6.a0("AreYouSureClearHistoryWithChannel", null, 2131754095, chat.title)));
                                            z2 = false;
                                        } else {
                                            biVar.setText(pl.U2(qf6.a0("AreYouSureClearHistoryWithChat", null, 2131754094, chat.title)));
                                        }
                                    } else if (chat.megagroup) {
                                        biVar.setText(qf6.M0(2131754097, null));
                                    } else {
                                        biVar.setText(qf6.M0(2131754099, null));
                                    }
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    textView.setText(qf6.G(i, "DeleteDays", new Object[0]));
                                    biVar.setText(qf6.M0(2131751492, null));
                                }
                                boolean[] zArr = new boolean[1];
                                zArr[z2 ? 1 : 0] = z2;
                                if (chat != null && z && oe2.t0(chat)) {
                                    zArr[z2 ? 1 : 0] = true;
                                }
                                if (user != null) {
                                    long j = user.id;
                                    if (j != e) {
                                        if (j != 489000) {
                                        }
                                    }
                                }
                                if (chat != null) {
                                    if (z) {
                                        if (!oe2.t0(chat)) {
                                            if (!oe2.V(chat)) {
                                            }
                                        }
                                    }
                                }
                                CharSequence M0 = qf6.M0(2131751555, null);
                                if (chat != null && z && oe2.t0(chat) && !oe2.V(chat)) {
                                    M0 = qf6.M0(2131752048, null);
                                }
                                alertDialog$Builder.j(M0, new o(gj7Var, zArr, (byte) 10));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                qd qdVar = alertDialog$Builder.a;
                                eVar.showDialog(qdVar);
                                TextView textView2 = (TextView) qdVar.c(-1);
                                if (textView2 != null) {
                                    uub.X(textView2, wtb.q7, null);
                                }
                            }

                            public static void q0(int i, stb stbVar, e eVar) {
                                if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, eVar.getParentActivity());
                                String M0 = qf6.M0(2131743555, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                if (i == 1) {
                                    qdVar.U = qf6.M0(2131751044, null);
                                } else if (i == 2) {
                                    qdVar.U = qf6.M0(2131751056, null);
                                } else if (i == 3) {
                                    qdVar.U = qf6.M0(2131751050, null);
                                } else if (i == 4) {
                                    qdVar.U = qf6.M0(2131751043, null);
                                } else if (i == 5) {
                                    qdVar.U = qf6.M0(2131751055, null);
                                } else if (i == 6) {
                                    qdVar.U = qf6.M0(2131751049, null);
                                } else if (i == 7) {
                                    qdVar.U = qf6.M0(2131751047, null);
                                } else if (i == 8) {
                                    qdVar.U = qf6.M0(2131751048, null);
                                } else if (i == 9) {
                                    qdVar.U = qf6.M0(2131751039, null);
                                } else if (i == 10) {
                                    qdVar.U = qf6.M0(2131751051, null);
                                } else if (i == 11) {
                                    qdVar.U = qf6.M0(2131751040, null);
                                } else if (i == 12) {
                                    qdVar.U = qf6.M0(2131751052, null);
                                } else if (i == 13) {
                                    qdVar.U = qf6.M0(2131751037, null);
                                } else if (i == 14) {
                                    qdVar.U = qf6.M0(2131751038, null);
                                } else if (i == 15) {
                                    qdVar.U = qf6.M0(2131751045, null);
                                } else if (i == 16) {
                                    qdVar.U = qf6.M0(2131751046, null);
                                } else if (i == 17) {
                                    qdVar.U = qf6.M0(2131751057, null);
                                } else if (i == 18) {
                                    qdVar.U = qf6.M0(2131751058, null);
                                } else if (i == 19) {
                                    qdVar.U = qf6.M0(2131751053, null);
                                } else if (i == 20) {
                                    qdVar.U = qf6.M0(2131751054, null);
                                } else if (i == 21) {
                                    qdVar.U = qf6.M0(2131751041, null);
                                } else if (i == 22) {
                                    qdVar.U = qf6.M0(2131751042, null);
                                }
                                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                eVar.showDialog(qdVar, true, null);
                            }

                            public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, gj7 gj7Var) {
                                s(eVar, z, false, chat, user, z2, z3, z4, z5, gj7Var, eVar != null ? eVar.getResourceProvider() : null);
                            }

                            public static qd r0(e eVar, String str, String str2, stb stbVar) {
                                if (eVar == null) {
                                    eVar = LaunchActivity.S();
                                }
                                if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                    return null;
                                }
                                qd qdVar = L(eVar.getParentActivity(), str, str2, null, null, stbVar).a;
                                eVar.showDialog(qdVar);
                                return qdVar;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:101:0x069e  */
                            /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:104:0x0609  */
                            /* JADX WARN: Removed duplicated region for block: B:133:0x0486  */
                            /* JADX WARN: Removed duplicated region for block: B:184:0x042a  */
                            /* JADX WARN: Removed duplicated region for block: B:205:0x030e  */
                            /* JADX WARN: Removed duplicated region for block: B:213:0x038f  */
                            /* JADX WARN: Removed duplicated region for block: B:216:0x03a0  */
                            /* JADX WARN: Removed duplicated region for block: B:220:0x03e2  */
                            /* JADX WARN: Removed duplicated region for block: B:222:0x03a9  */
                            /* JADX WARN: Removed duplicated region for block: B:223:0x0394  */
                            /* JADX WARN: Removed duplicated region for block: B:225:0x0345  */
                            /* JADX WARN: Removed duplicated region for block: B:236:0x03ef  */
                            /* JADX WARN: Removed duplicated region for block: B:90:0x03f4  */
                            /* JADX WARN: Removed duplicated region for block: B:94:0x0441  */
                            /* JADX WARN: Removed duplicated region for block: B:98:0x0601  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final gj7 gj7Var, final stb stbVar) {
                                long j;
                                boolean z7;
                                pc0 pc0Var;
                                TLRPC.Chat chat2;
                                ji2[] ji2VarArr;
                                xh xhVar;
                                ArrayList arrayList;
                                qd qdVar;
                                pc0 pc0Var2;
                                float f;
                                float f2;
                                boolean z8;
                                pc0 pc0Var3;
                                boolean z9;
                                boolean z10;
                                String str;
                                CharSequence M0;
                                TextView textView;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (chat == null && user == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                final Activity parentActivity = eVar.getParentActivity();
                                final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, parentActivity);
                                long e = ygc.h(currentAccount).e();
                                ji2[] ji2VarArr2 = new ji2[1];
                                xh xhVar2 = new xh(parentActivity);
                                es7.i(xhVar2);
                                uub.X(xhVar2, wtb.j5, null);
                                xhVar2.setTextSize(1, 16.0f);
                                xhVar2.setGravity((qf6.a0 ? 5 : 3) | 48);
                                if (!z6 && oe2.T(chat) && oe2.t0(chat)) {
                                    j = e;
                                    z7 = true;
                                } else {
                                    j = e;
                                    z7 = false;
                                }
                                yh yhVar = new yh(parentActivity, ji2VarArr2);
                                qd qdVar2 = alertDialog$Builder.a;
                                qdVar2.H = (byte) 6;
                                alertDialog$Builder.n(yhVar);
                                pc0 pc0Var4 = new pc0((stb) null);
                                pc0Var4.s(pl.M(18.0f));
                                bf0 bf0Var = new bf0(parentActivity);
                                bf0Var.setRoundRadius(pl.M(15.0f));
                                yhVar.addView(bf0Var, sye.d(30, 30.0f, (qf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                vn vnVar = new vn(parentActivity, false, false, false);
                                uub.U(vnVar, wtb.E8, null);
                                vnVar.setTextSize(pl.M(20.0f));
                                vnVar.setTypeface(pl.o());
                                vnVar.setGravity((qf6.a0 ? 5 : 3) | 16);
                                vnVar.setEllipsizeByGradient(true);
                                final boolean z11 = z7;
                                if (z) {
                                    if (z7) {
                                        vnVar.setText(qf6.M0(2131752045, null));
                                    } else {
                                        vnVar.setText(qf6.M0(2131752046, null));
                                    }
                                } else if (chat == null) {
                                    vnVar.setText(qf6.M0(2131751510, null));
                                } else if (oe2.Y(chat)) {
                                    vnVar.setText(qf6.M0(2131751891, null));
                                } else if (!oe2.T(chat)) {
                                    vnVar.setText(qf6.M0(2131748734, null));
                                } else if (chat.monoforum) {
                                    vnVar.setText(qf6.M0(2131748738, null));
                                } else if (chat.megagroup) {
                                    vnVar.setText(qf6.M0(2131748734, null));
                                } else {
                                    vnVar.setText(qf6.M0(2131748747, null));
                                }
                                boolean z12 = qf6.a0;
                                yhVar.addView(vnVar, sye.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                yhVar.addView(xhVar2, sye.d(-2, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                if (oe2.p0(chat)) {
                                    pc0Var = pc0Var4;
                                    chat2 = eVar.getMessagesController().u1(chat.id);
                                } else {
                                    pc0Var = pc0Var4;
                                    chat2 = null;
                                }
                                boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && ah7.s1(currentAccount).X2) && (user != null ? ah7.s1(currentAccount).W2 : ah7.s1(currentAccount).V2) == Integer.MAX_VALUE;
                                final boolean[] zArr = new boolean[1];
                                if (user != null) {
                                    ji2VarArr = ji2VarArr2;
                                    xhVar = xhVar2;
                                    arrayList = (ArrayList) ah7.s1(currentAccount).U.f(user.id);
                                } else {
                                    ji2VarArr = ji2VarArr2;
                                    xhVar = xhVar2;
                                    arrayList = null;
                                }
                                boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((u87) arrayList.get(0)).k == null || (!(((u87) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((u87) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                if (user != null) {
                                    f = 10.0f;
                                    if (user.bot) {
                                        pc0Var2 = pc0Var;
                                        f2 = 8.0f;
                                        if (user.id != 489000) {
                                            ji2 ji2Var = new ji2(1, stbVar, parentActivity);
                                            ji2VarArr[0] = ji2Var;
                                            ji2Var.setBackground(wtb.L0(false));
                                            ji2VarArr[0].e(qf6.M0(2131753679, null), "", false, false, false);
                                            qdVar = qdVar2;
                                            ji2VarArr[0].setPadding(qf6.a0 ? pl.M(16.0f) : pl.M(8.0f), pl.M(10.0f), qf6.a0 ? pl.M(8.0f) : pl.M(16.0f), pl.M(10.0f));
                                            ji2 ji2Var2 = ji2VarArr[0];
                                            zArr[0] = true;
                                            ji2Var2.c(true, false);
                                            ji2VarArr[0].setMultiline(true);
                                            yhVar.addView(ji2VarArr[0], sye.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            ji2VarArr[0].setOnClickListener(new le(zArr, (byte) 1));
                                            pc0Var3 = pc0Var2;
                                            z9 = false;
                                            if (user == null) {
                                                pc0 pc0Var5 = pc0Var3;
                                                if (mhc.B(user)) {
                                                    pc0Var5.p = 0.6f;
                                                    pc0Var5.f(12);
                                                    bf0Var.n(null, null, pc0Var5, user);
                                                } else if (user.id == j) {
                                                    pc0Var5.p = 0.6f;
                                                    pc0Var5.f(1);
                                                    bf0Var.n(null, null, pc0Var5, user);
                                                } else {
                                                    pc0Var5.p = 1.0f;
                                                    eVar.getCurrentAccount();
                                                    pc0Var5.q(user);
                                                    bf0Var.g(user, pc0Var5);
                                                }
                                            } else {
                                                pc0 pc0Var6 = pc0Var3;
                                                eVar.getCurrentAccount();
                                                pc0Var6.p(chat2 != null ? chat2 : chat);
                                                bf0Var.g(chat2 != null ? chat2 : chat, pc0Var6);
                                            }
                                            if (z2) {
                                                xh xhVar3 = xhVar;
                                                if (!z) {
                                                    str = null;
                                                    if (user != null) {
                                                        if (z3) {
                                                            xhVar3.setText(pl.U2(qf6.a0(null, null, 2131754072, mhc.r(user))));
                                                        } else if (user.id == j) {
                                                            xhVar3.setText(pl.U2(qf6.M0(2131754075, null)));
                                                            str = null;
                                                        } else if (!user.bot || user.support) {
                                                            str = null;
                                                            xhVar3.setText(pl.U2(qf6.a0(null, null, 2131754071, mhc.r(user))));
                                                        } else {
                                                            str = null;
                                                            xhVar3.setText(pl.U2(qf6.a0(null, null, 2131754073, mhc.r(user))));
                                                        }
                                                    } else if (oe2.T(chat)) {
                                                        String a0 = chat2 != null ? qf6.a0(null, null, 2131748089, chat2.title) : chat.title;
                                                        if (chat.megagroup) {
                                                            xhVar3.setText(pl.U2(qf6.a0(null, null, 2131748386, a0)));
                                                        } else {
                                                            xhVar3.setText(pl.U2(qf6.a0(null, null, 2131752353, a0)));
                                                        }
                                                    } else {
                                                        xhVar3.setText(pl.U2(qf6.a0(null, null, 2131754089, chat.title)));
                                                    }
                                                } else if (user == null) {
                                                    String a02 = chat2 != null ? qf6.a0(null, null, 2131748089, chat2.title) : chat.title;
                                                    if (!oe2.T(chat) || (chat.megagroup && !oe2.t0(chat))) {
                                                        str = null;
                                                        xhVar3.setText(pl.U2(qf6.a0(null, null, 2131754094, a02)));
                                                    } else if (chat.megagroup) {
                                                        str = null;
                                                        xhVar3.setText(qf6.M0(2131754097, null));
                                                    } else {
                                                        str = null;
                                                        xhVar3.setText(qf6.M0(2131754099, null));
                                                    }
                                                } else if (z3) {
                                                    str = null;
                                                    xhVar3.setText(pl.U2(qf6.a0(null, null, 2131754093, mhc.r(user))));
                                                } else {
                                                    str = null;
                                                    if (user.id == j) {
                                                        xhVar3.setText(pl.U2(qf6.M0(2131754096, null)));
                                                    } else {
                                                        xhVar3.setText(pl.U2(qf6.a0(null, null, 2131754092, mhc.r(user))));
                                                    }
                                                }
                                            } else if (mhc.D(user)) {
                                                str = null;
                                                xhVar.setText(pl.U2(qf6.M0(2131751538, null)));
                                            } else {
                                                xh xhVar4 = xhVar;
                                                str = null;
                                                if (chat == null || !oe2.V(chat)) {
                                                    xhVar4.setText(pl.U2(qf6.M0(2131751542, null)));
                                                    str = null;
                                                } else {
                                                    xhVar4.setText(pl.U2(qf6.M0(2131751541, null)));
                                                }
                                            }
                                            if (!z2) {
                                                M0 = qf6.M0(2131751547, str);
                                            } else if (z) {
                                                M0 = z11 ? qf6.M0(2131752045, str) : qf6.M0(2131752047, str);
                                            } else if (z9 && zArr[0]) {
                                                M0 = qf6.M0(oe2.V(chat) ? 2131752388 : 2131751487, str);
                                            } else {
                                                M0 = oe2.T(chat) ? chat.monoforum ? qf6.M0(2131748738, str) : chat.megagroup ? qf6.M0(2131748733, str) : qf6.M0(2131748745, str) : qf6.M0(2131751510, str);
                                            }
                                            qd qdVar3 = qdVar;
                                            alertDialog$Builder.j(M0, new nd() { // from class: ug
                                                @Override // nd
                                                public final void n(qd qdVar4, int i) {
                                                    boolean z15 = z11;
                                                    final boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final gj7 gj7Var2 = gj7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = mhc.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final stb stbVar2 = stbVar;
                                                        if (D) {
                                                            rj.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, gj7Var2, stbVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            pj7 a03 = pj7.a0(eVar2.getCurrentAccount());
                                                            a03.a.b(new qi7(a03, user2.id, new ij7() { // from class: ne
                                                                @Override // ij7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    gj7 gj7Var3 = gj7Var2;
                                                                    if (i2 < 50) {
                                                                        gj7Var3.i(zArr3[0]);
                                                                    } else {
                                                                        rj.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, gj7Var3, stbVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (oe2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            final k11 g = alertDialog$Builder.a.g(-1, true, true);
                                                            g.d();
                                                            TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                            tL_channels_getFutureCreatorAfterLeave.channel = ah7.i1(chat3);
                                                            final int i2 = currentAccount;
                                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                            qc qcVar = new qc((byte) 0);
                                                            final Activity activity = parentActivity;
                                                            connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, qcVar, new jic() { // from class: oe
                                                                @Override // jic
                                                                public final void a(Object obj, Object obj2) {
                                                                    TLRPC.User user3 = (TLRPC.User) obj;
                                                                    k11.this.c(false);
                                                                    TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                    gj7 gj7Var3 = gj7Var2;
                                                                    if (user4 == null) {
                                                                        gj7Var3.i(z16 || zArr2[0]);
                                                                        return;
                                                                    }
                                                                    Activity activity2 = activity;
                                                                    TLRPC.Chat chat4 = chat3;
                                                                    bf bfVar = new bf(activity2, chat4, user4, i2, gj7Var3, stbVar2, (byte) 0);
                                                                    cf cfVar = new cf(gj7Var3, (byte) 0);
                                                                    e eVar3 = eVar2;
                                                                    if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                        return;
                                                                    }
                                                                    Context context = eVar3.getContext();
                                                                    TLRPC.User f3 = ygc.h(eVar3.getCurrentAccount()).f();
                                                                    boolean V = oe2.V(chat4);
                                                                    FrameLayout frameLayout = new FrameLayout(context);
                                                                    frameLayout.setClipToPadding(false);
                                                                    frameLayout.setClipChildren(false);
                                                                    bf0 bf0Var2 = new bf0(context);
                                                                    pc0 pc0Var7 = new pc0((stb) null);
                                                                    pc0Var7.q(f3);
                                                                    bf0Var2.setRoundRadius(pl.M(30.0f));
                                                                    bf0Var2.g(f3, pc0Var7);
                                                                    frameLayout.addView(bf0Var2, sye.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                    ImageView imageView = new ImageView(context);
                                                                    imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                    uub.s(imageView, wtb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                    frameLayout.addView(imageView, sye.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                    zh zhVar = new zh(context);
                                                                    pc0 pc0Var8 = new pc0((stb) null);
                                                                    pc0Var8.q(user4);
                                                                    zhVar.setRoundRadius(pl.M(30.0f));
                                                                    zhVar.g(user4, pc0Var8);
                                                                    frameLayout.addView(zhVar, sye.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                    bf0 bf0Var3 = new bf0(context);
                                                                    pc0 pc0Var9 = new pc0((stb) null);
                                                                    pc0Var9.p(chat4);
                                                                    bf0Var3.setRoundRadius(pl.M(12.0f));
                                                                    bf0Var3.g(chat4, pc0Var9);
                                                                    frameLayout.addView(bf0Var3, sye.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                    qd qdVar5 = alertDialog$Builder2.a;
                                                                    qdVar5.P0 = -1.0f;
                                                                    qdVar5.W = frameLayout;
                                                                    qdVar5.S = qf6.M0(V ? 2131748743 : 2131748735, null);
                                                                    qdVar5.U = pl.U2(qf6.a0(null, null, V ? 2131748744 : 2131748736, mhc.r(user4), chat4.title));
                                                                    alertDialog$Builder2.g(qf6.M0(2131754195, null), new m0(bfVar, (byte) 11));
                                                                    alertDialog$Builder2.h(qf6.M0(2131752562, null), null);
                                                                    alertDialog$Builder2.j(qf6.M0(V ? 2131748747 : 2131748733, null), new m0(cfVar, (byte) 12));
                                                                    qdVar5.show();
                                                                    View c = qdVar5.c(-1);
                                                                    if (c instanceof TextView) {
                                                                        uub.X((TextView) c, wtb.q7, null);
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                        gj7Var2 = gj7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    gj7Var2.i(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                            eVar.showDialog(qdVar3);
                                            textView = (TextView) qdVar3.c(-1);
                                            if (textView == null) {
                                                uub.X(textView, wtb.q7, null);
                                                return;
                                            }
                                            return;
                                        }
                                        qdVar = qdVar2;
                                        if (!z2 || (((!z3 || z) && !z13) || mhc.z(user) || z14)) {
                                            z8 = (z4 || z || chat == null || !chat.creator) ? false : true;
                                            if (!z8) {
                                                pc0Var3 = pc0Var2;
                                                z9 = z8;
                                                if (user == null) {
                                                }
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                                qd qdVar32 = qdVar;
                                                alertDialog$Builder.j(M0, new nd() { // from class: ug
                                                    @Override // nd
                                                    public final void n(qd qdVar4, int i) {
                                                        boolean z15 = z11;
                                                        final boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final gj7 gj7Var2 = gj7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = mhc.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final stb stbVar2 = stbVar;
                                                            if (D) {
                                                                rj.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, gj7Var2, stbVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                pj7 a03 = pj7.a0(eVar2.getCurrentAccount());
                                                                a03.a.b(new qi7(a03, user2.id, new ij7() { // from class: ne
                                                                    @Override // ij7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        gj7 gj7Var3 = gj7Var2;
                                                                        if (i2 < 50) {
                                                                            gj7Var3.i(zArr3[0]);
                                                                        } else {
                                                                            rj.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, gj7Var3, stbVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (oe2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                final k11 g = alertDialog$Builder.a.g(-1, true, true);
                                                                g.d();
                                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                                tL_channels_getFutureCreatorAfterLeave.channel = ah7.i1(chat3);
                                                                final int i2 = currentAccount;
                                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                                qc qcVar = new qc((byte) 0);
                                                                final Activity activity = parentActivity;
                                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, qcVar, new jic() { // from class: oe
                                                                    @Override // jic
                                                                    public final void a(Object obj, Object obj2) {
                                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                                        k11.this.c(false);
                                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                        gj7 gj7Var3 = gj7Var2;
                                                                        if (user4 == null) {
                                                                            gj7Var3.i(z16 || zArr2[0]);
                                                                            return;
                                                                        }
                                                                        Activity activity2 = activity;
                                                                        TLRPC.Chat chat4 = chat3;
                                                                        bf bfVar = new bf(activity2, chat4, user4, i2, gj7Var3, stbVar2, (byte) 0);
                                                                        cf cfVar = new cf(gj7Var3, (byte) 0);
                                                                        e eVar3 = eVar2;
                                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                            return;
                                                                        }
                                                                        Context context = eVar3.getContext();
                                                                        TLRPC.User f3 = ygc.h(eVar3.getCurrentAccount()).f();
                                                                        boolean V = oe2.V(chat4);
                                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                                        frameLayout.setClipToPadding(false);
                                                                        frameLayout.setClipChildren(false);
                                                                        bf0 bf0Var2 = new bf0(context);
                                                                        pc0 pc0Var7 = new pc0((stb) null);
                                                                        pc0Var7.q(f3);
                                                                        bf0Var2.setRoundRadius(pl.M(30.0f));
                                                                        bf0Var2.g(f3, pc0Var7);
                                                                        frameLayout.addView(bf0Var2, sye.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                        ImageView imageView = new ImageView(context);
                                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                        uub.s(imageView, wtb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                        frameLayout.addView(imageView, sye.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                        zh zhVar = new zh(context);
                                                                        pc0 pc0Var8 = new pc0((stb) null);
                                                                        pc0Var8.q(user4);
                                                                        zhVar.setRoundRadius(pl.M(30.0f));
                                                                        zhVar.g(user4, pc0Var8);
                                                                        frameLayout.addView(zhVar, sye.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                        bf0 bf0Var3 = new bf0(context);
                                                                        pc0 pc0Var9 = new pc0((stb) null);
                                                                        pc0Var9.p(chat4);
                                                                        bf0Var3.setRoundRadius(pl.M(12.0f));
                                                                        bf0Var3.g(chat4, pc0Var9);
                                                                        frameLayout.addView(bf0Var3, sye.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                        qd qdVar5 = alertDialog$Builder2.a;
                                                                        qdVar5.P0 = -1.0f;
                                                                        qdVar5.W = frameLayout;
                                                                        qdVar5.S = qf6.M0(V ? 2131748743 : 2131748735, null);
                                                                        qdVar5.U = pl.U2(qf6.a0(null, null, V ? 2131748744 : 2131748736, mhc.r(user4), chat4.title));
                                                                        alertDialog$Builder2.g(qf6.M0(2131754195, null), new m0(bfVar, (byte) 11));
                                                                        alertDialog$Builder2.h(qf6.M0(2131752562, null), null);
                                                                        alertDialog$Builder2.j(qf6.M0(V ? 2131748747 : 2131748733, null), new m0(cfVar, (byte) 12));
                                                                        qdVar5.show();
                                                                        View c = qdVar5.c(-1);
                                                                        if (c instanceof TextView) {
                                                                            uub.X((TextView) c, wtb.q7, null);
                                                                        }
                                                                    }
                                                                });
                                                                return;
                                                            }
                                                            gj7Var2 = gj7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        gj7Var2.i(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                                eVar.showDialog(qdVar32);
                                                textView = (TextView) qdVar32.c(-1);
                                                if (textView == null) {
                                                }
                                            }
                                        } else {
                                            z8 = false;
                                        }
                                        ji2 ji2Var3 = new ji2(1, stbVar, parentActivity);
                                        ji2VarArr[0] = ji2Var3;
                                        ji2Var3.setBackground(wtb.L0(false));
                                        if (!z8) {
                                            if (!oe2.T(chat) || chat.megagroup) {
                                                ji2VarArr[0].e(qf6.M0(2131751493, null), "", false, false, false);
                                            } else {
                                                ji2VarArr[0].e(qf6.M0(2131751514, null), "", false, false, false);
                                            }
                                            z10 = true;
                                        } else if (z) {
                                            z10 = true;
                                            ji2VarArr[0].e(qf6.a0(null, null, 2131752037, mhc.k(user, true)), "", false, false, false);
                                        } else {
                                            z10 = true;
                                            ji2VarArr[0].e(qf6.a0(null, null, 2131751482, mhc.k(user, true)), "", false, false, false);
                                        }
                                        ji2VarArr[0].setMultiline(z10);
                                        pc0Var3 = pc0Var2;
                                        ji2VarArr[0].setPadding(!qf6.a0 ? pl.M(16.0f) : pl.M(f2), pl.M(f), !qf6.a0 ? pl.M(f2) : pl.M(16.0f), pl.M(f));
                                        yhVar.addView(ji2VarArr[0], sye.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        tg tgVar = new tg(z8, chat, alertDialog$Builder, zArr);
                                        ji2VarArr[0].setOnClickListener(new t(zArr, tgVar, (byte) 15));
                                        if (z5) {
                                            ji2 ji2Var4 = ji2VarArr[0];
                                            zArr[0] = true;
                                            ji2Var4.c(true, false);
                                            tgVar.run();
                                        }
                                        z9 = z8;
                                        if (user == null) {
                                        }
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                        qd qdVar322 = qdVar;
                                        alertDialog$Builder.j(M0, new nd() { // from class: ug
                                            @Override // nd
                                            public final void n(qd qdVar4, int i) {
                                                boolean z15 = z11;
                                                final boolean z16 = z2;
                                                final boolean[] zArr2 = zArr;
                                                final gj7 gj7Var2 = gj7Var;
                                                boolean z17 = true;
                                                if (!z15 && !z16 && !z3) {
                                                    final TLRPC.User user2 = user;
                                                    boolean D = mhc.D(user2);
                                                    final e eVar2 = eVar;
                                                    final boolean z18 = z;
                                                    final TLRPC.Chat chat3 = chat;
                                                    final boolean z19 = z4;
                                                    final boolean z20 = z6;
                                                    final stb stbVar2 = stbVar;
                                                    if (D) {
                                                        rj.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, gj7Var2, stbVar2);
                                                        return;
                                                    }
                                                    if (user2 != null && zArr2[0]) {
                                                        pj7 a03 = pj7.a0(eVar2.getCurrentAccount());
                                                        a03.a.b(new qi7(a03, user2.id, new ij7() { // from class: ne
                                                            @Override // ij7
                                                            public final void a(int i2) {
                                                                boolean[] zArr3 = zArr2;
                                                                gj7 gj7Var3 = gj7Var2;
                                                                if (i2 < 50) {
                                                                    gj7Var3.i(zArr3[0]);
                                                                } else {
                                                                    rj.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, gj7Var3, stbVar2);
                                                                }
                                                            }
                                                        }, (byte) 0));
                                                        return;
                                                    }
                                                    if (oe2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                        final k11 g = alertDialog$Builder.a.g(-1, true, true);
                                                        g.d();
                                                        TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                        tL_channels_getFutureCreatorAfterLeave.channel = ah7.i1(chat3);
                                                        final int i2 = currentAccount;
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                        qc qcVar = new qc((byte) 0);
                                                        final Activity activity = parentActivity;
                                                        connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, qcVar, new jic() { // from class: oe
                                                            @Override // jic
                                                            public final void a(Object obj, Object obj2) {
                                                                TLRPC.User user3 = (TLRPC.User) obj;
                                                                k11.this.c(false);
                                                                TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                gj7 gj7Var3 = gj7Var2;
                                                                if (user4 == null) {
                                                                    gj7Var3.i(z16 || zArr2[0]);
                                                                    return;
                                                                }
                                                                Activity activity2 = activity;
                                                                TLRPC.Chat chat4 = chat3;
                                                                bf bfVar = new bf(activity2, chat4, user4, i2, gj7Var3, stbVar2, (byte) 0);
                                                                cf cfVar = new cf(gj7Var3, (byte) 0);
                                                                e eVar3 = eVar2;
                                                                if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                    return;
                                                                }
                                                                Context context = eVar3.getContext();
                                                                TLRPC.User f3 = ygc.h(eVar3.getCurrentAccount()).f();
                                                                boolean V = oe2.V(chat4);
                                                                FrameLayout frameLayout = new FrameLayout(context);
                                                                frameLayout.setClipToPadding(false);
                                                                frameLayout.setClipChildren(false);
                                                                bf0 bf0Var2 = new bf0(context);
                                                                pc0 pc0Var7 = new pc0((stb) null);
                                                                pc0Var7.q(f3);
                                                                bf0Var2.setRoundRadius(pl.M(30.0f));
                                                                bf0Var2.g(f3, pc0Var7);
                                                                frameLayout.addView(bf0Var2, sye.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                ImageView imageView = new ImageView(context);
                                                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                uub.s(imageView, wtb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                frameLayout.addView(imageView, sye.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                zh zhVar = new zh(context);
                                                                pc0 pc0Var8 = new pc0((stb) null);
                                                                pc0Var8.q(user4);
                                                                zhVar.setRoundRadius(pl.M(30.0f));
                                                                zhVar.g(user4, pc0Var8);
                                                                frameLayout.addView(zhVar, sye.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                bf0 bf0Var3 = new bf0(context);
                                                                pc0 pc0Var9 = new pc0((stb) null);
                                                                pc0Var9.p(chat4);
                                                                bf0Var3.setRoundRadius(pl.M(12.0f));
                                                                bf0Var3.g(chat4, pc0Var9);
                                                                frameLayout.addView(bf0Var3, sye.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                qd qdVar5 = alertDialog$Builder2.a;
                                                                qdVar5.P0 = -1.0f;
                                                                qdVar5.W = frameLayout;
                                                                qdVar5.S = qf6.M0(V ? 2131748743 : 2131748735, null);
                                                                qdVar5.U = pl.U2(qf6.a0(null, null, V ? 2131748744 : 2131748736, mhc.r(user4), chat4.title));
                                                                alertDialog$Builder2.g(qf6.M0(2131754195, null), new m0(bfVar, (byte) 11));
                                                                alertDialog$Builder2.h(qf6.M0(2131752562, null), null);
                                                                alertDialog$Builder2.j(qf6.M0(V ? 2131748747 : 2131748733, null), new m0(cfVar, (byte) 12));
                                                                qdVar5.show();
                                                                View c = qdVar5.c(-1);
                                                                if (c instanceof TextView) {
                                                                    uub.X((TextView) c, wtb.q7, null);
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                    gj7Var2 = gj7Var2;
                                                }
                                                if (!z16 && !zArr2[0]) {
                                                    z17 = false;
                                                }
                                                gj7Var2.i(z17);
                                            }
                                        });
                                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                        eVar.showDialog(qdVar322);
                                        textView = (TextView) qdVar322.c(-1);
                                        if (textView == null) {
                                        }
                                    } else {
                                        qdVar = qdVar2;
                                        pc0Var2 = pc0Var;
                                    }
                                } else {
                                    qdVar = qdVar2;
                                    pc0Var2 = pc0Var;
                                    f = 10.0f;
                                }
                                f2 = 8.0f;
                                if (z2) {
                                }
                                if (z4) {
                                }
                                if (!z8) {
                                }
                                ji2 ji2Var32 = new ji2(1, stbVar, parentActivity);
                                ji2VarArr[0] = ji2Var32;
                                ji2Var32.setBackground(wtb.L0(false));
                                if (!z8) {
                                }
                                ji2VarArr[0].setMultiline(z10);
                                pc0Var3 = pc0Var2;
                                ji2VarArr[0].setPadding(!qf6.a0 ? pl.M(16.0f) : pl.M(f2), pl.M(f), !qf6.a0 ? pl.M(f2) : pl.M(16.0f), pl.M(f));
                                yhVar.addView(ji2VarArr[0], sye.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                tg tgVar2 = new tg(z8, chat, alertDialog$Builder, zArr);
                                ji2VarArr[0].setOnClickListener(new t(zArr, tgVar2, (byte) 15));
                                if (z5) {
                                }
                                z9 = z8;
                                if (user == null) {
                                }
                                if (z2) {
                                }
                                if (!z2) {
                                }
                                qd qdVar3222 = qdVar;
                                alertDialog$Builder.j(M0, new nd() { // from class: ug
                                    @Override // nd
                                    public final void n(qd qdVar4, int i) {
                                        boolean z15 = z11;
                                        final boolean z16 = z2;
                                        final boolean[] zArr2 = zArr;
                                        final gj7 gj7Var2 = gj7Var;
                                        boolean z17 = true;
                                        if (!z15 && !z16 && !z3) {
                                            final TLRPC.User user2 = user;
                                            boolean D = mhc.D(user2);
                                            final e eVar2 = eVar;
                                            final boolean z18 = z;
                                            final TLRPC.Chat chat3 = chat;
                                            final boolean z19 = z4;
                                            final boolean z20 = z6;
                                            final stb stbVar2 = stbVar;
                                            if (D) {
                                                rj.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, gj7Var2, stbVar2);
                                                return;
                                            }
                                            if (user2 != null && zArr2[0]) {
                                                pj7 a03 = pj7.a0(eVar2.getCurrentAccount());
                                                a03.a.b(new qi7(a03, user2.id, new ij7() { // from class: ne
                                                    @Override // ij7
                                                    public final void a(int i2) {
                                                        boolean[] zArr3 = zArr2;
                                                        gj7 gj7Var3 = gj7Var2;
                                                        if (i2 < 50) {
                                                            gj7Var3.i(zArr3[0]);
                                                        } else {
                                                            rj.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, gj7Var3, stbVar2);
                                                        }
                                                    }
                                                }, (byte) 0));
                                                return;
                                            }
                                            if (oe2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                final k11 g = alertDialog$Builder.a.g(-1, true, true);
                                                g.d();
                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                tL_channels_getFutureCreatorAfterLeave.channel = ah7.i1(chat3);
                                                final int i2 = currentAccount;
                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                qc qcVar = new qc((byte) 0);
                                                final Activity activity = parentActivity;
                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, qcVar, new jic() { // from class: oe
                                                    @Override // jic
                                                    public final void a(Object obj, Object obj2) {
                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                        k11.this.c(false);
                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                        gj7 gj7Var3 = gj7Var2;
                                                        if (user4 == null) {
                                                            gj7Var3.i(z16 || zArr2[0]);
                                                            return;
                                                        }
                                                        Activity activity2 = activity;
                                                        TLRPC.Chat chat4 = chat3;
                                                        bf bfVar = new bf(activity2, chat4, user4, i2, gj7Var3, stbVar2, (byte) 0);
                                                        cf cfVar = new cf(gj7Var3, (byte) 0);
                                                        e eVar3 = eVar2;
                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                            return;
                                                        }
                                                        Context context = eVar3.getContext();
                                                        TLRPC.User f3 = ygc.h(eVar3.getCurrentAccount()).f();
                                                        boolean V = oe2.V(chat4);
                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                        frameLayout.setClipToPadding(false);
                                                        frameLayout.setClipChildren(false);
                                                        bf0 bf0Var2 = new bf0(context);
                                                        pc0 pc0Var7 = new pc0((stb) null);
                                                        pc0Var7.q(f3);
                                                        bf0Var2.setRoundRadius(pl.M(30.0f));
                                                        bf0Var2.g(f3, pc0Var7);
                                                        frameLayout.addView(bf0Var2, sye.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                        ImageView imageView = new ImageView(context);
                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                        uub.s(imageView, wtb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                        frameLayout.addView(imageView, sye.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                        zh zhVar = new zh(context);
                                                        pc0 pc0Var8 = new pc0((stb) null);
                                                        pc0Var8.q(user4);
                                                        zhVar.setRoundRadius(pl.M(30.0f));
                                                        zhVar.g(user4, pc0Var8);
                                                        frameLayout.addView(zhVar, sye.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                        bf0 bf0Var3 = new bf0(context);
                                                        pc0 pc0Var9 = new pc0((stb) null);
                                                        pc0Var9.p(chat4);
                                                        bf0Var3.setRoundRadius(pl.M(12.0f));
                                                        bf0Var3.g(chat4, pc0Var9);
                                                        frameLayout.addView(bf0Var3, sye.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                        qd qdVar5 = alertDialog$Builder2.a;
                                                        qdVar5.P0 = -1.0f;
                                                        qdVar5.W = frameLayout;
                                                        qdVar5.S = qf6.M0(V ? 2131748743 : 2131748735, null);
                                                        qdVar5.U = pl.U2(qf6.a0(null, null, V ? 2131748744 : 2131748736, mhc.r(user4), chat4.title));
                                                        alertDialog$Builder2.g(qf6.M0(2131754195, null), new m0(bfVar, (byte) 11));
                                                        alertDialog$Builder2.h(qf6.M0(2131752562, null), null);
                                                        alertDialog$Builder2.j(qf6.M0(V ? 2131748747 : 2131748733, null), new m0(cfVar, (byte) 12));
                                                        qdVar5.show();
                                                        View c = qdVar5.c(-1);
                                                        if (c instanceof TextView) {
                                                            uub.X((TextView) c, wtb.q7, null);
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            gj7Var2 = gj7Var2;
                                        }
                                        if (!z16 && !zArr2[0]) {
                                            z17 = false;
                                        }
                                        gj7Var2.i(z17);
                                    }
                                });
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                eVar.showDialog(qdVar3222);
                                textView = (TextView) qdVar3222.c(-1);
                                if (textView == null) {
                                }
                            }

                            public static qd s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                TextView textView;
                                qd M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                eVar.showDialog(M);
                                if (z && (textView = (TextView) M.c(-1)) != null) {
                                    uub.X(textView, wtb.q7, null);
                                }
                                return M;
                            }

                            public static qd t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, stb stbVar) {
                                int i2;
                                SharedPreferences sharedPreferences = ah7.s1(ygc.t0).Z3;
                                final String p = fu7.p(j, j2, false);
                                if (j != 0) {
                                    StringBuilder sb = new StringBuilder("color_");
                                    sb.append(p);
                                    i2 = sharedPreferences.contains(sb.toString()) ? x07.g("color_", p, sharedPreferences, -16776961) : vh3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                } else {
                                    i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                }
                                LinearLayout l = zt2.l(activity, 1);
                                String[] strArr = {qf6.M0(2131751969, null), qf6.M0(2131751974, null), qf6.M0(2131751963, null), qf6.M0(2131751975, null), qf6.M0(2131751976, null), qf6.M0(2131751977, null), qf6.M0(2131751965, null), qf6.M0(2131751970, null), qf6.M0(2131751964, null)};
                                final int[] iArr = {i2};
                                for (int i3 = 0; i3 < 9; i3++) {
                                    t79 t79Var = new t79(activity, stbVar);
                                    t79Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                                    t79Var.setTag(Integer.valueOf(i3));
                                    int i4 = wqb.e[i3];
                                    t79Var.a(i4, i4);
                                    t79Var.b(strArr[i3], i2 == wqb.f[i3]);
                                    l.addView(t79Var);
                                    t79Var.setOnClickListener(new vf(l, iArr));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
                                String M0 = qf6.M0(2131748732, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                alertDialog$Builder.n(l);
                                alertDialog$Builder.j(qf6.M0(2131745263, null), new nd() { // from class: wf
                                    @Override // nd
                                    public final void n(qd qdVar2, int i5) {
                                        SharedPreferences.Editor edit = ah7.s1(ygc.t0).Z3.edit();
                                        long j3 = j;
                                        int[] iArr2 = iArr;
                                        if (j3 != 0) {
                                            edit.putInt(a10.i("color_", p), iArr2[0]);
                                            fu7.n(ygc.t0).f(j3, j2);
                                        } else {
                                            int i6 = i;
                                            if (i6 == 1) {
                                                edit.putInt("MessagesLed", iArr2[0]);
                                            } else if (i6 == 0) {
                                                edit.putInt("GroupLed", iArr2[0]);
                                            } else if (i6 == 3) {
                                                edit.putInt("StoriesLed", iArr2[0]);
                                            } else if (i6 == 5 || i6 == 4) {
                                                edit.putInt("ReactionLed", iArr2[0]);
                                            } else {
                                                edit.putInt("ChannelLed", iArr2[0]);
                                            }
                                            fu7.n(ygc.t0).g(i6);
                                        }
                                        edit.commit();
                                        runnable.run();
                                    }
                                });
                                alertDialog$Builder.h(qf6.M0(2131748731, null), new tf(j, i, (Object) runnable, (byte) 1));
                                if (j != 0) {
                                    alertDialog$Builder.g(qf6.M0(2131751557, null), new o(p, runnable, (byte) 5));
                                }
                                return qdVar;
                            }

                            public static void t0(String str, e eVar) {
                                if (str == null) {
                                    return;
                                }
                                Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                            }

                            public static void u(e eVar, String str, String str2, String str3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = qf6.M0(2131751745, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = qf6.a0("ContactNotRegistered", null, 2131751746, jx2.m(0, str, str2));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(qf6.M0(2131748920, null), new hf((byte) 0, str3, eVar));
                                eVar.showDialog(qdVar);
                            }

                            public static qd u0(Context context, String str, boolean z) {
                                if (context == null || str == null) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                String M0 = qf6.M0(R.string.AppName, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = str;
                                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                if (z) {
                                    alertDialog$Builder.g(qf6.M0(2131743460, null), new yg(context, (byte) 1));
                                }
                                return alertDialog$Builder.o();
                            }

                            public static AlertDialog$Builder v(Activity activity, final ij7 ij7Var) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                int i = wtb.L5;
                                final byte b = 0;
                                alertDialog$Builder.l(R.raw.permission_request_contacts, 72, wtb.w0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.a.U = pl.U2(qf6.M0(2131751731, null));
                                alertDialog$Builder.j(qf6.M0(2131751730, null), new nd() { // from class: dh
                                    @Override // nd
                                    public final void n(qd qdVar, int i2) {
                                        byte b2 = b;
                                        ij7 ij7Var2 = ij7Var;
                                        switch (b2) {
                                            case 0:
                                                ij7Var2.a(1);
                                                break;
                                            default:
                                                ij7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                final byte b2 = 1;
                                alertDialog$Builder.g(qf6.M0(2131751729, null), new nd() { // from class: dh
                                    @Override // nd
                                    public final void n(qd qdVar, int i2) {
                                        byte b22 = b2;
                                        ij7 ij7Var2 = ij7Var;
                                        switch (b22) {
                                            case 0:
                                                ij7Var2.a(1);
                                                break;
                                            default:
                                                ij7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                return alertDialog$Builder;
                            }

                            public static void v0(fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.set(2, fv7Var2.getValue());
                                calendar.set(1, fv7Var3.getValue());
                                fv7Var.setMinValue(1);
                                fv7Var.setMaxValue(calendar.getActualMaximum(5));
                            }

                            public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, kf kfVar) {
                                if (context == null) {
                                    return null;
                                }
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                final fv7 fv7Var = new fv7(context, null);
                                final fv7 fv7Var2 = new fv7(context, null);
                                final fv7 fv7Var3 = new fv7(context, null);
                                linearLayout.addView(fv7Var2, sye.l(0.3f, 0, -2));
                                final byte b = 0;
                                fv7Var2.setOnScrollListener(new cv7() { // from class: yf
                                    @Override // cv7
                                    public final void b(int i7) {
                                        byte b2 = b;
                                        fv7 fv7Var4 = fv7Var3;
                                        fv7 fv7Var5 = fv7Var;
                                        fv7 fv7Var6 = fv7Var2;
                                        boolean z2 = z;
                                        switch (b2) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    rj.d(fv7Var6, fv7Var5, fv7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    rj.d(fv7Var6, fv7Var5, fv7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    rj.d(fv7Var6, fv7Var5, fv7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                fv7Var.setMinValue(0);
                                fv7Var.setMaxValue(11);
                                linearLayout.addView(fv7Var, sye.l(0.3f, 0, -2));
                                fv7Var.setFormatter(new e((byte) 22));
                                fv7Var.setOnValueChangedListener(new zf(fv7Var2, fv7Var, fv7Var3, (byte) 0));
                                final byte b2 = 1;
                                fv7Var.setOnScrollListener(new cv7() { // from class: yf
                                    @Override // cv7
                                    public final void b(int i7) {
                                        byte b22 = b2;
                                        fv7 fv7Var4 = fv7Var3;
                                        fv7 fv7Var5 = fv7Var;
                                        fv7 fv7Var6 = fv7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    rj.d(fv7Var6, fv7Var5, fv7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    rj.d(fv7Var6, fv7Var5, fv7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    rj.d(fv7Var6, fv7Var5, fv7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i7 = calendar.get(1);
                                fv7Var3.setMinValue(i + i7);
                                fv7Var3.setMaxValue(i2 + i7);
                                fv7Var3.setValue(i7 + i3);
                                linearLayout.addView(fv7Var3, sye.l(0.4f, 0, -2));
                                fv7Var3.setOnValueChangedListener(new zf(fv7Var2, fv7Var, fv7Var3, (byte) 1));
                                final byte b3 = 2;
                                fv7Var3.setOnScrollListener(new cv7() { // from class: yf
                                    @Override // cv7
                                    public final void b(int i72) {
                                        byte b22 = b3;
                                        fv7 fv7Var4 = fv7Var3;
                                        fv7 fv7Var5 = fv7Var;
                                        fv7 fv7Var6 = fv7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i72 == 0) {
                                                    rj.d(fv7Var6, fv7Var5, fv7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i72 == 0) {
                                                    rj.d(fv7Var6, fv7Var5, fv7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i72 == 0) {
                                                    rj.d(fv7Var6, fv7Var5, fv7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                v0(fv7Var2, fv7Var, fv7Var3);
                                if (z) {
                                    d(fv7Var2, fv7Var, fv7Var3);
                                }
                                if (i4 != -1) {
                                    fv7Var2.setValue(i4);
                                    fv7Var.setValue(i5);
                                    fv7Var3.setValue(i6);
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                alertDialog$Builder.a.S = str;
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(qf6.M0(2131745263, null), new ag(z, fv7Var2, fv7Var, fv7Var3, kfVar));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                return alertDialog$Builder;
                            }

                            public static void x(Context context, String str, String str2, long j, pj pjVar) {
                                if (context == null) {
                                    return;
                                }
                                int w0 = wtb.w0(null, wtb.j5, false);
                                int w02 = wtb.w0(null, wtb.h5, false);
                                wtb.w0(null, wtb.Aj, false);
                                wtb.w0(null, wtb.Ej, false);
                                wtb.w0(null, wtb.E8, false);
                                wtb.w0(null, wtb.G8, false);
                                wtb.w0(null, wtb.i6, false);
                                int w03 = wtb.w0(null, wtb.Ji, false);
                                int w04 = wtb.w0(null, wtb.Fi, false);
                                int w05 = wtb.w0(null, wtb.Hi, false);
                                rfd rfdVar = new rfd(context, null);
                                ((ly0) rfdVar.a).u0 = false;
                                fv7 fv7Var = new fv7(context, null);
                                fv7Var.setTextColor(w0);
                                fv7Var.setTextOffset(pl.M(10.0f));
                                fv7Var.setItemCount(5);
                                ni niVar = new ni(context, null);
                                niVar.setItemCount(5);
                                niVar.setTextColor(w0);
                                niVar.setTextOffset(-pl.M(10.0f));
                                pi piVar = new pi(context, null);
                                piVar.setItemCount(5);
                                piVar.setTextColor(w0);
                                piVar.setTextOffset(-pl.M(34.0f));
                                fv7 fv7Var2 = fv7Var;
                                ii iiVar = new ii(context, fv7Var2, niVar, piVar, (byte) 2);
                                iiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                iiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                textView.setTextColor(w0);
                                textView.setTextSize(1, 20.0f);
                                textView.setTypeface(pl.o());
                                frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 4));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                iiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                xb xbVar = new xb(context, (byte) 2);
                                linearLayout.addView(fv7Var2, sye.l(0.5f, 0, es7.s4));
                                fv7Var2.setMinValue(0);
                                fv7Var2.setMaxValue(365);
                                fv7Var2.setWrapSelectorWheel(false);
                                fv7Var2.setFormatter(new e((byte) 25));
                                qe qeVar = new qe((Object) fv7Var2, (Object) niVar, (Object) piVar, (byte) 1);
                                fv7Var2.setOnValueChangedListener(qeVar);
                                niVar.setMinValue(0);
                                niVar.setMaxValue(23);
                                linearLayout.addView(niVar, sye.l(0.2f, 0, es7.s4));
                                niVar.setFormatter(new e((byte) 26));
                                niVar.setOnValueChangedListener(qeVar);
                                piVar.setMinValue(0);
                                piVar.setMaxValue(59);
                                piVar.setValue(0);
                                piVar.setFormatter(new e((byte) 27));
                                linearLayout.addView(piVar, sye.l(0.3f, 0, es7.s4));
                                piVar.setOnValueChangedListener(qeVar);
                                if (j > 0 && j != 2147483646) {
                                    long j2 = j * 1000;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    calendar.set(12, 0);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    calendar.set(11, 0);
                                    int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                                    calendar.setTimeInMillis(j2);
                                    if (timeInMillis >= 0) {
                                        piVar.setValue(calendar.get(12));
                                        niVar.setValue(calendar.get(11));
                                        fv7Var2 = fv7Var2;
                                        fv7Var2.setValue(timeInMillis);
                                    } else {
                                        fv7Var2 = fv7Var2;
                                    }
                                }
                                g(null, null, 0L, 0L, 0, fv7Var2, niVar, piVar);
                                xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                xbVar.setGravity(17);
                                xbVar.setTextColor(w03);
                                xbVar.setTextSize(1, 14.0f);
                                xbVar.setTypeface(pl.o());
                                int M = pl.M(8.0f);
                                xbVar.setBackgroundDrawable(wtb.i0(M, M, M, M, w04, w05, w05));
                                xbVar.setText(str2);
                                iiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                xbVar.setOnClickListener(new fg(fv7Var2, niVar, piVar, calendar, pjVar, rfdVar, (byte) 0));
                                ly0 ly0Var = (ly0) rfdVar.a;
                                ly0Var.N = iiVar;
                                ly0Var.show();
                                ly0Var.o0(w02);
                                ly0Var.H(w02);
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:415:0x0205, code lost:
                            
                                if (java.lang.Math.abs(r11 - r0.k.date) > 86400) goto L92;
                             */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:154:0x06b0  */
                            /* JADX WARN: Removed duplicated region for block: B:157:0x06fc  */
                            /* JADX WARN: Removed duplicated region for block: B:160:0x07d4  */
                            /* JADX WARN: Removed duplicated region for block: B:171:0x0879  */
                            /* JADX WARN: Removed duplicated region for block: B:175:0x0945  */
                            /* JADX WARN: Removed duplicated region for block: B:178:0x0953  */
                            /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:181:0x08b5  */
                            /* JADX WARN: Removed duplicated region for block: B:194:0x0814  */
                            /* JADX WARN: Removed duplicated region for block: B:222:0x0714  */
                            /* JADX WARN: Removed duplicated region for block: B:258:0x06d7  */
                            /* JADX WARN: Type inference failed for: r8v31 */
                            /* JADX WARN: Type inference failed for: r8v32, types: [java.lang.String, nd, stb] */
                            /* JADX WARN: Type inference failed for: r8v34 */
                            /* JADX WARN: Type inference failed for: r8v57 */
                            /* JADX WARN: Type inference failed for: r8v58 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final u87 u87Var, final SparseArray[] sparseArrayArr, final p87 p87Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final jn1 jn1Var, final stb stbVar) {
                                Activity parentActivity;
                                boolean z;
                                long j2;
                                boolean z2;
                                boolean z3;
                                boolean z4;
                                int i3;
                                int i4;
                                boolean z5;
                                boolean z6;
                                boolean z7;
                                boolean z8;
                                int i5;
                                qd qdVar;
                                int i6;
                                boolean z9;
                                boolean z10;
                                boolean z11;
                                ji2 ji2Var;
                                String str;
                                int i7;
                                int i8;
                                TLRPC.MessageAction messageAction;
                                final boolean z12;
                                qd qdVar2;
                                String str2;
                                boolean z13;
                                String str3;
                                ?? r8;
                                AlertDialog$Builder alertDialog$Builder;
                                TextView textView;
                                TextView textView2;
                                int i9;
                                int i10;
                                boolean z14;
                                TLRPC.MessageAction messageAction2;
                                int i11;
                                int i12;
                                final int i13;
                                TLRPC.Message message;
                                int i14;
                                u87 u87Var2 = u87Var;
                                boolean z15 = i2 == 1;
                                boolean z16 = i2 == 3;
                                if (eVar == null) {
                                    return;
                                }
                                if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, stbVar, parentActivity);
                                float f = jn1Var != null ? 0.5f : 0.6f;
                                qd qdVar3 = alertDialog$Builder2.a;
                                qdVar3.R0 = f;
                                int size = p87Var != null ? p87Var.d.size() : u87Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                if (encryptedChat != null) {
                                    z = z16;
                                    j2 = vh3.E(encryptedChat.id);
                                } else {
                                    z = z16;
                                    j2 = user != null ? user.id : -chat.id;
                                }
                                if (z15) {
                                    if (u87Var2 == null || (message = u87Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                        if (p87Var != null) {
                                            ArrayList arrayList = p87Var.d;
                                            if (!arrayList.isEmpty() && arrayList.get(0) != null && ((u87) arrayList.get(0)).k != null && ((u87) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                int i15 = ((u87) arrayList.get(0)).k.date;
                                                i13 = ((u87) arrayList.get(0)).k.schedule_repeat_period;
                                                i12 = i15;
                                            }
                                        }
                                        i12 = 0;
                                        i13 = 0;
                                    } else {
                                        i12 = message.date;
                                        i13 = i14;
                                    }
                                    if (i12 > 0 && i13 > 0) {
                                        String a0 = qf6.a0(null, null, 2131748260, Integer.valueOf(i13));
                                        if (i13 == 31536000) {
                                            a0 = qf6.M0(2131748256, null);
                                        } else if (i13 >= 2592000) {
                                            a0 = qf6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                        } else if (i13 >= 604800) {
                                            a0 = qf6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                        } else if (i13 >= 86400) {
                                            a0 = qf6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                        }
                                        String str4 = a0;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, stbVar, parentActivity);
                                        String M0 = qf6.M0(2131748254, null);
                                        qd qdVar4 = alertDialog$Builder3.a;
                                        qdVar4.S = M0;
                                        qdVar4.U = qf6.M0(2131748255, null);
                                        final int i16 = i12;
                                        alertDialog$Builder3.g(str4, new nd() { // from class: hh
                                            @Override // nd
                                            public final void n(qd qdVar5, int i17) {
                                                p87 p87Var2 = p87.this;
                                                int i18 = currentAccount;
                                                e eVar2 = eVar;
                                                int i19 = i16;
                                                int i20 = i13;
                                                if (p87Var2 != null) {
                                                    ArrayList arrayList2 = p87Var2.d;
                                                    if (!arrayList2.isEmpty()) {
                                                        dda.B(i18).t((u87) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                        return;
                                                    }
                                                }
                                                dda.B(i18).t(u87Var, eVar2, i19 + i20, i20);
                                            }
                                        });
                                        final long j3 = j2;
                                        final boolean z17 = z;
                                        alertDialog$Builder3.h(qf6.M0(2131748267, null), new nd() { // from class: lh
                                            @Override // nd
                                            public final void n(qd qdVar5, int i17) {
                                                SparseArray[] sparseArrayArr2;
                                                ArrayList arrayList2;
                                                int i18;
                                                long j4;
                                                ArrayList arrayList3;
                                                TLRPC.Peer peer;
                                                int i19;
                                                long j5;
                                                ArrayList arrayList4;
                                                boolean z18 = z17;
                                                int i20 = currentAccount;
                                                long e = z18 ? ygc.h(i20).e() : j3;
                                                u87 u87Var3 = u87Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j6 = j;
                                                int i21 = i;
                                                int i22 = i2;
                                                ArrayList arrayList5 = null;
                                                if (u87Var3 != null) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    p87 p87Var2 = p87Var;
                                                    if (p87Var2 != null) {
                                                        ArrayList arrayList7 = p87Var2.d;
                                                        int i23 = 0;
                                                        while (i23 < arrayList7.size()) {
                                                            u87 u87Var4 = (u87) arrayList7.get(i23);
                                                            arrayList6.add(Integer.valueOf(u87Var4.f1()));
                                                            if (encryptedChat2 != null) {
                                                                arrayList4 = arrayList6;
                                                                if (u87Var4.k.random_id == 0 || u87Var4.D == 10) {
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                } else {
                                                                    if (arrayList5 == null) {
                                                                        arrayList5 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList8 = arrayList5;
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                    arrayList8.add(Long.valueOf(u87Var4.k.random_id));
                                                                    arrayList5 = arrayList8;
                                                                }
                                                            } else {
                                                                i19 = i20;
                                                                j5 = e;
                                                                arrayList4 = arrayList6;
                                                            }
                                                            i23++;
                                                            arrayList6 = arrayList4;
                                                            i20 = i19;
                                                            e = j5;
                                                        }
                                                        i18 = i20;
                                                        j4 = e;
                                                    } else {
                                                        i18 = i20;
                                                        j4 = e;
                                                        arrayList6.add(Integer.valueOf(u87Var3.f1()));
                                                        if (encryptedChat2 != null && u87Var3.k.random_id != 0 && u87Var3.D != 10) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(Long.valueOf(u87Var3.k.random_id));
                                                            arrayList3 = arrayList9;
                                                            ah7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = u87Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                        }
                                                    }
                                                    arrayList3 = arrayList5;
                                                    ah7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = u87Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                } else {
                                                    long j7 = e;
                                                    int i24 = 1;
                                                    while (i24 >= 0) {
                                                        ArrayList arrayList10 = new ArrayList();
                                                        int i25 = 0;
                                                        while (true) {
                                                            sparseArrayArr2 = sparseArrayArr;
                                                            if (i25 >= sparseArrayArr2[i24].size()) {
                                                                break;
                                                            }
                                                            arrayList10.add(Integer.valueOf(sparseArrayArr2[i24].keyAt(i25)));
                                                            i25++;
                                                        }
                                                        if (encryptedChat2 != null) {
                                                            ArrayList arrayList11 = new ArrayList();
                                                            for (int i26 = 0; i26 < sparseArrayArr2[i24].size(); i26++) {
                                                                u87 u87Var5 = (u87) sparseArrayArr2[i24].valueAt(i26);
                                                                long j8 = u87Var5.k.random_id;
                                                                if (j8 != 0 && u87Var5.D != 10) {
                                                                    arrayList11.add(Long.valueOf(j8));
                                                                }
                                                            }
                                                            arrayList2 = arrayList11;
                                                        } else {
                                                            arrayList2 = null;
                                                        }
                                                        ah7.s1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                        sparseArrayArr2[i24].clear();
                                                        i24--;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        });
                                        alertDialog$Builder3.j(qf6.M0(2131752562, null), null);
                                        alertDialog$Builder3.c(-2);
                                        alertDialog$Builder3.c(-3);
                                        final byte b = 2;
                                        qdVar4.O = new DialogInterface.OnDismissListener() { // from class: ih
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b2 = b;
                                                jn1 jn1Var2 = jn1Var;
                                                switch (b2) {
                                                    case 0:
                                                        jn1Var2.run();
                                                        break;
                                                    case 1:
                                                        if (jn1Var2 != null) {
                                                            jn1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (jn1Var2 != null) {
                                                            jn1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                    u87Var2 = u87Var;
                                }
                                final jn1 jn1Var2 = jn1Var;
                                final int i17 = currentAccount;
                                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                ah7.s1(i17).n4.h.g(TimeUnit.SECONDS);
                                if (u87Var2 != null) {
                                    z3 = !u87Var2.U2() || Math.abs(currentTime - u87Var2.k.date) > 86400;
                                    if (u87Var2.Q3()) {
                                        TLRPC.Message message2 = u87Var2.k;
                                        z4 = message2.paid_suggested_post_stars;
                                        z2 = message2.paid_suggested_post_ton;
                                    } else {
                                        z4 = false;
                                        z2 = false;
                                    }
                                } else {
                                    int i18 = 0;
                                    z2 = false;
                                    boolean z18 = false;
                                    boolean z19 = false;
                                    while (i18 < 2) {
                                        int i19 = 0;
                                        while (true) {
                                            i3 = i18;
                                            if (i19 < sparseArrayArr[i18].size()) {
                                                u87 u87Var3 = (u87) sparseArrayArr[i3].valueAt(i19);
                                                if (u87Var3.U2()) {
                                                    i4 = i19;
                                                } else {
                                                    i4 = i19;
                                                }
                                                z18 = true;
                                                if (u87Var3.Q3()) {
                                                    TLRPC.Message message3 = u87Var3.k;
                                                    z19 |= message3.paid_suggested_post_stars;
                                                    z2 |= message3.paid_suggested_post_ton;
                                                }
                                                i19 = i4 + 1;
                                                i18 = i3;
                                            }
                                        }
                                        i18 = i3 + 1;
                                    }
                                    z3 = z18;
                                    z4 = z19;
                                }
                                if (p87Var != null) {
                                    ArrayList arrayList2 = p87Var.d;
                                    z6 = z4;
                                    z5 = z3;
                                    int i20 = 0;
                                    while (i20 < arrayList2.size()) {
                                        u87 u87Var4 = (u87) arrayList2.get(i20);
                                        if (u87Var4.Q3()) {
                                            TLRPC.Message message4 = u87Var4.k;
                                            i11 = i20;
                                            z6 |= message4.paid_suggested_post_stars;
                                            z2 |= message4.paid_suggested_post_ton;
                                        } else {
                                            i11 = i20;
                                        }
                                        i20 = i11 + 1;
                                    }
                                } else {
                                    z5 = z3;
                                    z6 = z4;
                                }
                                final boolean[] zArr = new boolean[1];
                                boolean z20 = user != null && ah7.s1(i17).X2;
                                int i21 = user != null ? ah7.s1(i17).W2 : ah7.s1(i17).V2;
                                if (encryptedChat == null && user != null && z20) {
                                    z7 = z20;
                                    if (i21 == Integer.MAX_VALUE) {
                                        z8 = true;
                                        if (chat != null || !chat.megagroup || z15 || z) {
                                            i5 = i17;
                                            if (!z15 || z || oe2.T(chat) || encryptedChat != null) {
                                                qdVar = qdVar3;
                                                i6 = 0;
                                                z9 = false;
                                            } else {
                                                if ((user == null || user.id == ygc.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                    i6 = 0;
                                                    z11 = false;
                                                } else if (u87Var2 != null) {
                                                    i6 = (u87Var2.n4() || !((messageAction = u87Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(u87Var2.O3() || z7 || oe2.N(chat)) || currentTime - u87Var2.k.date > i21)) ? 0 : 1;
                                                    z11 = !u87Var2.O3();
                                                } else {
                                                    int i22 = 1;
                                                    z11 = false;
                                                    int i23 = 0;
                                                    while (i22 >= 0) {
                                                        int i24 = 0;
                                                        while (true) {
                                                            i8 = i22;
                                                            if (i24 < sparseArrayArr[i22].size()) {
                                                                u87 u87Var5 = (u87) sparseArrayArr[i8].valueAt(i24);
                                                                int i25 = i24;
                                                                TLRPC.MessageAction messageAction3 = u87Var5.k.action;
                                                                boolean z21 = z11;
                                                                if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((u87Var5.O3() || z7 || (chat != null && oe2.w(2, chat))) && currentTime - u87Var5.k.date <= i21)) {
                                                                    i23++;
                                                                    if (!z21 && !u87Var5.O3()) {
                                                                        z11 = true;
                                                                        i24 = i25 + 1;
                                                                        i22 = i8;
                                                                    }
                                                                }
                                                                z11 = z21;
                                                                i24 = i25 + 1;
                                                                i22 = i8;
                                                            }
                                                        }
                                                        i22 = i8 - 1;
                                                    }
                                                    i6 = i23;
                                                }
                                                if (i6 <= 0 || !z5 || (user != null && mhc.z(user))) {
                                                    qdVar = qdVar3;
                                                    z9 = z11;
                                                } else {
                                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                    ji2 ji2Var2 = new ji2(1, stbVar, parentActivity);
                                                    ji2Var2.setBackgroundDrawable(wtb.L0(false));
                                                    if (z8) {
                                                        ji2Var = ji2Var2;
                                                        ji2Var.e(qf6.a0("DeleteMessagesOptionAlso", null, 2131751482, mhc.k(user, true)), "", false, false, false);
                                                    } else {
                                                        ji2Var = ji2Var2;
                                                        if (chat == null) {
                                                            str = null;
                                                            i7 = 2131751483;
                                                        } else if (z11 || i6 == size) {
                                                            ji2Var.e(qf6.M0(2131751497, null), "", false, false, false);
                                                        } else {
                                                            i7 = 2131751483;
                                                            str = null;
                                                        }
                                                        ji2Var.e(qf6.M0(i7, str), "", false, false, false);
                                                    }
                                                    ji2 ji2Var3 = ji2Var;
                                                    ji2Var3.setPadding(qf6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, qf6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                                                    frameLayout.addView(ji2Var3, sye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    ji2Var3.setOnClickListener(new le(zArr, (byte) 4));
                                                    alertDialog$Builder2.n(frameLayout);
                                                    qdVar3.H = (byte) 9;
                                                    qdVar = qdVar3;
                                                    z9 = z11;
                                                    z10 = true;
                                                }
                                            }
                                            z10 = false;
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            if (u87Var2 != null) {
                                                TLRPC.MessageAction messageAction4 = u87Var2.k.action;
                                                if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                    if (p87Var != null) {
                                                        arrayList3.addAll(p87Var.d);
                                                    } else {
                                                        arrayList3.add(u87Var2);
                                                    }
                                                }
                                                i9 = (!u87Var2.n4() && u87.B0(u87Var2.k) == j && ((messageAction2 = u87Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && u87Var2.O3() && currentTime - u87Var2.k.date <= i21) ? 1 : 0;
                                            } else {
                                                int i26 = 1;
                                                int i27 = 0;
                                                while (i26 >= 0) {
                                                    int i28 = i27;
                                                    int i29 = 0;
                                                    while (i29 < sparseArrayArr[i26].size()) {
                                                        u87 u87Var6 = (u87) sparseArrayArr[i26].valueAt(i29);
                                                        int i30 = i29;
                                                        if (i26 == 1 && u87Var6.O3()) {
                                                            TLRPC.Message message5 = u87Var6.k;
                                                            i10 = i26;
                                                            if (message5.action == null && currentTime - message5.date <= i21) {
                                                                i28++;
                                                            }
                                                        } else {
                                                            i10 = i26;
                                                        }
                                                        arrayList3.add(u87Var6);
                                                        i29 = i30 + 1;
                                                        i26 = i10;
                                                    }
                                                    i26--;
                                                    i27 = i28;
                                                }
                                                i9 = i27;
                                            }
                                            int i31 = i9;
                                            byte b2 = 0;
                                            ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new mh(b2)).mapToLong(new nh(b2)).distinct().mapToObj(new LongFunction() { // from class: oh
                                                @Override // java.util.function.LongFunction
                                                public final Object apply(long j4) {
                                                    int i32 = i17;
                                                    return j4 > 0 ? ah7.s1(i32).X1(Long.valueOf(j4)) : ah7.s1(i32).M0(Long.valueOf(-j4));
                                                }
                                            }).filter(new mh((byte) 1)).filter(new ph((byte) 0, ygc.h(i17).e())).collect(Collectors.toCollection(new bn1((byte) 0)));
                                            if (!arrayList4.isEmpty()) {
                                                if (channelParticipantArr != null) {
                                                    mg3 mg3Var = new mg3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                    if (jn1Var2 != null) {
                                                        final byte b3 = 0;
                                                        mg3Var.G0 = new DialogInterface.OnDismissListener() { // from class: ih
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b22 = b3;
                                                                jn1 jn1Var22 = jn1Var2;
                                                                switch (b22) {
                                                                    case 0:
                                                                        jn1Var22.run();
                                                                        break;
                                                                    case 1:
                                                                        if (jn1Var22 != null) {
                                                                            jn1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        if (jn1Var22 != null) {
                                                                            jn1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                    }
                                                    mg3Var.show();
                                                    return;
                                                }
                                                final qd[] qdVarArr = {new qd(3, null, parentActivity)};
                                                final int size2 = arrayList4.size();
                                                final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                int[] iArr = new int[size2];
                                                int[] iArr2 = new int[1];
                                                final int i32 = 0;
                                                while (i32 < size2) {
                                                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                                                    tL_channels_getParticipant.channel = ah7.i1(chat);
                                                    tL_channels_getParticipant.participant = ah7.k1((TLObject) arrayList4.get(i32));
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                    ArrayList arrayList5 = arrayList4;
                                                    final int[] iArr3 = iArr2;
                                                    final int[] iArr4 = iArr;
                                                    final jn1 jn1Var3 = jn1Var2;
                                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: qh
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            final int[] iArr5 = iArr3;
                                                            final int[] iArr6 = iArr4;
                                                            final int i33 = i32;
                                                            final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                            final int i34 = size2;
                                                            final qd[] qdVarArr2 = qdVarArr;
                                                            final e eVar2 = eVar;
                                                            final TLRPC.User user2 = user;
                                                            final TLRPC.Chat chat2 = chat;
                                                            final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                            final TLRPC.ChatFull chatFull2 = chatFull;
                                                            final long j4 = j;
                                                            final u87 u87Var7 = u87Var;
                                                            final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                            final p87 p87Var2 = p87Var;
                                                            final int i35 = i;
                                                            final int i36 = i2;
                                                            final Runnable runnable2 = runnable;
                                                            final jn1 jn1Var4 = jn1Var3;
                                                            final stb stbVar2 = stbVar;
                                                            pl.e3(new Runnable() { // from class: xe
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    qd[] qdVarArr3 = qdVarArr2;
                                                                    int[] iArr7 = iArr5;
                                                                    iArr7[0] = iArr7[0] + 1;
                                                                    int[] iArr8 = iArr6;
                                                                    int i37 = i33;
                                                                    iArr8[i37] = 0;
                                                                    TLObject tLObject2 = tLObject;
                                                                    TLRPC.ChannelParticipant[] channelParticipantArr4 = channelParticipantArr3;
                                                                    if (tLObject2 != null) {
                                                                        channelParticipantArr4[i37] = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                                    }
                                                                    if (iArr7[0] == i34) {
                                                                        try {
                                                                            qdVarArr3[0].dismiss();
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                        qdVarArr3[0] = null;
                                                                        rj.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, u87Var7, sparseArrayArr2, p87Var2, i35, i36, channelParticipantArr4, runnable2, jn1Var4, stbVar2);
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    };
                                                    int i33 = i32;
                                                    iArr4[i33] = connectionsManager.sendRequest(tL_channels_getParticipant, requestDelegate);
                                                    jn1Var2 = jn1Var;
                                                    size2 = size2;
                                                    iArr = iArr4;
                                                    iArr2 = iArr3;
                                                    i32 = i33 + 1;
                                                    i17 = i17;
                                                    arrayList4 = arrayList5;
                                                }
                                                pl.f3(new ob7((Object) qdVarArr, (Object) iArr, i17, (Object) jn1Var, (Object) eVar, (byte) 3), 1000L);
                                                return;
                                            }
                                            i5 = i17;
                                            if (i31 <= 0 || !z5) {
                                                z14 = false;
                                            } else {
                                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                ji2 ji2Var4 = new ji2(1, stbVar, parentActivity);
                                                ji2Var4.setBackgroundDrawable(wtb.L0(false));
                                                ji2Var4.e(qf6.M0(2131751483, null), "", false, false, false);
                                                ji2Var4.setPadding(qf6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, qf6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                                                frameLayout2.addView(ji2Var4, sye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                ji2Var4.setOnClickListener(new le(zArr, (byte) 3));
                                                alertDialog$Builder2.n(frameLayout2);
                                                qdVar3.H = (byte) 9;
                                                z14 = true;
                                            }
                                            qdVar = qdVar3;
                                            z10 = z14;
                                            i6 = i31;
                                            z9 = false;
                                        }
                                        qd qdVar5 = qdVar;
                                        int i34 = i6;
                                        final long j4 = j2;
                                        int i35 = size;
                                        boolean z22 = z2;
                                        z12 = z;
                                        final int i36 = i5;
                                        final byte b4 = 1;
                                        nd ndVar = new nd() { // from class: kh
                                            /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                            /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                            /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                            /* JADX WARN: Type inference failed for: r3v13 */
                                            /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                            /* JADX WARN: Type inference failed for: r3v15 */
                                            @Override // nd
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final void n(qd qdVar6, int i37) {
                                                SparseArray[] sparseArrayArr2;
                                                ArrayList arrayList6;
                                                int i38;
                                                long j5;
                                                char c;
                                                ArrayList arrayList7;
                                                ?? r3;
                                                ArrayList arrayList8;
                                                long j6;
                                                int i39;
                                                int size3;
                                                int i40;
                                                long j7;
                                                TLRPC.Peer peer;
                                                long j8;
                                                boolean z23 = z12;
                                                int i41 = i36;
                                                long e = z23 ? ygc.h(i41).e() : j4;
                                                u87 u87Var7 = u87Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j9 = j;
                                                int i42 = i;
                                                boolean[] zArr2 = zArr;
                                                int i43 = i2;
                                                ArrayList arrayList9 = null;
                                                if (u87Var7 != null) {
                                                    ArrayList arrayList10 = new ArrayList();
                                                    ArrayList arrayList11 = new ArrayList();
                                                    p87 p87Var2 = p87Var;
                                                    if (p87Var2 != null) {
                                                        ArrayList arrayList12 = p87Var2.d;
                                                        c = 0;
                                                        int i44 = 0;
                                                        while (i44 < arrayList12.size()) {
                                                            u87 u87Var8 = (u87) arrayList12.get(i44);
                                                            int i45 = i41;
                                                            if (u87.d3(u87Var8.k)) {
                                                                arrayList10.add(u87Var8);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(u87Var8.f1()));
                                                                if (encryptedChat2 != null) {
                                                                    j8 = e;
                                                                    if (u87Var8.k.random_id != 0 && u87Var8.D != 10) {
                                                                        if (arrayList9 == null) {
                                                                            arrayList9 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList13 = arrayList9;
                                                                        arrayList13.add(Long.valueOf(u87Var8.k.random_id));
                                                                        arrayList9 = arrayList13;
                                                                    }
                                                                    i44++;
                                                                    e = j8;
                                                                    i41 = i45;
                                                                }
                                                            }
                                                            j8 = e;
                                                            i44++;
                                                            e = j8;
                                                            i41 = i45;
                                                        }
                                                        i38 = i41;
                                                        j5 = e;
                                                    } else {
                                                        i38 = i41;
                                                        j5 = e;
                                                        c = 0;
                                                        if (u87.d3(u87Var7.k)) {
                                                            arrayList10.add(u87Var7);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(u87Var7.f1()));
                                                            if (encryptedChat2 != null && u87Var7.k.random_id != 0 && u87Var7.D != 10) {
                                                                ArrayList arrayList14 = new ArrayList();
                                                                arrayList14.add(Long.valueOf(u87Var7.k.random_id));
                                                                arrayList7 = arrayList14;
                                                                long j10 = (j9 == 0 && (peer = u87Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                if (arrayList11.isEmpty()) {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                    ah7.s1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
                                                                } else {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                }
                                                                size3 = arrayList8.size();
                                                                i40 = r3;
                                                                while (i40 < size3) {
                                                                    Object obj = arrayList8.get(i40);
                                                                    i40++;
                                                                    u87 u87Var9 = (u87) obj;
                                                                    ah7 s1 = ah7.s1(i38);
                                                                    ArrayList arrayList15 = new ArrayList();
                                                                    arrayList15.add(Integer.valueOf(u87Var9.f1()));
                                                                    if (j6 == 0 || !vh3.y(j6)) {
                                                                        j7 = 0;
                                                                    } else {
                                                                        TLRPC.Chat M02 = s1.M0(Long.valueOf(-j6));
                                                                        j7 = oe2.T(M02) ? M02.id : 0L;
                                                                    }
                                                                    s1.t3(arrayList15, j6);
                                                                    pj7 messagesStorage = s1.getMessagesStorage();
                                                                    int Q0 = u87Var9.Q0();
                                                                    messagesStorage.getClass();
                                                                    bm6 bm6Var = new bm6(i39);
                                                                    ArrayList arrayList16 = new ArrayList(i39);
                                                                    arrayList16.add(Integer.valueOf(Q0));
                                                                    bm6Var.k(j6, arrayList16);
                                                                    messagesStorage.J(new ie7((Object) messagesStorage, (Object) bm6Var, (boolean) r3, (byte) 2));
                                                                    s1.getMessagesStorage().Q0(j6, arrayList15, true, true, u87.d5(u87Var9.k) ? 9 : r3, i42);
                                                                    s1.getMessagesStorage().U1(j6, j7, arrayList15, null);
                                                                    es7 notificationCenter = s1.getNotificationCenter();
                                                                    Long valueOf = Long.valueOf(j7);
                                                                    Integer valueOf2 = Integer.valueOf((int) r3);
                                                                    Object[] objArr = new Object[6];
                                                                    objArr[r3] = arrayList15;
                                                                    objArr[i39] = valueOf;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    objArr[2] = bool;
                                                                    objArr[3] = bool;
                                                                    objArr[4] = bool;
                                                                    objArr[5] = valueOf2;
                                                                    notificationCenter.k(es7.v, objArr);
                                                                    if (!u87.d5(u87Var9.k) || u87Var9.b5()) {
                                                                        TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                        tL_deleteMessage.peer = s1.j1(u87.B0(u87Var9.k));
                                                                        TLRPC.Message message6 = u87Var9.k;
                                                                        tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                        tL_deleteMessage.id = u87Var9.Q0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new nq0(r3));
                                                                    } else {
                                                                        TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                        tL_deleteWelcomeMessage.peer = s1.j1(u87.B0(u87Var9.k));
                                                                        tL_deleteWelcomeMessage.id = u87Var9.Q0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new nq0(r3));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    arrayList7 = arrayList9;
                                                    if (j9 == 0) {
                                                    }
                                                    if (arrayList11.isEmpty()) {
                                                    }
                                                    size3 = arrayList8.size();
                                                    i40 = r3;
                                                    while (i40 < size3) {
                                                    }
                                                } else {
                                                    long j11 = e;
                                                    int i46 = 0;
                                                    int i47 = 1;
                                                    while (i47 >= 0) {
                                                        ArrayList arrayList17 = new ArrayList();
                                                        int i48 = i46;
                                                        while (true) {
                                                            sparseArrayArr2 = sparseArrayArr;
                                                            if (i48 >= sparseArrayArr2[i47].size()) {
                                                                break;
                                                            }
                                                            arrayList17.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                            i48++;
                                                        }
                                                        if (encryptedChat2 != null) {
                                                            arrayList6 = new ArrayList();
                                                            int i49 = i46;
                                                            while (i49 < sparseArrayArr2[i47].size()) {
                                                                u87 u87Var10 = (u87) sparseArrayArr2[i47].valueAt(i49);
                                                                int i50 = i46;
                                                                long j12 = u87Var10.k.random_id;
                                                                if (j12 != 0 && u87Var10.D != 10) {
                                                                    arrayList6.add(Long.valueOf(j12));
                                                                }
                                                                i49++;
                                                                i46 = i50;
                                                            }
                                                        } else {
                                                            arrayList6 = null;
                                                        }
                                                        int i51 = i46;
                                                        ah7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                        sparseArrayArr2[i47].clear();
                                                        i47--;
                                                        i46 = i51;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        };
                                        if (z12) {
                                            qdVar2 = qdVar5;
                                            str2 = null;
                                            if (i35 == 1) {
                                                qdVar2.S = qf6.M0(2131751453, null);
                                            } else {
                                                qdVar2.S = qf6.a0(null, null, 2131751476, qf6.G(i35, "messages", new Object[0]));
                                            }
                                        } else if (i35 == 1) {
                                            str2 = null;
                                            qdVar2 = qdVar5;
                                            qdVar2.S = qf6.M0(2131743475, null);
                                        } else {
                                            qdVar2 = qdVar5;
                                            str2 = null;
                                            qdVar2.S = qf6.a0(null, null, 2131743476, qf6.G(i35, "messages", new Object[0]));
                                        }
                                        if (z12) {
                                            if (chat == null || !z9) {
                                                if (!z10 || z8 || i34 == i35) {
                                                    if (chat == null || !chat.megagroup || z15) {
                                                        if (i35 == 1) {
                                                            qdVar2.U = qf6.M0(2131754078, null);
                                                        } else {
                                                            qdVar2.U = qf6.M0(2131754086, null);
                                                        }
                                                    } else if (i35 == 1) {
                                                        qdVar2.U = qf6.M0((u87Var == null || !u87.d3(u87Var.k)) ? 2131754077 : 2131754078, null);
                                                    } else {
                                                        qdVar2.U = qf6.M0(2131754085, null);
                                                    }
                                                } else if (chat != null) {
                                                    qdVar2.U = qf6.a0("DeleteMessagesTextGroup", null, 2131751478, qf6.G(i34, "messages", new Object[0]));
                                                } else {
                                                    qdVar2.U = pl.U2(qf6.a0("DeleteMessagesText", null, 2131751479, qf6.G(i34, "messages", new Object[0]), mhc.k(user, true)));
                                                }
                                            } else if (z10 && i34 != i35) {
                                                qdVar2.U = qf6.a0(null, null, 2131751477, qf6.G(i34, "messages", new Object[0]));
                                            } else if (i35 == 1) {
                                                qdVar2.U = qf6.M0(2131754078, null);
                                            } else {
                                                qdVar2.U = qf6.M0(2131754086, null);
                                            }
                                        } else if (i35 == 1) {
                                            qdVar2.U = qf6.M0(2131754048, str2);
                                        } else {
                                            qdVar2.U = qf6.M0(2131754049, str2);
                                        }
                                        if (u87Var == null) {
                                            z13 = u87Var.v3() && !u87.m3(u87Var.k);
                                            if (z13) {
                                                long j5 = ((TLRPC.TL_messageMediaGiveaway) u87Var.k.media).until_date * 1000;
                                                str3 = qf6.D0().t0().format(new Date(j5));
                                                z13 = System.currentTimeMillis() < j5;
                                            }
                                            str3 = null;
                                        } else if (i35 == 1) {
                                            boolean z23 = false;
                                            str3 = null;
                                            for (int i37 = 1; i37 >= 0; i37--) {
                                                for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                    u87 u87Var7 = (u87) sparseArrayArr[i37].valueAt(i38);
                                                    boolean z24 = u87Var7.v3() && !u87.m3(u87Var7.k);
                                                    if (z24) {
                                                        long j6 = ((TLRPC.TL_messageMediaGiveaway) u87Var7.k.media).until_date * 1000;
                                                        str3 = qf6.D0().t0().format(new Date(j6));
                                                        z23 = System.currentTimeMillis() < j6;
                                                    } else {
                                                        z23 = z24;
                                                    }
                                                }
                                            }
                                            z13 = z23;
                                        } else {
                                            z13 = false;
                                            str3 = null;
                                        }
                                        TimeUnit timeUnit = TimeUnit.HOURS;
                                        if (z6) {
                                            AlertDialog$Builder alertDialog$Builder4 = alertDialog$Builder2;
                                            r8 = 0;
                                            r8 = 0;
                                            r8 = 0;
                                            if (z22) {
                                                int g = (int) ah7.s1(i36).n4.h.g(timeUnit);
                                                qdVar2.S = qf6.M0(2131743971, null);
                                                qdVar2.U = pl.U2(qf6.a0(null, null, 2131743970, Integer.valueOf(g)));
                                                alertDialog$Builder4.j(qf6.M0(2131743973, null), ndVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else if (!z13 || z12) {
                                                alertDialog$Builder4.j(qf6.M0(z12 ? 2131746035 : 2131751555, null), ndVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else {
                                                qdVar2.S = qf6.M0(2131753464, null);
                                                qdVar2.U = pl.U2(qf6.a0(null, null, 2131753465, str3));
                                                alertDialog$Builder4.h(qf6.M0(2131751555, null), ndVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            }
                                        } else {
                                            int g2 = (int) ah7.s1(i36).n4.h.g(timeUnit);
                                            r8 = 0;
                                            qdVar2.S = qf6.M0(2131743974, null);
                                            qdVar2.U = pl.U2(qf6.a0(null, null, 2131743972, Integer.valueOf(g2)));
                                            AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                            alertDialog$Builder5.j(qf6.M0(2131743973, null), ndVar);
                                            alertDialog$Builder = alertDialog$Builder5;
                                        }
                                        alertDialog$Builder.g(qf6.M0(2131752562, r8), r8);
                                        qdVar2.O = new DialogInterface.OnDismissListener() { // from class: ih
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b22 = b4;
                                                jn1 jn1Var22 = jn1Var;
                                                switch (b22) {
                                                    case 0:
                                                        jn1Var22.run();
                                                        break;
                                                    case 1:
                                                        if (jn1Var22 != null) {
                                                            jn1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (jn1Var22 != null) {
                                                            jn1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        eVar.showDialog(qdVar2);
                                        textView = (TextView) qdVar2.c(-1);
                                        if (textView != null) {
                                            uub.X(textView, wtb.q7, r8);
                                        }
                                        textView2 = (TextView) qdVar2.c(-3);
                                        if (textView2 == null) {
                                            qdVar2.u0.setPadding(pl.M(12.0f), pl.M(0.0f), pl.M(8.0f), pl.M(12.0f));
                                            ((ViewGroup.MarginLayoutParams) qdVar2.u0.getLayoutParams()).topMargin = pl.M(-8.0f);
                                            uub.X(textView2, wtb.q7, null);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    z7 = z20;
                                }
                                z8 = false;
                                if (chat != null) {
                                }
                                i5 = i17;
                                if (z15) {
                                }
                                qdVar = qdVar3;
                                i6 = 0;
                                z9 = false;
                                z10 = false;
                                qd qdVar52 = qdVar;
                                int i342 = i6;
                                final long j42 = j2;
                                int i352 = size;
                                boolean z222 = z2;
                                z12 = z;
                                final int i362 = i5;
                                final byte b42 = 1;
                                nd ndVar2 = new nd() { // from class: kh
                                    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                    /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                    /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                    /* JADX WARN: Type inference failed for: r3v13 */
                                    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                    /* JADX WARN: Type inference failed for: r3v15 */
                                    @Override // nd
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void n(qd qdVar6, int i372) {
                                        SparseArray[] sparseArrayArr2;
                                        ArrayList arrayList6;
                                        int i382;
                                        long j52;
                                        char c;
                                        ArrayList arrayList7;
                                        ?? r3;
                                        ArrayList arrayList8;
                                        long j62;
                                        int i39;
                                        int size3;
                                        int i40;
                                        long j7;
                                        TLRPC.Peer peer;
                                        long j8;
                                        boolean z232 = z12;
                                        int i41 = i362;
                                        long e = z232 ? ygc.h(i41).e() : j42;
                                        u87 u87Var72 = u87Var;
                                        TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                        long j9 = j;
                                        int i42 = i;
                                        boolean[] zArr2 = zArr;
                                        int i43 = i2;
                                        ArrayList arrayList9 = null;
                                        if (u87Var72 != null) {
                                            ArrayList arrayList10 = new ArrayList();
                                            ArrayList arrayList11 = new ArrayList();
                                            p87 p87Var2 = p87Var;
                                            if (p87Var2 != null) {
                                                ArrayList arrayList12 = p87Var2.d;
                                                c = 0;
                                                int i44 = 0;
                                                while (i44 < arrayList12.size()) {
                                                    u87 u87Var8 = (u87) arrayList12.get(i44);
                                                    int i45 = i41;
                                                    if (u87.d3(u87Var8.k)) {
                                                        arrayList10.add(u87Var8);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(u87Var8.f1()));
                                                        if (encryptedChat2 != null) {
                                                            j8 = e;
                                                            if (u87Var8.k.random_id != 0 && u87Var8.D != 10) {
                                                                if (arrayList9 == null) {
                                                                    arrayList9 = new ArrayList();
                                                                }
                                                                ArrayList arrayList13 = arrayList9;
                                                                arrayList13.add(Long.valueOf(u87Var8.k.random_id));
                                                                arrayList9 = arrayList13;
                                                            }
                                                            i44++;
                                                            e = j8;
                                                            i41 = i45;
                                                        }
                                                    }
                                                    j8 = e;
                                                    i44++;
                                                    e = j8;
                                                    i41 = i45;
                                                }
                                                i382 = i41;
                                                j52 = e;
                                            } else {
                                                i382 = i41;
                                                j52 = e;
                                                c = 0;
                                                if (u87.d3(u87Var72.k)) {
                                                    arrayList10.add(u87Var72);
                                                } else {
                                                    arrayList11.add(Integer.valueOf(u87Var72.f1()));
                                                    if (encryptedChat2 != null && u87Var72.k.random_id != 0 && u87Var72.D != 10) {
                                                        ArrayList arrayList14 = new ArrayList();
                                                        arrayList14.add(Long.valueOf(u87Var72.k.random_id));
                                                        arrayList7 = arrayList14;
                                                        long j10 = (j9 == 0 && (peer = u87Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                        if (arrayList11.isEmpty()) {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                            ah7.s1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
                                                        } else {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                        }
                                                        size3 = arrayList8.size();
                                                        i40 = r3;
                                                        while (i40 < size3) {
                                                            Object obj = arrayList8.get(i40);
                                                            i40++;
                                                            u87 u87Var9 = (u87) obj;
                                                            ah7 s1 = ah7.s1(i382);
                                                            ArrayList arrayList15 = new ArrayList();
                                                            arrayList15.add(Integer.valueOf(u87Var9.f1()));
                                                            if (j62 == 0 || !vh3.y(j62)) {
                                                                j7 = 0;
                                                            } else {
                                                                TLRPC.Chat M02 = s1.M0(Long.valueOf(-j62));
                                                                j7 = oe2.T(M02) ? M02.id : 0L;
                                                            }
                                                            s1.t3(arrayList15, j62);
                                                            pj7 messagesStorage = s1.getMessagesStorage();
                                                            int Q0 = u87Var9.Q0();
                                                            messagesStorage.getClass();
                                                            bm6 bm6Var = new bm6(i39);
                                                            ArrayList arrayList16 = new ArrayList(i39);
                                                            arrayList16.add(Integer.valueOf(Q0));
                                                            bm6Var.k(j62, arrayList16);
                                                            messagesStorage.J(new ie7((Object) messagesStorage, (Object) bm6Var, (boolean) r3, (byte) 2));
                                                            s1.getMessagesStorage().Q0(j62, arrayList15, true, true, u87.d5(u87Var9.k) ? 9 : r3, i42);
                                                            s1.getMessagesStorage().U1(j62, j7, arrayList15, null);
                                                            es7 notificationCenter = s1.getNotificationCenter();
                                                            Long valueOf = Long.valueOf(j7);
                                                            Integer valueOf2 = Integer.valueOf((int) r3);
                                                            Object[] objArr = new Object[6];
                                                            objArr[r3] = arrayList15;
                                                            objArr[i39] = valueOf;
                                                            Boolean bool = Boolean.FALSE;
                                                            objArr[2] = bool;
                                                            objArr[3] = bool;
                                                            objArr[4] = bool;
                                                            objArr[5] = valueOf2;
                                                            notificationCenter.k(es7.v, objArr);
                                                            if (!u87.d5(u87Var9.k) || u87Var9.b5()) {
                                                                TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                tL_deleteMessage.peer = s1.j1(u87.B0(u87Var9.k));
                                                                TLRPC.Message message6 = u87Var9.k;
                                                                tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                tL_deleteMessage.id = u87Var9.Q0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new nq0(r3));
                                                            } else {
                                                                TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                tL_deleteWelcomeMessage.peer = s1.j1(u87.B0(u87Var9.k));
                                                                tL_deleteWelcomeMessage.id = u87Var9.Q0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new nq0(r3));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            arrayList7 = arrayList9;
                                            if (j9 == 0) {
                                            }
                                            if (arrayList11.isEmpty()) {
                                            }
                                            size3 = arrayList8.size();
                                            i40 = r3;
                                            while (i40 < size3) {
                                            }
                                        } else {
                                            long j11 = e;
                                            int i46 = 0;
                                            int i47 = 1;
                                            while (i47 >= 0) {
                                                ArrayList arrayList17 = new ArrayList();
                                                int i48 = i46;
                                                while (true) {
                                                    sparseArrayArr2 = sparseArrayArr;
                                                    if (i48 >= sparseArrayArr2[i47].size()) {
                                                        break;
                                                    }
                                                    arrayList17.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                    i48++;
                                                }
                                                if (encryptedChat2 != null) {
                                                    arrayList6 = new ArrayList();
                                                    int i49 = i46;
                                                    while (i49 < sparseArrayArr2[i47].size()) {
                                                        u87 u87Var10 = (u87) sparseArrayArr2[i47].valueAt(i49);
                                                        int i50 = i46;
                                                        long j12 = u87Var10.k.random_id;
                                                        if (j12 != 0 && u87Var10.D != 10) {
                                                            arrayList6.add(Long.valueOf(j12));
                                                        }
                                                        i49++;
                                                        i46 = i50;
                                                    }
                                                } else {
                                                    arrayList6 = null;
                                                }
                                                int i51 = i46;
                                                ah7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                sparseArrayArr2[i47].clear();
                                                i47--;
                                                i46 = i51;
                                            }
                                        }
                                        runnable.run();
                                    }
                                };
                                if (z12) {
                                }
                                if (z12) {
                                }
                                if (u87Var == null) {
                                }
                                TimeUnit timeUnit2 = TimeUnit.HOURS;
                                if (z6) {
                                }
                                alertDialog$Builder.g(qf6.M0(2131752562, r8), r8);
                                qdVar2.O = new DialogInterface.OnDismissListener() { // from class: ih
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b22 = b42;
                                        jn1 jn1Var22 = jn1Var;
                                        switch (b22) {
                                            case 0:
                                                jn1Var22.run();
                                                break;
                                            case 1:
                                                if (jn1Var22 != null) {
                                                    jn1Var22.run();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (jn1Var22 != null) {
                                                    jn1Var22.run();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                eVar.showDialog(qdVar2);
                                textView = (TextView) qdVar2.c(-1);
                                if (textView != null) {
                                }
                                textView2 = (TextView) qdVar2.c(-3);
                                if (textView2 == null) {
                                }
                            }

                            public static qd z(LaunchActivity launchActivity) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                String M0 = qf6.M0(2131748460, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = qf6.M0(2131748461, null);
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(qf6.M0(2131748463, null), new xd(launchActivity, (byte) 2));
                                return qdVar;
                            }
                        }
