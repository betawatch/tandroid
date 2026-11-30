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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class ij {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static hd A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder T2 = gl.T2(sc6.M0(2131747023, null));
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = T2;
        int i = pqb.L5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, pqb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(sc6.M0(2131747019, null), new ne(activity, (byte) 0));
        alertDialog$Builder.g(sc6.M0(2131751729, null), null);
        return hdVar;
    }

    public static hd B(Activity activity, boolean z, TLRPC.User user, lg7 lg7Var, kqb kqbVar) {
        int[] iArr = new int[1];
        String[] strArr = {sc6.M0(2131745337, null), sc6.M0(2131745336, null), sc6.M0(2131745335, null), sc6.M0(2131745334, null)};
        LinearLayout m = ks2.m(activity, 1);
        m.setPadding(0, 0, 0, gl.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(sc6.M0(2131748590, null));
        } else if (user != null) {
            textView.setText(sc6.a0(null, null, 2131748587, cec.k(user, true)));
        } else {
            textView.setText(sc6.M0(2131748588, null));
        }
        nrb.X(textView, pqb.j5, kqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((sc6.a0 ? 5 : 3) | 48);
        m.addView(textView, que.t(-2, -2, (sc6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            r49 r49Var = new r49(activity, kqbVar);
            r49Var.d = (byte) 42;
            r49Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            r49Var.setTag(Integer.valueOf(i));
            a(r49Var, pqb.g7, pqb.E5, kqbVar);
            r49Var.b(strArr[i], iArr[0] == i);
            m.addView(r49Var);
            r49Var.setOnClickListener(new mf(iArr, m));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
        hd hdVar = alertDialog$Builder.a;
        if (z) {
            hdVar.S = sc6.M0(2131748589, null);
        } else {
            int i2 = pqb.L5;
            int f = kqbVar != null ? kqbVar.f(i2) : pqb.w0(null, i2, false);
            hdVar.c0 = new bha(activity, 0);
            hdVar.d0 = f;
            hdVar.e0 = -1;
            if (kqbVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(sc6.M0(2131745179, null), new o(iArr, lg7Var, (byte) 7));
        alertDialog$Builder.h(sc6.M0(2131752562, null), null);
        return hdVar;
    }

    public static nx0 C(final long j, final long j2, final kqb kqbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        nx0 i = km8.i(eVar.getParentActivity(), false, 1, kqbVar);
        i.P = sc6.M0(2131747643, null);
        i.Q = true;
        CharSequence[] charSequenceArr = {sc6.a0("MuteFor", null, 2131748058, sc6.G(1, "Hours", new Object[0])), sc6.a0("MuteFor", null, 2131748058, sc6.G(8, "Hours", new Object[0])), sc6.a0("MuteFor", null, 2131748058, sc6.G(2, "Days", new Object[0])), sc6.M0(2131748059, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: sg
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
                dr7.n(pdc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (e31.a(eVar2)) {
                    e31.z(eVar2, i3, 0, kqbVar).j();
                }
            }
        };
        i.M = charSequenceArr;
        i.L = onClickListener;
        return i;
    }

    public static void D(Context context, kqb kqbVar, gj gjVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = pqb.j5;
        if (kqbVar != null) {
            w0 = kqbVar.f(i);
            w02 = kqbVar.f(pqb.h5);
            kqbVar.f(pqb.Aj);
            kqbVar.f(pqb.Ej);
            kqbVar.f(pqb.E8);
            kqbVar.f(pqb.G8);
            kqbVar.f(pqb.i6);
            w03 = kqbVar.f(pqb.Ji);
            w04 = kqbVar.f(pqb.Fi);
            w05 = kqbVar.f(pqb.Hi);
        } else {
            w0 = pqb.w0(null, i, false);
            w02 = pqb.w0(null, pqb.h5, false);
            pqb.w0(null, pqb.Aj, false);
            pqb.w0(null, pqb.Ej, false);
            pqb.w0(null, pqb.E8, false);
            pqb.w0(null, pqb.G8, false);
            pqb.w0(null, pqb.i6, false);
            w03 = pqb.w0(null, pqb.Ji, false);
            w04 = pqb.w0(null, pqb.Fi, false);
            w05 = pqb.w0(null, pqb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        wbd wbdVar = new wbd(context, kqbVar);
        ((nx0) wbdVar.b).w0 = false;
        int[] iArr = {30, 60, ep7.E1, ep7.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        vi viVar = new vi(context, kqbVar, iArr);
        viVar.setMinValue(0);
        viVar.setMaxValue(20);
        viVar.setTextColor(w0);
        viVar.setValue(0);
        byte b = 1;
        viVar.setFormatter(new og(iArr, b));
        qi qiVar = new qi(context, viVar, b);
        qiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        qiVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131748056, null));
        textView.setTextColor(w0);
        ks2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        qiVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        wb wbVar = new wb(context, (byte) 6);
        linearLayout.addView(viVar, que.l(1.0f, 0, ep7.s4));
        viVar.setOnValueChangedListener(new ag((byte) 18));
        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar.setGravity(17);
        wbVar.setTextColor(w03);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        int M = gl.M(8.0f);
        wbVar.setBackgroundDrawable(pqb.i0(M, M, M, M, i2, i3, i3));
        wbVar.setText(sc6.M0(2131753851, null));
        qiVar.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 16));
        wbVar.setOnClickListener(new bg((Object) iArr, (Object) viVar, (Object) gjVar, (Object) wbdVar, (byte) 2));
        nx0 nx0Var = (nx0) wbdVar.b;
        nx0Var.O = qiVar;
        nx0Var.show();
        nx0Var.s0(w02);
        nx0Var.K(w02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        HashMap hashMap = new HashMap();
        int i = pqb.L5;
        hashMap.put("info1", Integer.valueOf(pqb.w0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(pqb.w0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, pqb.w0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        hdVar.X = true;
        alertDialog$Builder.j(sc6.M0(2131751998, null), null);
        hdVar.U = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static hd F(Activity activity, long j, final long j2, int i, final Runnable runnable, kqb kqbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = ce7.s1(pdc.t0).X3;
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
            charSequenceArr = new String[]{sc6.M0(2131747599, null), sc6.M0(2131747601, null), sc6.M0(2131747600, null), sc6.M0(2131747602, null), sc6.M0(2131747598, null)};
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
                charSequenceArr2[0] = sc6.M0(2131747601, null);
                charSequenceArr2[1] = sc6.M0(2131747600, null);
                charSequenceArr2[c] = sc6.M0(2131747602, null);
                charSequenceArr2[3] = sc6.M0(2131747598, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = sc6.M0(2131747601, null);
            charSequenceArr22[1] = sc6.M0(2131747600, null);
            charSequenceArr22[c] = sc6.M0(2131747602, null);
            charSequenceArr22[3] = sc6.M0(2131747598, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = ks2.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, kqbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            r49 r49Var = new r49(activity, kqbVar);
            r49Var.setPadding(gl.M(4.0f), i7, gl.M(4.0f), i7);
            r49Var.setTag(Integer.valueOf(i8));
            a(r49Var, pqb.g7, pqb.E5, kqbVar);
            r49Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            m.addView(r49Var);
            r49Var.setOnClickListener(new View.OnClickListener() { // from class: xf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ce7.s1(pdc.t0).X3.edit();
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
                        dr7.n(pdc.t0).f(j4, j2);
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
                        dr7.n(pdc.t0).g(i13);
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
        String M0 = sc6.M0(2131747625, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(sc6.M0(2131752562, null), null);
        return hdVar;
    }

    public static void G(int i, long j, g63 g63Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            mg mgVar = new mg(i, j, g63Var, context, photo);
            nx0 nx0Var = new nx0(1, (kqb) g63Var, context, true);
            nx0Var.J();
            nx0Var.P = sc6.M0(2131745931, null);
            nx0Var.Q = true;
            CharSequence[] charSequenceArr = {sc6.M0(2131745940, null), sc6.M0(2131745946, null), sc6.M0(2131745939, null), sc6.M0(2131745948, null), sc6.M0(2131745945, null), sc6.M0(2131745943, null), sc6.M0(2131745942, null), sc6.M0(2131745944, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            ng ngVar = new ng(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, g63Var, mgVar, (byte) 0);
            nx0Var.M = charSequenceArr;
            nx0Var.N = iArr;
            nx0Var.L = ngVar;
            nx0Var.show();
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
    /* JADX WARN: Type inference failed for: r8v6, types: [va7] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static wbd H(final Context context, final long j, long j2, int i, boolean z, final gj gjVar, Runnable runnable, fj fjVar, kqb kqbVar) {
        ?? r22;
        zh zhVar;
        Context context2;
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        boolean[] zArr;
        cs7 cs7Var;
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
        zh zhVar2;
        String[] strArr2;
        int[] iArr2;
        r7 r7Var2;
        TextView textView2;
        TextView textView3;
        ?? r8;
        nx0 nx0Var;
        final r7 r7Var3;
        int i5;
        m49 m49Var;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = pdc.h(pdc.t0).e();
        final wbd wbdVar = new wbd(context, kqbVar);
        ((nx0) wbdVar.b).w0 = false;
        cs7 cs7Var2 = new cs7(context, kqbVar);
        int i6 = fjVar.a;
        int i7 = fjVar.c;
        int i8 = fjVar.b;
        cs7Var2.setTextColor(i6);
        cs7Var2.setTextOffset(gl.M(10.0f));
        cs7Var2.setItemCount(5);
        final ci ciVar = new ci(context, kqbVar);
        ciVar.setWrapSelectorWheel(true);
        ciVar.setAllItemsCount(24);
        ciVar.setItemCount(5);
        ciVar.setTextColor(i6);
        ciVar.setTextOffset(-gl.M(10.0f));
        final di diVar = new di(context, kqbVar);
        diVar.setWrapSelectorWheel(true);
        diVar.setAllItemsCount(60);
        diVar.setItemCount(5);
        diVar.setTextColor(i6);
        diVar.setTextOffset(-gl.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        zh zhVar3 = new zh(context, cs7Var2, ciVar, diVar, (byte) 1);
        zhVar3.setClipToPadding(false);
        zhVar3.setClipChildren(false);
        zhVar3.setOrientation(1);
        frameLayout2.addView(zhVar3, que.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        zhVar3.addView(frameLayout4, que.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView4.setText(sc6.M0(2131745234, null));
        } else {
            r22 = 0;
            textView4.setText(sc6.M0(2131745579, null));
        }
        textView4.setTextColor(i6);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(gl.o());
        frameLayout4.addView(textView4, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new p8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[r22] = true;
        if (!fg3.D(j) || j == e || (X1 = ce7.s1(pdc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            zhVar = zhVar3;
            context2 = context;
            viewGroup = frameLayout4;
            frameLayout = frameLayout3;
            zArr = zArr4;
            cs7Var = cs7Var2;
            j3 = e;
            i2 = -1;
            r7Var = null;
        } else {
            String k = cec.k(X1, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            frameLayout = frameLayout3;
            zArr = zArr4;
            zhVar = zhVar3;
            cs7Var = cs7Var2;
            j3 = e;
            i2 = -1;
            r7 r7Var4 = new r7(context, null, 0, fjVar.a, false, kqbVar);
            context2 = context;
            r7Var4.setLongClickEnabled(z2);
            r7Var4.setSubMenuOpenSide(2);
            r7Var4.setIcon(R.drawable.ic_ab_other);
            r7Var4.setBackground(pqb.f0(i7, 1, -1));
            viewGroup = frameLayout4;
            viewGroup.addView(r7Var4, que.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var4.g(1, sc6.a0(null, null, 2131745570, str));
            r7Var4.setContentDescription(sc6.M0(2131754834, null));
            r7Var = r7Var4;
        }
        byte b = 13;
        if (r7Var != null) {
            r7Var.setOnClickListener(new t(r7Var, fjVar, b));
            zArr2 = zArr;
            r7Var.setDelegate(new he((Object) gjVar, (Object) zArr2, (Object) wbdVar, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        m49 m49Var2 = new m49(context2);
        final j49 j49Var = new j49(R.raw.notify_toggle, gl.M(24.0f), gl.M(24.0f), true, null);
        j49Var.E(true);
        j49Var.h = true;
        j49Var.start();
        j49Var.H(40);
        j49Var.K(40);
        m49Var2.setScaleType(ImageView.ScaleType.CENTER);
        m49Var2.setAnimation(j49Var);
        m49Var2.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
        m49Var2.setBackground(pqb.f0(i7, 1, i2));
        viewGroup.addView(m49Var2, que.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        zh zhVar4 = zhVar;
        zhVar4.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final wb wbVar = new wb(context2, (byte) 1);
        linearLayout.addView(cs7Var, que.l(0.5f, 0, ep7.s4));
        cs7Var.setMinValue(0);
        cs7Var.setMaxValue(365);
        cs7Var.setWrapSelectorWheel(false);
        cs7Var.setFormatter(new e((byte) 18));
        final cs7 cs7Var3 = cs7Var;
        final long j4 = j3;
        as7 as7Var = new as7() { // from class: we
            @Override // as7
            public final void i(cs7 cs7Var4, int i9) {
                ij.g(wb.this, null, 0L, 0L, j4 == j ? 1 : 0, cs7Var3, ciVar, diVar);
            }
        };
        cs7Var3.setOnValueChangedListener(as7Var);
        ciVar.setMinValue(0);
        ciVar.setMaxValue(23);
        linearLayout.addView(ciVar, que.l(0.2f, 0, ep7.s4));
        ciVar.setFormatter(new e((byte) 20));
        ciVar.setOnValueChangedListener(as7Var);
        diVar.setMinValue(0);
        diVar.setMaxValue(59);
        diVar.setValue(0);
        diVar.setFormatter(new e((byte) 21));
        linearLayout.addView(diVar, que.l(0.3f, 0, ep7.s4));
        diVar.setOnValueChangedListener(as7Var);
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
                diVar.setValue(calendar2.get(12));
                ciVar.setValue(calendar2.get(11));
                cs7Var3 = cs7Var3;
                cs7Var3.setValue(timeInMillis);
            } else {
                cs7Var3 = cs7Var3;
            }
        }
        final boolean[] zArr5 = {true};
        g(wbVar, null, 0L, 0L, j4 == j ? 1 : 0, cs7Var3, ciVar, diVar);
        if (ConnectionsManager.getInstance(pdc.t0).isTestBackend()) {
            iArr = new int[]{0, 60, ep7.W4, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{sc6.M0(2131748246, null), "Every minute", "Every 5 minutes", sc6.M0(2131748248, null), sc6.M0(2131748245, null), sc6.M0(2131748249, null), sc6.M0(2131748247, null), sc6.M0(2131748251, null), sc6.M0(2131748250, null), sc6.M0(2131748244, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{sc6.M0(2131748246, null), sc6.M0(2131748248, null), sc6.M0(2131748245, null), sc6.M0(2131748249, null), sc6.M0(2131748247, null), sc6.M0(2131748251, null), sc6.M0(2131748250, null), sc6.M0(2131748244, null)};
        }
        if (z) {
            calendar = calendar2;
            zArr3 = zArr2;
            i3 = i8;
            i4 = 0;
            zhVar2 = zhVar4;
            strArr2 = strArr;
            iArr2 = iArr;
            r7Var2 = r7Var;
            textView2 = textView;
            textView3 = textView2;
            r8 = textView3;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            int v = pqb.v(i8, pqb.p1(0.075f, i6));
            String[] strArr3 = strArr;
            int p1 = pqb.p1(0.1f, i6);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i6);
            i4 = 0;
            textView3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
            int M = gl.M(14.0f);
            int v2 = pqb.v(v, p1);
            textView3.setBackground(pqb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i3 = i8;
            strArr2 = strArr3;
            va7 va7Var = new va7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            va7Var.run();
            frameLayout5.addView(textView3, que.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ?? r2 = zhVar4;
            r2.addView(frameLayout5, que.o(-1, -2));
            r7Var2 = r7Var;
            r8 = va7Var;
            textView2 = frameLayout5;
            zhVar2 = r2;
        }
        wbVar.setPadding(gl.M(34.0f), i4, gl.M(34.0f), i4);
        wbVar.setGravity(17);
        wbVar.setTextColor(fjVar.g);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        int i9 = fjVar.h;
        float[] fArr = new float[1];
        fArr[i4] = 24.0f;
        wbVar.setBackground(gqb.e(i9, fArr));
        zhVar2.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 16));
        int i10 = i3;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        wbVar.setOnClickListener(new View.OnClickListener() { // from class: sf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr5[0] = false;
                int i11 = j4 == j ? 1 : 0;
                cs7 cs7Var4 = cs7Var3;
                ci ciVar2 = ciVar;
                di diVar2 = diVar;
                boolean g = ij.g(null, null, 0L, 0L, i11, cs7Var4, ciVar2, diVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, cs7Var4.getValue());
                calendar4.set(11, ciVar2.getValue());
                calendar4.set(12, diVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                gjVar.y((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr6[0]);
                ((nx0) wbdVar.b).y0.run();
            }
        });
        nx0 nx0Var2 = (nx0) wbdVar.b;
        nx0Var2.O = frameLayout2;
        nx0Var2.show();
        nx0Var2.setOnDismissListener(new vf(runnable, zArr5));
        nx0Var2.s0(i10);
        nx0Var2.K(i10);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            r7Var3 = r7Var2;
            i5 = 1;
            m49Var = m49Var2;
            nx0Var = nx0Var2;
            textView3.setOnClickListener(new xg(frameLayout, kqbVar, nx0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (va7) r8));
        } else {
            nx0Var = nx0Var2;
            r7Var3 = r7Var2;
            i5 = 1;
            m49Var = m49Var2;
        }
        final jh5[] jh5VarArr = new jh5[i5];
        final nx0 nx0Var3 = nx0Var;
        final boolean[] zArr7 = zArr3;
        m49Var.setOnClickListener(new View.OnClickListener() { // from class: vd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr8 = zArr7;
                byte b2 = 0;
                boolean z3 = zArr8[0];
                zArr8[0] = !z3;
                j49 j49Var2 = j49Var;
                int i11 = j49Var2.b0;
                if (z3) {
                    if (i11 < 40) {
                        j49Var2.H(40);
                    }
                    j49Var2.K(80);
                    j49Var2.start();
                } else {
                    if (i11 >= 40) {
                        j49Var2.H(0);
                    }
                    j49Var2.K(40);
                    j49Var2.start();
                }
                jh5[] jh5VarArr2 = jh5VarArr;
                jh5 jh5Var = jh5VarArr2[0];
                if (jh5Var != null) {
                    jh5Var.f(true);
                    jh5VarArr2[0] = null;
                }
                ce7 s1 = ce7.s1(pdc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = ce7.s1(pdc.t0).M0(Long.valueOf(-j6));
                jh5 jh5Var2 = new jh5(context, 3);
                jh5VarArr2[0] = jh5Var2;
                jh5Var2.s();
                jh5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                jh5Var2.r(20.0f);
                jh5Var2.t(gl.M(12.0f), gl.M(4.0f), pqb.p1(0.25f, -16777216));
                if (fd2.V(M02)) {
                    M0 = sc6.M0(zArr8[0] ? 2131745574 : 2131745578, null);
                } else if (M02 != null || X12 == null) {
                    M0 = sc6.M0(zArr8[0] ? 2131745572 : 2131745576, null);
                } else if (j6 == j4) {
                    M0 = sc6.M0(zArr8[0] ? 2131745571 : 2131745575, null);
                } else {
                    M0 = sc6.a0(null, null, zArr8[0] ? 2131745573 : 2131745577, cec.l(X12));
                }
                jh5Var2.u(M0);
                jh5Var2.d = 5000L;
                jh5Var2.o(1.0f, -((r7Var3 != null ? 42 : -8) + 20));
                jh5Var2.r0 = new tg(jh5Var2, b2);
                nx0 nx0Var4 = nx0Var3;
                nx0Var4.b.setClipToPadding(false);
                nx0Var4.b.setClipChildren(false);
                nx0Var4.b.addView(jh5Var2, que.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                jh5Var2.w();
            }
        });
        return wbdVar;
    }

    public static void I(Context context, long j, gj gjVar) {
        H(context, j, -1L, 0, false, gjVar, null, new fj(null), null);
    }

    public static void J(Context context, long j, gj gjVar, kqb kqbVar) {
        H(context, j, -1L, 0, false, gjVar, null, new fj(kqbVar), kqbVar);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, kqb kqbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        if (str == null) {
            str = sc6.M0(R.string.AppName, null);
        }
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(str3, new sd(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static hd M(Context context, kqb kqbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = charSequence;
        alertDialog$Builder.j(str2, new sd(runnable, (byte) 4));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        return hdVar;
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, kqb kqbVar, pg7 pg7Var) {
        Activity X = gl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        hd[] hdVarArr = new hd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        hj hjVar = new hj(context);
        hjVar.setTextSize(1, 16.0f);
        int i2 = pqb.j5;
        nrb.X(hjVar, i2, kqbVar);
        nrb.D(hjVar, pqb.Oi, kqbVar);
        hjVar.setHint(str3);
        hjVar.setFocusable(true);
        hjVar.setInputType(147457);
        hjVar.setImeOptions(6);
        hjVar.setMaxLines(10);
        hjVar.setPadding(gl.M(16.0f), gl.M(11.0f), gl.M(16.0f), gl.M(11.0f));
        hjVar.setCursorWidth(1.5f);
        hjVar.A(pqb.q6, kqbVar);
        if (str4 != null) {
            hjVar.setText(str4);
        }
        hjVar.setOnEditorActionListener(new ze(hjVar, i, pg7Var, hdVarArr, currentFocus, (byte) 0));
        hjVar.addTextChangedListener(new fi(i, hjVar));
        ShapeDrawable b0 = pqb.b0(gl.M(22.0f), pqb.p1(0.06f, pqb.v0(i2, kqbVar)));
        jrb K = nrb.K(0.06f, i2);
        hjVar.setBackground(b0);
        nrb.j(hjVar, b0, K, null, kqbVar);
        LinearLayout j = ck9.j(context, 1);
        j.addView(hjVar, que.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new af(hjVar, i, pg7Var, b));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new e((byte) 19));
        hdVarArr[0] = hdVar;
        if (eVar != null) {
            gl.V2(X, eVar.getClassGuid());
        }
        hd hdVar2 = hdVarArr[0];
        hdVar2.k0 = false;
        hdVar2.setOnDismissListener(new bf(hjVar, eVar, X, b));
        hdVarArr[0].setOnShowListener(new cf(hjVar, b));
        hdVarArr[0].show();
        hjVar.setSelection(hjVar.getText().length());
    }

    public static void P(Context context, e eVar, kqb kqbVar, pg7 pg7Var) {
        O(context, eVar, sc6.M0(2131744448, null), sc6.M0(2131744455, null), sc6.M0(2131744429, null), null, 12, sc6.M0(2131751710, null), kqbVar, pg7Var);
    }

    public static wbd Q(Context context, long j, final gj gjVar, kqb kqbVar, int i) {
        int i2;
        int i3;
        int w0 = pqb.w0(null, pqb.j5, false);
        int w02 = pqb.w0(null, pqb.h5, false);
        pqb.w0(null, pqb.Aj, false);
        pqb.w0(null, pqb.Ej, false);
        pqb.w0(null, pqb.E8, false);
        pqb.w0(null, pqb.G8, false);
        int i4 = pqb.i6;
        pqb.w0(null, i4, false);
        int w03 = pqb.w0(null, pqb.Ji, false);
        int w04 = pqb.w0(null, pqb.Fi, false);
        pqb.w0(null, pqb.Hi, false);
        if (context == null) {
            return null;
        }
        final wbd wbdVar = new wbd(context, kqbVar);
        ((nx0) wbdVar.b).w0 = false;
        final cs7 cs7Var = new cs7(context, kqbVar);
        cs7Var.setTextColor(w0);
        cs7Var.setTextOffset(gl.M(10.0f));
        cs7Var.setItemCount(5);
        final aj ajVar = new aj(context, kqbVar);
        ajVar.setWrapSelectorWheel(true);
        ajVar.setAllItemsCount(24);
        ajVar.setItemCount(5);
        ajVar.setTextColor(w0);
        ajVar.setTextOffset(-gl.M(10.0f));
        final bj bjVar = new bj(context, kqbVar);
        bjVar.setWrapSelectorWheel(true);
        bjVar.setAllItemsCount(60);
        bjVar.setItemCount(5);
        bjVar.setTextColor(w0);
        bjVar.setTextOffset(-gl.M(34.0f));
        zh zhVar = new zh(context, cs7Var, ajVar, bjVar, (byte) 7);
        zhVar.setOrientation(1);
        LinearLayout j2 = ck9.j(context, 1);
        zhVar.addView(j2, que.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(i == 1 ? 2131744019 : 2131746814, null));
        textView.setTextColor(w0);
        ks2.t(textView, 1, 20.0f);
        j2.addView(textView, que.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new p8((byte) 2));
        TextView textView2 = new TextView(context);
        nrb.X(textView2, pqb.z6, kqbVar);
        ks2.r(14.0f, 1, 2131746813, textView2, null);
        j2.addView(textView2, que.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new p8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        zhVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        xs2 xs2Var = ce7.s1(pdc.t0).l4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = xs2Var.g(timeUnit) << 1;
        final long g2 = ce7.s1(pdc.t0).l4.j.g(timeUnit) - 86400;
        final wb wbVar = new wb(context, (byte) 8);
        linearLayout.addView(cs7Var, que.l(0.5f, 0, ep7.s4));
        cs7Var.setMinValue(0);
        cs7Var.setMaxValue(365);
        cs7Var.setWrapSelectorWheel(false);
        cs7Var.setFormatter(new xd(i5, (byte) 1));
        final int i6 = i == 1 ? 5 : 3;
        as7 as7Var = new as7() { // from class: tf
            @Override // as7
            public final void i(cs7 cs7Var2, int i7) {
                ij.g(wb.this, null, g, g2, i6, cs7Var, ajVar, bjVar);
            }
        };
        cs7Var.setOnValueChangedListener(as7Var);
        ajVar.setMinValue(0);
        ajVar.setMaxValue(23);
        linearLayout.addView(ajVar, que.l(0.2f, 0, ep7.s4));
        ajVar.setFormatter(new e((byte) 23));
        ajVar.setOnValueChangedListener(as7Var);
        bjVar.setMinValue(0);
        bjVar.setMaxValue(59);
        bjVar.setValue(0);
        bjVar.setFormatter(new e((byte) 24));
        linearLayout.addView(bjVar, que.l(0.3f, 0, ep7.s4));
        bjVar.setOnValueChangedListener(as7Var);
        if (j <= 0 || j == 2147483646) {
            i2 = w02;
            i3 = i4;
        } else {
            long j3 = 1000 * j;
            i2 = w02;
            i3 = i4;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                bjVar.setValue(calendar.get(12));
                ajVar.setValue(calendar.get(11));
                cs7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(wbVar, null, g, g2, i6, cs7Var, ajVar, bjVar);
        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar.setGravity(17);
        wbVar.setTextColor(w03);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        wbVar.setBackground(gqb.e(w04, 8.0f));
        zhVar.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 4));
        final int i7 = i6;
        wbVar.setOnClickListener(new View.OnClickListener() { // from class: uf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i7;
                cs7 cs7Var2 = cs7Var;
                aj ajVar2 = ajVar;
                bj bjVar2 = bjVar;
                boolean g3 = ij.g(null, null, j4, j5, b, cs7Var2, ajVar2, bjVar2);
                long epochMilli = LocalDate.now().plusDays(cs7Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, ajVar2.getValue());
                calendar2.set(12, bjVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                gjVar.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((nx0) wbdVar.b).y0.run();
            }
        });
        g1f.b(wbVar, 0.02f, 1.2f);
        wb wbVar2 = new wb(context, (byte) 9);
        wbVar2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar2.setGravity(17);
        wbVar2.setText(sc6.M0(i == 1 ? 2131748217 : 2131746811, null));
        wbVar2.setTextColor(w04);
        wbVar2.setTextSize(1, 14.0f);
        int M = gl.M(8.0f);
        int i8 = pqb.d6;
        int w05 = pqb.w0(null, i8, false);
        int w06 = pqb.w0(null, i3, false);
        hf0 i0 = pqb.i0(M, M, M, M, w05, w06, w06);
        jrb M2 = nrb.M(i8);
        jrb M3 = nrb.M(i3);
        wbVar2.setBackground(i0);
        nrb.j(wbVar2, i0, M2, M3, null);
        zhVar.addView(wbVar2, que.t(-1, 48, 83, 16, 0, 16, 16));
        wbVar2.setOnClickListener(new c0(zArr, gjVar, wbdVar, (byte) 3));
        g1f.b(wbVar2, 0.02f, 1.2f);
        nx0 nx0Var = (nx0) wbdVar.b;
        nx0Var.O = zhVar;
        nx0Var.show();
        nx0Var.setOnDismissListener(new h5(zArr));
        nx0Var.s0(i2);
        nx0Var.K(i2);
        return wbdVar;
    }

    public static hd R(e eVar, kqb kqbVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        s76 s76Var = new s76(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(sc6.M0(2131753970, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new ui(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        s76Var.setText(spannableString);
        s76Var.setTextSize(1, 16.0f);
        nrb.G(s76Var, pqb.k5, kqbVar);
        nrb.C(s76Var, pqb.l5, kqbVar);
        s76Var.setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
        s76Var.setMovementMethod(new cl(b));
        nrb.X(s76Var, pqb.j5, kqbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, eVar.getParentActivity());
        alertDialog$Builder.n(s76Var);
        String M0 = sc6.M0(2131753971, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(sc6.M0(2131753969, null), new h6(eVar, (byte) 3));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        return hdVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, kqb kqbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        alertDialog$Builder.a.S = sc6.M0(2131748333, null);
        cs7 cs7Var = new cs7(context, null);
        cs7Var.setMinValue(0);
        cs7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            cs7Var.setValue(i);
        } else if (i == 30) {
            cs7Var.setValue(16);
        } else if (i == 60) {
            cs7Var.setValue(17);
        } else if (i == 3600) {
            cs7Var.setValue(18);
        } else if (i == 86400) {
            cs7Var.setValue(19);
        } else if (i == 604800) {
            cs7Var.setValue(20);
        } else if (i == 0) {
            cs7Var.setValue(0);
        }
        cs7Var.setFormatter(new ag((byte) 8));
        alertDialog$Builder.n(cs7Var);
        alertDialog$Builder.g(sc6.M0(2131751311, null), new o(encryptedChat, cs7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, oqb oqbVar, nqb nqbVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        hj hjVar = new hj(parentActivity);
        String str2 = null;
        hjVar.setBackground(null);
        nrb.F(hjVar, pqb.u5, pqb.v5, pqb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = sc6.M0(2131748004, null);
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(sc6.M0(2131751710, null), new eu9((byte) 16));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(gl.T2(sc6.M0(2131751071, null)));
        } else {
            textView.setText(sc6.M0(2131751072, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(gl.M(23.0f), gl.M(12.0f), gl.M(23.0f), gl.M(6.0f));
        int i3 = pqb.j5;
        nrb.X(textView, i3, null);
        linearLayout.addView(textView, que.o(-1, -2));
        hjVar.setTextSize(1, 16.0f);
        nrb.X(hjVar, i3, null);
        hjVar.setMaxLines(1);
        hjVar.setLines(1);
        hjVar.setInputType(16385);
        hjVar.setGravity(51);
        hjVar.setSingleLine(true);
        hjVar.setImeOptions(6);
        hjVar.A(pqb.G6, null);
        hjVar.setCursorSize(gl.M(20.0f));
        hjVar.setCursorWidth(1.5f);
        hjVar.setPadding(0, gl.M(4.0f), 0, 0);
        linearLayout.addView(hjVar, que.t(-1, 36, 51, 24, 6, 24, 0));
        hjVar.setOnEditorActionListener(new lh((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        b00.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        b00.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        b00.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        b00.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        b00.r(16711680, hashMap, "Red", 16711807, "Rose");
        b00.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        b00.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        b00.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        b00.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        b00.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        b00.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        b00.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        b00.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        b00.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        b00.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        b00.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        b00.r(65280, hashMap, "Green", 43115, "Jade");
        b00.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        b00.r(776785, hashMap, "Malachite", 10026904, "Mint");
        b00.r(11394989, hashMap, "Moss", 3234721, "Azure");
        b00.r(ep7.d4, hashMap, "Blue", 18347, "Cobalt");
        b00.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        b00.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        b00.r(128, hashMap, "Navy", 3101086, "Sapphire");
        b00.r(7788522, hashMap, "Sky", 32896, "Teal");
        b00.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        b00.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        b00.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        b00.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        b00.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        b00.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        b00.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        b00.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        b00.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        b00.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        b00.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        b00.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        b00.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        b00.r(15653316, hashMap, "Almond", 16776656, "Cream");
        b00.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        b00.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        b00.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        b00.r(16777215, hashMap, "White", 8421504, "Gray");
        b00.r(0, hashMap, "Black", 15266260, "Chrome");
        b00.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        b00.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        b00.r(2499381, hashMap, "Steel", 5220413, "Apple");
        b00.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        b00.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        nqb i4 = nqbVar == null ? pqb.B0().i(false) : nqbVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = gl.q(pqb.r0())[0];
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
            str = uv6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        hjVar.setText(str);
        hjVar.setSelection(hjVar.length());
        cf cfVar = new cf(hjVar, b);
        hd hdVar = alertDialog$Builder.a;
        hdVar.setOnShowListener(cfVar);
        eVar.showDialog(hdVar);
        hjVar.requestFocus();
        hdVar.c(-1).setOnClickListener(new mh(eVar, hjVar, nqbVar, oqbVar, hdVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, gfc gfcVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int w0 = pqb.w0(null, pqb.j5, false);
        int w02 = pqb.w0(null, pqb.h5, false);
        pqb.w0(null, pqb.Aj, false);
        pqb.w0(null, pqb.Ej, false);
        pqb.w0(null, pqb.E8, false);
        pqb.w0(null, pqb.G8, false);
        pqb.w0(null, pqb.i6, false);
        pqb.w0(null, pqb.Ji, false);
        pqb.w0(null, pqb.Fi, false);
        pqb.w0(null, pqb.Hi, false);
        final byte b2 = 1;
        nx0 i4 = km8.i(activity, false, 1, null);
        i4.w0 = false;
        yh yhVar = new yh(activity, null);
        zh zhVar = new zh(activity, yhVar);
        zhVar.setOrientation(0);
        zhVar.setWeightSum(1.0f);
        yhVar.setAllItemsCount(24);
        yhVar.setItemCount(5);
        yhVar.setTextColor(w0);
        yhVar.setGravity(5);
        yhVar.setTextOffset(-gl.M(12.0f));
        ai aiVar = new ai(activity, null);
        aiVar.setWrapSelectorWheel(true);
        aiVar.setAllItemsCount(60);
        aiVar.setItemCount(5);
        aiVar.setTextColor(w0);
        aiVar.setGravity(3);
        aiVar.setTextOffset(gl.M(12.0f));
        final ig igVar = new ig(i2, i3, yhVar, aiVar, i, zhVar);
        zhVar.addView(yhVar, que.l(0.5f, 0, ep7.s4));
        yhVar.setFormatter(new ag((byte) 9));
        yhVar.setOnValueChangedListener(new as7() { // from class: jg
            @Override // as7
            public final void i(cs7 cs7Var, int i5) {
                byte b3 = b;
                ig igVar2 = igVar;
                switch (b3) {
                    case 0:
                        igVar2.a(Boolean.TRUE);
                        break;
                    default:
                        igVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        zhVar.addView(aiVar, que.l(0.5f, 0, ep7.s4));
        aiVar.setFormatter(new ag((byte) 10));
        aiVar.setOnValueChangedListener(new as7() { // from class: jg
            @Override // as7
            public final void i(cs7 cs7Var, int i5) {
                byte b3 = b2;
                ig igVar2 = igVar;
                switch (b3) {
                    case 0:
                        igVar2.a(Boolean.TRUE);
                        break;
                    default:
                        igVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        igVar.a(Boolean.FALSE);
        bi biVar = new bi(activity, yhVar, aiVar);
        biVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 8));
        biVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
        biVar.addView(zhVar, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        d51 d51Var = new d51(null, activity, true);
        d51Var.setRoundRadius(24);
        d51Var.i(sc6.M0(2131745392, null), false, true);
        d51Var.setOnClickListener(new g5(r1, b2));
        biVar.addView(d51Var, que.t(-1, 48, 0, 16, 12, 16, 12));
        i4.O = biVar;
        i4.show();
        i4.setOnDismissListener(new bf(gfcVar, yhVar, aiVar, b2));
        i4.s0(w02);
        i4.K(w02);
        nx0[] nx0VarArr = {i4};
    }

    public static hd V(Activity activity, final long j, final long j2, String str, final Runnable runnable, kqb kqbVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = ce7.s1(pdc.t0).X3;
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
            strArr = new String[]{sc6.M0(2131743260, null), sc6.M0(2131745086, null), sc6.M0(2131748469, null), sc6.M0(2131743259, null)};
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
            strArr = new String[]{sc6.M0(2131743259, null), sc6.M0(2131743260, null), sc6.M0(2131745086, null), sc6.M0(2131748469, null), sc6.M0(2131747540, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = ks2.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            r49 r49Var = new r49(activity, kqbVar);
            r49Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            r49Var.setTag(Integer.valueOf(i3));
            a(r49Var, pqb.g7, pqb.E5, kqbVar);
            r49Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            m.addView(r49Var);
            r49Var.setOnClickListener(new View.OnClickListener() { // from class: of
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ce7.s1(pdc.t0).X3.edit();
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
                        dr7.n(pdc.t0).f(j3, j2);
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
                            dr7.n(pdc.t0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            dr7.n(pdc.t0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = pdc.t0;
                            if (equals) {
                                dr7.n(i6).g(4);
                            } else {
                                dr7.n(i6).g(1);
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
        String M0 = sc6.M0(2131743261, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(sc6.M0(2131752562, null), null);
        return hdVar;
    }

    public static hd W(Context context, kqb kqbVar, String[] strArr, int i, String str, String str2, yt2 yt2Var) {
        kqb kqbVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    kqbVar2 = kqbVar;
                    z = true;
                    break;
                }
            }
        }
        kqbVar2 = kqbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar2, context);
        int i2 = pqb.L5;
        alertDialog$Builder.l(i, 72, pqb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder T2 = gl.T2(str);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = T2;
        alertDialog$Builder.j(sc6.M0(z ? 2131747019 : 2131752882, null), new zf(z, (Object) context, (Object) atomicBoolean, (Object) yt2Var, (byte) 0));
        alertDialog$Builder.g(sc6.M0(2131752877, null), new o(atomicBoolean, yt2Var, (byte) 6));
        hdVar.setOnDismissListener(new ff(atomicBoolean, yt2Var, b));
        return hdVar;
    }

    public static void X(int i, long j, int i2, gfc gfcVar) {
        Y(i, j, i2, gfcVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, gfc gfcVar, long j2) {
        kqb g63Var;
        kqb kqbVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long M1 = ce7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = fg3.j(ce7.s1(i).P2(j));
        }
        long j3 = i2 * M1;
        wza.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            gfcVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = M1;
        final be beVar = new be(i, j3, j, gfcVar, j4, (byte) 1);
        if (j4 <= ce7.s1(i).Y3.getLong(km8.n(j, "ask_paid_message_", "_price"), 0L)) {
            beVar.run();
            return true;
        }
        Activity v0 = gl.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.q0().V0()) {
            if (S == null) {
                kqbVar = null;
                String r = fg3.r(i, j);
                if (fd2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) gl.T2(sc6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, sc6.M0(2131748300, null), spannableStringBuilder, sc6.M0(2131748313, null), sc6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gfc() { // from class: le
                    @Override // gfc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = ce7.s1(i4).Y3.edit();
                            long j5 = j;
                            edit.putLong(km8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            wza.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        gl.d3(beVar);
                    }
                }, kqbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                g63Var = S.getResourceProvider();
                kqbVar = g63Var;
                String r2 = fg3.r(i, j);
                if (fd2.o0(i, j)) {
                    r2 = pp4.i(i, j);
                } else if (S instanceof cv1) {
                    cv1 cv1Var = (cv1) S;
                    if (cv1Var.v4 && cv1Var.a() == j && (chat = cv1Var.u4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = fg3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) gl.T2(sc6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) gl.T2(sc6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) gl.T2(sc6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) gl.T2(sc6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, sc6.M0(2131748300, null), spannableStringBuilder2, sc6.M0(2131748313, null), sc6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gfc() { // from class: le
                            @Override // gfc
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = ce7.s1(i4).Y3.edit();
                                    long j5 = j;
                                    edit.putLong(km8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    wza.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                gl.d3(beVar);
                            }
                        }, kqbVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) gl.T2(sc6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, sc6.M0(2131748300, null), spannableStringBuilder22, sc6.M0(2131748313, null), sc6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gfc() { // from class: le
                    @Override // gfc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = ce7.s1(i4).Y3.edit();
                            long j5 = j;
                            edit.putLong(km8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            wza.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        gl.d3(beVar);
                    }
                }, kqbVar, true);
                return true;
            }
        }
        g63Var = new g63();
        kqbVar = g63Var;
        String r22 = fg3.r(i, j);
        if (fd2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) gl.T2(sc6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, sc6.M0(2131748300, null), spannableStringBuilder222, sc6.M0(2131748313, null), sc6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gfc() { // from class: le
            @Override // gfc
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = ce7.s1(i4).Y3.edit();
                    long j5 = j;
                    edit.putLong(km8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    wza.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                gl.d3(beVar);
            }
        }, kqbVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, gfc gfcVar) {
        kqb g63Var;
        kqb kqbVar;
        if (arrayList.isEmpty()) {
            gfcVar.a(new HashMap());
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
            long M1 = ce7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = fg3.j(ce7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            wza.v(i, false).P.put(l, Integer.valueOf(i2));
            if (M1 > j3) {
                i5++;
            }
            if (M1 > j3 && z && ce7.s1(i).Y3.getLong(km8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            gfcVar.a(hashMap);
            return false;
        }
        Activity v0 = gl.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.q0().V0()) {
            if (S == null) {
                kqbVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) gl.T2(sc6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) gl.T2(sc6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', sc6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, sc6.M0(2131748300, null), spannableStringBuilder, sc6.M0(2131748313, null), sc6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ke(i, max, kqbVar, gfcVar, v0, arrayList, hashMap), kqbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                g63Var = S.getResourceProvider();
                kqbVar = g63Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) gl.T2(sc6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) gl.T2(sc6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', sc6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, sc6.M0(2131748300, null), spannableStringBuilder2, sc6.M0(2131748313, null), sc6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ke(i, max, kqbVar, gfcVar, v0, arrayList, hashMap), kqbVar, true);
                return true;
            }
        }
        g63Var = new g63();
        kqbVar = g63Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) gl.T2(sc6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) gl.T2(sc6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', sc6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, sc6.M0(2131748300, null), spannableStringBuilder22, sc6.M0(2131748313, null), sc6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ke(i, max, kqbVar, gfcVar, v0, arrayList, hashMap), kqbVar, true);
        return true;
    }

    public static void a(r49 r49Var, int i, int i2, kqb kqbVar) {
        for (int i3 = 0; i3 < r49Var.getChildCount(); i3++) {
            View childAt = r49Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                nrb.O((RadioButton) childAt, i, i2, kqbVar);
                return;
            }
        }
        r49Var.a(pqb.v0(i, kqbVar), pqb.v0(i2, kqbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = ce7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = fg3.j(ce7.s1(i).P2(j));
        }
        return M1 > 0 && M1 > ce7.s1(i).Y3.getLong(km8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3) {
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
        cs7Var3.setMaxValue(i5);
        cs7Var3.setMinValue(i2);
        int value = cs7Var3.getValue();
        cs7Var2.setMaxValue(value == i5 ? i6 : 11);
        cs7Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = cs7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        cs7Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        cs7Var.setMinValue(i);
    }

    public static void b0(hj hjVar, hd hdVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            gl.u1(hjVar);
            String obj = hjVar.getText().toString();
            int i = pqb.a;
            oqb oqbVar = new oqb();
            oqbVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            oqbVar.a = obj;
            pqb.g0 = pqb.Z0(pqb.I.j0);
            oqbVar.F = pdc.t0;
            pqb.v1(oqbVar, true, true, false);
            ep7.e().k(ep7.r4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), oqbVar);
            hdVar.dismiss();
            SharedPreferences e1 = ce7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), sc6.M0(2131751667, null), 1).show();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public static long c(d51 d51Var, cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3, cs7 cs7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((cs7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (cs7Var2.getValue() - 120) % 12);
        cs7Var.setMinValue(1);
        cs7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = cs7Var.getValue();
        int value3 = cs7Var3.getValue();
        int value4 = cs7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (d51Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            d51Var.setText(sc6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static hd c0(final int i, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (tL_error != null && tL_error.code != 406 && (str = tL_error.text) != null) {
            if ("BALANCE_TOO_LOW".equalsIgnoreCase(str)) {
                final long l = wza.l(tLObject);
                if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                    m = fg3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                    m = fg3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) {
                    m = fg3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_forwardMessages) {
                    m = fg3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                    m = fg3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                } else {
                    j = 0;
                    if (l > 0) {
                        wza.v(i, false).n(new Runnable() { // from class: rg
                            @Override // java.lang.Runnable
                            public final void run() {
                                kqb g63Var;
                                Activity v0 = gl.v0();
                                e S = LaunchActivity.S();
                                if (!PhotoViewer.q0().V0()) {
                                    if (S == null) {
                                        g63Var = null;
                                    } else if (!S.hasShownSheet()) {
                                        g63Var = S.getResourceProvider();
                                    }
                                    kqb kqbVar = g63Var;
                                    int i2 = i;
                                    long j2 = j;
                                    new r1b(v0, kqbVar, l, 13, fg3.r(i2, j2), new jc((byte) 10), j2).show();
                                }
                                g63Var = new g63();
                                kqb kqbVar2 = g63Var;
                                int i22 = i;
                                long j22 = j;
                                new r1b(v0, kqbVar2, l, 13, fg3.r(i22, j22), new jc((byte) 10), j22).show();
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
                    r0(eVar, sc6.M0(2131749112, null), sc6.M0(2131749113, null), null);
                    return null;
                }
                boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                    long m2 = fg3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    if (m2 >= 0) {
                        str2 = cec.k(ce7.s1(i).X1(Long.valueOf(m2)), true);
                    } else {
                        TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-m2));
                        str2 = M0 != null ? M0.title : "";
                    }
                    r0(eVar == null ? LaunchActivity.Q() : eVar, sc6.M0(2131748285, null), sc6.a0(null, null, 2131748286, str2), null);
                    ce7.s1(i).k2(0, m2);
                    return null;
                }
                boolean z2 = tLObject instanceof TLRPC.TL_messages_initHistoryImport;
                if (z2 || (tLObject instanceof TLRPC.TL_messages_checkHistoryImportPeer) || (tLObject instanceof TLRPC.TL_messages_checkHistoryImport) || (tLObject instanceof TLRPC.TL_messages_startHistoryImport)) {
                    TLRPC.InputPeer inputPeer = z2 ? ((TLRPC.TL_messages_initHistoryImport) tLObject).peer : tLObject instanceof TLRPC.TL_messages_startHistoryImport ? ((TLRPC.TL_messages_startHistoryImport) tLObject).peer : null;
                    e Q = eVar == null ? LaunchActivity.Q() : eVar;
                    if (tL_error.text.contains("USER_IS_BLOCKED")) {
                        r0(Q, sc6.M0(2131748999, null), sc6.M0(2131748998, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                        r0(Q, sc6.M0(2131748999, null), sc6.M0(2131748990, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            r0(Q, sc6.M0(2131748999, null), sc6.M0(2131749004, null), null);
                            return null;
                        }
                        r0(Q, sc6.M0(2131748999, null), sc6.M0(2131749005, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                        r0(Q, sc6.M0(2131748999, null), sc6.M0(2131749001, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                        r0(Q, sc6.M0(2131748999, null), sc6.M0(2131749003, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                        r0(Q, sc6.M0(2131748999, null), sc6.M0(2131749000, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                        r0(Q, sc6.M0(2131748999, null), sc6.M0(2131749002, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                        r0(Q, sc6.M0(2131748999, null), sc6.M0(2131748997, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        j0(tL_error.text, Q);
                        return null;
                    }
                    r0(Q, sc6.M0(2131748999, null), sc6.M0(2131751062, null) + "\n" + tL_error.text, null);
                } else {
                    if ((tLObject instanceof TL_account.saveSecureValue) || (tLObject instanceof TL_account.getAuthorizationForm)) {
                        e Q2 = eVar == null ? LaunchActivity.Q() : eVar;
                        if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                            r0(Q2, null, sc6.M0(2131748925, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            r0(Q2, null, sc6.M0(2131750639, null), null);
                            return null;
                        }
                        if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                            u0(Q2.getParentActivity(), sc6.M0(2131743467, null), true);
                            return null;
                        }
                        r0(Q2, null, sc6.M0(2131751062, null) + "\n" + tL_error.text, null);
                        return null;
                    }
                    boolean z3 = tLObject instanceof TLRPC.TL_channels_joinChannel;
                    int i2 = ep7.M0;
                    if (z3 || (tLObject instanceof TLRPC.TL_channels_editAdmin) || (tLObject instanceof TLRPC.TL_channels_inviteToChannel) || (tLObject instanceof TLRPC.TL_messages_addChatUser) || (tLObject instanceof TLRPC.TL_messages_startBot) || (tLObject instanceof TLRPC.TL_channels_editBanned) || (tLObject instanceof TLRPC.TL_messages_editChatDefaultBannedRights) || (tLObject instanceof TLRPC.TL_messages_editChatAdmin) || (tLObject instanceof TLRPC.TL_messages_migrateChat) || (tLObject instanceof TL_phone.inviteToGroupCall)) {
                        String str3 = tL_error.text;
                        if (eVar != null) {
                            if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                return null;
                            }
                            if (eVar.getParentActivity() != null) {
                                eVar.showDialog(new o56(5, i, null, eVar.getParentActivity(), eVar));
                                return null;
                            }
                            if (z3 || (tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                eVar.presentFragment(new rzb(0));
                                return null;
                            }
                            eVar.presentFragment(new rzb(1));
                            return null;
                        }
                        if (str3.equals("PEER_FLOOD")) {
                            ep7.f(i).k(i2, 1);
                            return null;
                        }
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_createChat) {
                            e Q3 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q3.getParentActivity() != null) {
                                    Q3.showDialog(new o56(5, i, null, Q3.getParentActivity(), Q3));
                                    return null;
                                }
                                Q3.presentFragment(new rzb(2));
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
                                    Q4.showDialog(new o56(5, i, null, Q4.getParentActivity(), Q4));
                                    return null;
                                }
                                Q4.presentFragment(new rzb(2));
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
                                    r0(eVar, null, sc6.M0(2131751228, null), null);
                                    return null;
                                }
                                t0(sc6.M0(2131751228, null), null);
                                return null;
                            }
                        } else {
                            if (z || (tLObject instanceof TL_ephemeral.TL_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) || (tLObject instanceof TLRPC.TL_messages_forwardMessages) || (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) || (tLObject instanceof TLRPC.TL_messages_sendScheduledMessages)) {
                                long m3 = z ? fg3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? fg3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof TL_ephemeral.TL_sendMessage ? fg3.m(((TL_ephemeral.TL_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendInlineBotResult ? fg3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_forwardMessages ? fg3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer) : tLObject instanceof TLRPC.TL_messages_sendMultiMedia ? fg3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendScheduledMessages ? fg3.m(((TLRPC.TL_messages_sendScheduledMessages) tLObject).peer) : 0L;
                                String str4 = tL_error.text;
                                if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                    String str5 = tL_error.text;
                                    str5.getClass();
                                    switch (str5) {
                                        case "USER_BANNED_IN_CHANNEL":
                                            ep7.f(i).k(i2, 5);
                                            break;
                                        case "PEER_FLOOD":
                                            ep7.f(i).k(i2, 0);
                                            break;
                                        case "SCHEDULE_TOO_MUCH":
                                            t0(sc6.M0(2131748275, null), eVar);
                                            break;
                                    }
                                    return null;
                                }
                                String str6 = tL_error.text;
                                TLRPC.Chat M02 = m3 < 0 ? ce7.s1(i).M0(Long.valueOf(-m3)) : null;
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
                                throw new UnsupportedOperationException("Method not decompiled: ij.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):hd");
                            }

                            public static void d(cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i = 1;
                                int i2 = calendar.get(1);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(5);
                                cs7Var3.setMinValue(i2);
                                int value = cs7Var3.getValue();
                                cs7Var2.setMinValue(value == i2 ? i3 : 0);
                                int value2 = cs7Var2.getValue();
                                if (value == i2 && value2 == i3) {
                                    i = i4;
                                }
                                cs7Var.setMinValue(i);
                            }

                            public static void d0(Context context, kqb kqbVar, String str, TLRPC.WebPage webPage, final gfc gfcVar, k62 k62Var) {
                                Activity X = gl.X(context);
                                final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                final hd[] hdVarArr = new hd[1];
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                                String M0 = sc6.M0(2131746872, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = sc6.M0(2131746873, null);
                                final mi miVar = new mi(context);
                                miVar.setTextSize(1, 16.0f);
                                int i = pqb.j5;
                                nrb.X(miVar, i, kqbVar);
                                nrb.D(miVar, pqb.Oi, kqbVar);
                                miVar.setHint(sc6.M0(2131746871, null));
                                miVar.setInputType(17);
                                miVar.setImeOptions(6);
                                miVar.setMaxLines(10);
                                miVar.setSingleLine(false);
                                miVar.setPadding(gl.M(16.0f), gl.M(13.0f), gl.M(16.0f), gl.M(13.0f));
                                miVar.setCursorWidth(1.5f);
                                miVar.A(pqb.q6, kqbVar);
                                if (str != null) {
                                    miVar.setText(str);
                                    miVar.setSelection(str.length());
                                }
                                miVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: gg
                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                        if (i2 != 6) {
                                            return false;
                                        }
                                        mi miVar2 = mi.this;
                                        String trim = miVar2.getText().toString().trim();
                                        if (!(TextUtils.isEmpty(trim) ? false : ij.a.matcher(trim.trim()).matches())) {
                                            gl.A3(miVar2);
                                            return true;
                                        }
                                        gfcVar.a(trim);
                                        hd hdVar2 = hdVarArr[0];
                                        if (hdVar2 != null) {
                                            hdVar2.dismiss();
                                        }
                                        View view = currentFocus;
                                        if (view != null) {
                                            view.requestFocus();
                                        }
                                        return true;
                                    }
                                });
                                ShapeDrawable b0 = pqb.b0(gl.M(22.0f), pqb.p1(0.06f, pqb.v0(i, kqbVar)));
                                jrb K = nrb.K(0.06f, i);
                                miVar.setBackground(b0);
                                nrb.j(miVar, b0, K, null, kqbVar);
                                LinearLayout j = ck9.j(context, 1);
                                j.addView(miVar, que.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                int i2 = v0d.f;
                                if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                    v0d v0dVar = new v0d(context, kqbVar);
                                    v0dVar.setWebPage(webPage);
                                    j.addView(v0dVar, que.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                }
                                alertDialog$Builder.b();
                                alertDialog$Builder.n(j);
                                hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
                                alertDialog$Builder.j(sc6.M0(2131751311, null), new o(miVar, gfcVar, (byte) 8));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), new ag((byte) 7));
                                if (k62Var != null) {
                                    alertDialog$Builder.h(sc6.M0(2131751555, null), new m0(k62Var, (byte) 14));
                                }
                                hdVarArr[0] = hdVar;
                                hdVar.k0 = false;
                                hdVar.setOnDismissListener(new o1(miVar, (byte) 2));
                                hdVarArr[0].setOnShowListener(new hg(miVar, b));
                                hdVarArr[0].show();
                                TextView textView = (TextView) hdVarArr[0].c(-3);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, null);
                                }
                            }

                            public static void e(TextView textView, cs7 cs7Var, ki kiVar, li liVar) {
                                int value = cs7Var.getValue();
                                int value2 = kiVar.getValue();
                                int value3 = liVar.getValue();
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
                                textView.setText(sc6.a0(null, null, 2131746893, sc6.a0(null, null, 2131746892, i > 0 ? sc6.G(i, "Days", new Object[0]) : "", i2 > 0 ? sc6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? sc6.G(i3, "Minutes", new Object[0]) : "").trim()));
                            }

                            public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                AlertDialog$Builder alertDialog$Builder;
                                hd hdVar;
                                byte b;
                                if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = sc6.M0(R.string.AppName, null);
                                hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                String str = tL_error.text;
                                str.getClass();
                                b = 2;
                                switch (str) {
                                    case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                        hdVar.U = sc6.M0(2131748504, null);
                                        break;
                                    case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                        hdVar.U = sc6.M0(2131746311, null);
                                        break;
                                    case "USERS_TOO_FEW":
                                        hdVar.U = sc6.M0(2131751705, null);
                                        break;
                                    case "USER_BLOCKED":
                                    case "USER_BOT":
                                    case "USER_ID_INVALID":
                                        if (!z) {
                                            hdVar.U = sc6.M0(2131749135, null);
                                            break;
                                        } else {
                                            hdVar.U = sc6.M0(2131752228, null);
                                            break;
                                        }
                                    case "USER_RESTRICTED":
                                        hdVar.U = sc6.M0(2131743375, null);
                                        break;
                                    case "PEER_FLOOD":
                                        hdVar.U = sc6.M0(2131747849, null);
                                        alertDialog$Builder.g(sc6.M0(2131748077, null), new h6(eVar, b));
                                        break;
                                    case "BOTS_TOO_MUCH":
                                        if (!z) {
                                            hdVar.U = sc6.M0(2131749133, null);
                                            break;
                                        } else {
                                            hdVar.U = sc6.M0(2131752226, null);
                                            break;
                                        }
                                    case "USER_KICKED":
                                    case "CHAT_ADMIN_BAN_REQUIRED":
                                        if (!(tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                            hdVar.U = sc6.M0(2131754470, null);
                                            break;
                                        } else {
                                            hdVar.U = sc6.M0(2131754357, null);
                                            break;
                                        }
                                    case "YOU_BLOCKED_USER":
                                        hdVar.U = sc6.M0(2131742465, null);
                                        break;
                                    case "USER_ADMIN_INVALID":
                                        hdVar.U = sc6.M0(2131754458, null);
                                        break;
                                    case "USERS_TOO_MUCH":
                                        if (!z) {
                                            hdVar.U = sc6.M0(2131749136, null);
                                            break;
                                        } else {
                                            hdVar.U = sc6.M0(2131752229, null);
                                            break;
                                        }
                                    case "ADMINS_TOO_MUCH":
                                        if (!z) {
                                            hdVar.U = sc6.M0(2131749134, null);
                                            break;
                                        } else {
                                            hdVar.U = sc6.M0(2131752227, null);
                                            break;
                                        }
                                    case "CHANNELS_TOO_MUCH":
                                        hdVar.S = sc6.M0(2131752240, null);
                                        if (!(tLObject instanceof TLRPC.TL_channels_createChannel)) {
                                            hdVar.U = sc6.M0(2131752241, null);
                                            break;
                                        } else {
                                            hdVar.U = sc6.M0(2131752242, null);
                                            break;
                                        }
                                    case "USER_CHANNELS_TOO_MUCH":
                                        hdVar.S = sc6.M0(2131752240, null);
                                        hdVar.U = sc6.M0(2131743404, null);
                                        break;
                                    case "USER_NOT_MUTUAL_CONTACT":
                                        if (!z) {
                                            hdVar.U = sc6.M0(2131749132, null);
                                            break;
                                        } else {
                                            hdVar.U = sc6.M0(2131752225, null);
                                            break;
                                        }
                                    case "CHAT_ADMIN_INVITE_REQUIRED":
                                        hdVar.U = sc6.M0(2131754469, null);
                                        break;
                                    case "USER_PRIVACY_RESTRICTED":
                                        if (!z2) {
                                            if (!z) {
                                                hdVar.U = sc6.M0(2131748855, null);
                                                break;
                                            } else {
                                                hdVar.U = sc6.M0(2131748858, null);
                                                break;
                                            }
                                        } else {
                                            hdVar.U = sc6.M0(2131748857, null);
                                            break;
                                        }
                                    case "USER_ALREADY_PARTICIPANT":
                                        hdVar.S = sc6.M0(2131742950, null);
                                        hdVar.U = sc6.M0(2131743020, null);
                                        break;
                                    default:
                                        hdVar.U = sc6.M0(2131751062, null) + "\n" + tL_error.text;
                                        break;
                                }
                                b00.u(null, 2131747550, alertDialog$Builder, null);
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
                                        user = ce7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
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
                                gl.e3(new s87(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                            }

                            public static hd f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, gfc gfcVar, kqb kqbVar, boolean z) {
                                if (activity == null) {
                                    gfcVar.a(Boolean.FALSE);
                                    return null;
                                }
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
                                byte b2 = 1;
                                bh2[] bh2VarArr = new bh2[1];
                                boolean[] zArr = {false};
                                wb wbVar = new wb(activity, (byte) 10);
                                ep7.i(wbVar);
                                nrb.X(wbVar, pqb.j5, kqbVar);
                                wbVar.setTextSize(1, 16.0f);
                                wbVar.setGravity((sc6.a0 ? 5 : 3) | 48);
                                wbVar.setText(charSequence);
                                rh rhVar = new rh(activity, bh2VarArr, b2);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.H = (byte) 6;
                                alertDialog$Builder.n(rhVar);
                                TextView textView = new TextView(activity);
                                me4.w(textView, pqb.E8, kqbVar, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((sc6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(str);
                                rhVar.addView(textView, que.d(-1, -2.0f, (sc6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                rhVar.addView(wbVar, que.d(-2, -2.0f, (sc6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                if (!TextUtils.isEmpty(charSequence2)) {
                                    bh2 bh2Var = new bh2(1, kqbVar, activity);
                                    bh2VarArr[0] = bh2Var;
                                    int i = pqb.i6;
                                    hf0 f0 = pqb.f0(pqb.v0(i, kqbVar), 7, gl.M(12.0f));
                                    jrb M = nrb.M(i);
                                    bh2Var.setBackground(f0);
                                    nrb.j(bh2Var, f0, null, M, kqbVar);
                                    bh2VarArr[0].setMultiline(true);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2VarArr[0].getCheckBoxView().getLayoutParams();
                                    layoutParams.topMargin = 0;
                                    layoutParams.gravity = (sc6.a0 ? 5 : 3) | 16;
                                    bh2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                    bh2VarArr[0].e(charSequence2, "", false, false, false);
                                    bh2VarArr[0].setPadding(sc6.a0 ? gl.M(4.0f) : 0, gl.M(12.0f), sc6.a0 ? 0 : gl.M(4.0f), gl.M(12.0f));
                                    rhVar.addView(bh2VarArr[0], que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                    bh2VarArr[0].setOnClickListener(new ce(zArr, b));
                                }
                                alertDialog$Builder.j(str2, new de(b, gfcVar, zArr));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                if (z) {
                                    hdVar.Y0 = true;
                                }
                                hdVar.show();
                                return hdVar;
                            }

                            public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3) {
                                long j3;
                                int i2;
                                long j4;
                                int i3;
                                int i4;
                                int i5;
                                boolean z;
                                boolean z2;
                                String G;
                                int value = cs7Var.getValue();
                                int value2 = cs7Var2.getValue();
                                int value3 = cs7Var3.getValue();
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
                                cs7Var.setMinValue(0);
                                if (j6 > 0) {
                                    cs7Var.setMaxValue(i3);
                                }
                                int value4 = cs7Var.getValue();
                                cs7Var2.setMinValue(value4 == 0 ? i8 : 0);
                                if (j6 > 0) {
                                    cs7Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                }
                                int value5 = cs7Var2.getValue();
                                cs7Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                if (j6 > 0) {
                                    cs7Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                }
                                int value6 = cs7Var3.getValue();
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
                                    textView.setText(sc6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                }
                                if (textView2 != null) {
                                    int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                    if (i11 > 86400) {
                                        z2 = false;
                                        G = sc6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                    } else {
                                        z2 = false;
                                        z2 = false;
                                        z2 = false;
                                        G = i11 >= 3600 ? sc6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? sc6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : sc6.G(i11, "SecondsSchedule", new Object[0]);
                                    }
                                    if (textView2.getTag() != null) {
                                        z = true;
                                        Object[] objArr = new Object[1];
                                        objArr[z2 ? 1 : 0] = G;
                                        textView2.setText(sc6.a0("VoipChannelScheduleInfo", null, 2131743107, objArr));
                                    } else {
                                        z = true;
                                        Object[] objArr2 = new Object[1];
                                        objArr2[z2 ? 1 : 0] = G;
                                        textView2.setText(sc6.a0("VoipGroupScheduleInfo", null, 2131742986, objArr2));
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
                            /* JADX WARN: Type inference failed for: r14v6, types: [ed, java.lang.String, kqb] */
                            /* JADX WARN: Type inference failed for: r14v7 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r16v3 */
                            /* JADX WARN: Type inference failed for: r17v0, types: [bh2] */
                            /* JADX WARN: Type inference failed for: r23v0, types: [bh2] */
                            /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                            /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r9v0 */
                            /* JADX WARN: Type inference failed for: r9v1 */
                            /* JADX WARN: Type inference failed for: r9v5, types: [bh2[]] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final lg7 lg7Var, kqb kqbVar) {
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
                                ?? alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, eVar.getParentActivity());
                                SharedPreferences sharedPreferences = ce7.s1(eVar.getCurrentAccount()).X3;
                                int i = 1;
                                if (encryptedChat == null) {
                                    j2 = j;
                                    if (!uv6.v("dialog_bar_report", j2, sharedPreferences, false)) {
                                        z2 = false;
                                        hd hdVar = alertDialog$Builder.a;
                                        if (user == null) {
                                            hdVar.S = sc6.a0("BlockUserTitle", null, 2131753670, cec.k(user, true));
                                            hdVar.U = gl.T2(sc6.a0("BlockUserAlert", null, 2131753676, cec.k(user, true)));
                                            String M02 = sc6.M0(2131753678, null);
                                            int i2 = 2;
                                            r9 = new bh2[2];
                                            int i3 = 0;
                                            ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                            linearLayout.setOrientation(1);
                                            int i4 = 0;
                                            while (i4 < i2) {
                                                if (i4 != 0 || z2) {
                                                    bh2 bh2Var = new bh2(i, kqbVar, eVar.getParentActivity());
                                                    r9[i4] = bh2Var;
                                                    bh2Var.setBackgroundDrawable(pqb.L0(i3));
                                                    r9[i4].setTag(Integer.valueOf(i4));
                                                    if (i4 == 0) {
                                                        r9[i4].e(sc6.M0(2131751459, null), "", true, false, false);
                                                        str2 = M02;
                                                    } else {
                                                        str2 = M02;
                                                        r9[i4].e(sc6.a0("DeleteThisChat", null, 2131751439, new Object[i3]), "", true, false, false);
                                                    }
                                                    byte b = 0;
                                                    r9[i4].setPadding(sc6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, sc6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                                    linearLayout.addView(r9[i4], que.o(-1, -2));
                                                    r9[i4].setOnClickListener(new ie(r9, b));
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
                                                hdVar.S = sc6.M0(2131745919, null);
                                                if (!fd2.T(chat) || chat.megagroup) {
                                                    hdVar.U = sc6.M0(2131745923, null);
                                                } else {
                                                    hdVar.U = sc6.M0(2131745924, null);
                                                }
                                            } else {
                                                hdVar.S = sc6.M0(2131745908, null);
                                                if (chatFull != null) {
                                                    TLRPC.ChannelLocation channelLocation = chatFull.location;
                                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                        str = null;
                                                        hdVar.U = gl.T2(sc6.a0("ReportUnrelatedGroupText", null, 2131745907, ((TLRPC.TL_channelLocation) channelLocation).address));
                                                    }
                                                }
                                                str = null;
                                                hdVar.U = sc6.M0(2131745906, null);
                                            }
                                            M0 = sc6.M0(2131745949, str);
                                            r9 = str;
                                            r14 = str;
                                        }
                                        final bh2[] bh2VarArr = r9;
                                        final long j3 = j2;
                                        alertDialog$Builder.j(M0, new ed() { // from class: je
                                            @Override // ed
                                            public final void w(hd hdVar2, int i5) {
                                                bh2 bh2Var2;
                                                TLRPC.User user2 = TLRPC.User.this;
                                                k5 k5Var = accountInstance;
                                                if (user2 != null) {
                                                    ce7.s1(k5Var.a).u(user2.id);
                                                }
                                                bh2[] bh2VarArr2 = bh2VarArr;
                                                long j4 = j3;
                                                TLRPC.Chat chat2 = chat;
                                                if (bh2VarArr2 == null || ((bh2Var2 = bh2VarArr2[0]) != null && bh2Var2.b())) {
                                                    ce7.s1(k5Var.a).z4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                }
                                                lg7 lg7Var2 = lg7Var;
                                                if (bh2VarArr2 != null && !bh2VarArr2[1].b()) {
                                                    lg7Var2.a(0);
                                                    return;
                                                }
                                                if (chat2 == null) {
                                                    ce7.s1(k5Var.a).V(0, j4, false);
                                                } else if (fd2.r0(chat2)) {
                                                    ce7.s1(k5Var.a).V(0, j4, false);
                                                } else {
                                                    int i6 = k5Var.a;
                                                    ce7.s1(i6).d0(-j4, ce7.s1(i6).X1(Long.valueOf(pdc.h(i6).e())));
                                                }
                                                lg7Var2.a(1);
                                            }
                                        });
                                        alertDialog$Builder.g(sc6.M0(2131752562, r14), r14);
                                        eVar.showDialog(hdVar);
                                        textView = (TextView) hdVar.c(-1);
                                        if (textView == null) {
                                            nrb.X(textView, pqb.q7, r14);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    j2 = j;
                                }
                                z2 = true;
                                hd hdVar2 = alertDialog$Builder.a;
                                if (user == null) {
                                }
                                final bh2[] bh2VarArr2 = r9;
                                final long j32 = j2;
                                alertDialog$Builder.j(M0, new ed() { // from class: je
                                    @Override // ed
                                    public final void w(hd hdVar22, int i5) {
                                        bh2 bh2Var2;
                                        TLRPC.User user2 = TLRPC.User.this;
                                        k5 k5Var = accountInstance;
                                        if (user2 != null) {
                                            ce7.s1(k5Var.a).u(user2.id);
                                        }
                                        bh2[] bh2VarArr22 = bh2VarArr2;
                                        long j4 = j32;
                                        TLRPC.Chat chat2 = chat;
                                        if (bh2VarArr22 == null || ((bh2Var2 = bh2VarArr22[0]) != null && bh2Var2.b())) {
                                            ce7.s1(k5Var.a).z4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                        }
                                        lg7 lg7Var2 = lg7Var;
                                        if (bh2VarArr22 != null && !bh2VarArr22[1].b()) {
                                            lg7Var2.a(0);
                                            return;
                                        }
                                        if (chat2 == null) {
                                            ce7.s1(k5Var.a).V(0, j4, false);
                                        } else if (fd2.r0(chat2)) {
                                            ce7.s1(k5Var.a).V(0, j4, false);
                                        } else {
                                            int i6 = k5Var.a;
                                            ce7.s1(i6).d0(-j4, ce7.s1(i6).X1(Long.valueOf(pdc.h(i6).e())));
                                        }
                                        lg7Var2.a(1);
                                    }
                                });
                                alertDialog$Builder.g(sc6.M0(2131752562, r14), r14);
                                eVar.showDialog(hdVar2);
                                textView = (TextView) hdVar2.c(-1);
                                if (textView == null) {
                                }
                            }

                            public static boolean h(Context context, int i, long j, boolean z) {
                                TLRPC.Chat M0;
                                if (!fg3.y(j) || (M0 = ce7.s1(i).M0(Long.valueOf(-j))) == null || !M0.slowmode_enabled || fd2.N(M0)) {
                                    return false;
                                }
                                if (!z) {
                                    TLRPC.ChatFull N0 = ce7.s1(i).N0(M0.id);
                                    if (N0 == null) {
                                        N0 = rg7.a0(i).F0(M0.id, fd2.T(M0), new CountDownLatch(1), false, false, 0);
                                    }
                                    if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    return false;
                                }
                                K(context, M0.title, sc6.M0(2131745022, null)).o();
                                return true;
                            }

                            public static void h0(cv1 cv1Var, y57 y57Var, long j, kqb kqbVar, jm1 jm1Var) {
                                if (cv1Var.getParentActivity() == null || y57Var == null) {
                                    return;
                                }
                                k5 accountInstance = cv1Var.getAccountInstance();
                                TLRPC.User X1 = j > 0 ? ce7.s1(accountInstance.a).X1(Long.valueOf(j)) : null;
                                TLRPC.Chat M0 = j < 0 ? ce7.s1(accountInstance.a).M0(Long.valueOf(-j)) : null;
                                if (X1 == null && M0 == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, cv1Var.getParentActivity());
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.Q0 = false;
                                hdVar.O = new o1(jm1Var, (byte) 3);
                                hdVar.S = sc6.M0(2131753677, null);
                                byte b = 1;
                                if (X1 != null) {
                                    hdVar.U = gl.T2(sc6.a0("BlockUserReplyAlert", null, 2131753671, cec.k(X1, true)));
                                } else {
                                    hdVar.U = gl.T2(sc6.a0("BlockUserReplyAlert", null, 2131753671, M0.title));
                                }
                                LinearLayout linearLayout = new LinearLayout(cv1Var.getParentActivity());
                                linearLayout.setOrientation(1);
                                bh2[] bh2VarArr = {new bh2(1, kqbVar, cv1Var.getParentActivity())};
                                bh2VarArr[0].setBackgroundDrawable(pqb.L0(false));
                                bh2VarArr[0].setTag(0);
                                bh2VarArr[0].e(sc6.M0(2131751459, null), "", true, false, false);
                                bh2VarArr[0].setPadding(sc6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, sc6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                linearLayout.addView(bh2VarArr[0], que.o(-1, -2));
                                bh2VarArr[0].setOnClickListener(new ie(bh2VarArr, b));
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(sc6.M0(2131753680, null), new jh(X1, accountInstance, cv1Var, M0, y57Var, bh2VarArr, kqbVar));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                cv1Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, null);
                                }
                            }

                            public static hd i(Activity activity, ej ejVar) {
                                if (pdc.c() < 2) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                hd hdVar = alertDialog$Builder.a;
                                tc tcVar = hdVar.M0;
                                hd[] hdVarArr = new hd[1];
                                LinearLayout m = ks2.m(activity, 1);
                                int i = 0;
                                while (true) {
                                    byte b = 4;
                                    if (i >= 4) {
                                        hdVar.S = sc6.M0(2131745391, null);
                                        alertDialog$Builder.n(m);
                                        alertDialog$Builder.j(sc6.M0(2131752562, null), null);
                                        hdVarArr[0] = hdVar;
                                        return hdVar;
                                    }
                                    if (pdc.h(i).f() != null) {
                                        l5 l5Var = new l5(activity, false);
                                        l5Var.f = i;
                                        TLRPC.User f = pdc.h(i).f();
                                        rb0 rb0Var = l5Var.e;
                                        rb0Var.q(f);
                                        l5Var.a.l(uv2.m(0, f.first_name, f.last_name), false);
                                        de0 de0Var = l5Var.c;
                                        de0Var.getImageReceiver().d = i;
                                        de0Var.g(f, rb0Var);
                                        l5Var.d.setVisibility(4);
                                        l5Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                                        l5Var.setBackgroundDrawable(pqb.L0(false));
                                        m.addView(l5Var, que.o(-1, 50));
                                        l5Var.setOnClickListener(new c0(hdVarArr, tcVar, ejVar, b));
                                    }
                                    i++;
                                }
                            }

                            public static void i0(Context context, int i, long j) {
                                nx0 h = ck9.h(1, null, context, false);
                                LinearLayout j2 = ck9.j(context, 1);
                                j2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(8.0f));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.setClipChildren(false);
                                frameLayout.setClipToPadding(false);
                                j2.addView(frameLayout, que.t(-1, 92, 17, 0, 0, 0, 0));
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                ImageView imageView = new ImageView(context);
                                imageView.setScaleType(ImageView.ScaleType.CENTER);
                                imageView.setImageResource(R.drawable.story_link);
                                imageView.setScaleX(2.0f);
                                imageView.setScaleY(2.0f);
                                frameLayout2.addView(imageView, que.e(-1, -1, 17));
                                int M = gl.M(80.0f);
                                int i2 = pqb.Fi;
                                ShapeDrawable K = pqb.K(M, pqb.w0(null, i2, false));
                                jrb M2 = nrb.M(i2);
                                frameLayout2.setBackground(K);
                                nrb.j(frameLayout2, K, M2, null, null);
                                frameLayout.addView(frameLayout2, que.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                TextView textView = new TextView(context);
                                int i3 = pqb.G6;
                                me4.w(textView, i3, null, 1, 20.0f);
                                textView.setText(sc6.M0(2131752597, null));
                                textView.setGravity(17);
                                TextView m = km8.m(j2, textView, que.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                nrb.X(m, i3, null);
                                m.setTextSize(1, 14.0f);
                                ck9.r(null, null, 2131752598, new Object[]{fg3.k(i, j)}, m);
                                m.setGravity(17);
                                j2.addView(m, que.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                d51 d51Var = new d51(null, context, true);
                                d51Var.i(sc6.M0(2131752599, null), false, true);
                                j2.addView(d51Var, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                h.O = j2;
                                d51Var.setOnClickListener(new ih(i, d51Var, h, j));
                                h.J();
                                h.show();
                            }

                            public static hd j(Context context, kqb kqbVar) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                                String M0 = sc6.M0(2131754228, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.U = M0;
                                int i = pqb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_apk, 72, pqb.w0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.j(sc6.M0(2131747019, null), new pg(context, (byte) 0));
                                alertDialog$Builder.g(sc6.M0(2131751729, null), null);
                                return hdVar;
                            }

                            public static void j0(String str, e eVar) {
                                if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                int intValue = Utilities.z(str).intValue();
                                String G = intValue < 60 ? sc6.G(intValue, "Seconds", new Object[0]) : sc6.G(intValue / 60, "Minutes", new Object[0]);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = sc6.M0(R.string.AppName, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = sc6.a0("FloodWaitTime", null, 2131750638, G);
                                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                                eVar.showDialog(hdVar, true, null);
                            }

                            public static void k(Context context, kqb kqbVar, gj gjVar) {
                                int w0;
                                int w02;
                                int w03;
                                int w04;
                                int w05;
                                if (context == null) {
                                    return;
                                }
                                boolean z = false;
                                int i = pqb.j5;
                                if (kqbVar != null) {
                                    w0 = kqbVar.f(i);
                                    w02 = kqbVar.f(pqb.h5);
                                    kqbVar.f(pqb.Aj);
                                    kqbVar.f(pqb.Ej);
                                    kqbVar.f(pqb.E8);
                                    kqbVar.f(pqb.G8);
                                    kqbVar.f(pqb.i6);
                                    w03 = kqbVar.f(pqb.Ji);
                                    w04 = kqbVar.f(pqb.Fi);
                                    w05 = kqbVar.f(pqb.Hi);
                                } else {
                                    w0 = pqb.w0(null, i, false);
                                    w02 = pqb.w0(null, pqb.h5, false);
                                    pqb.w0(null, pqb.Aj, false);
                                    pqb.w0(null, pqb.Ej, false);
                                    pqb.w0(null, pqb.E8, false);
                                    pqb.w0(null, pqb.G8, false);
                                    pqb.w0(null, pqb.i6, false);
                                    w03 = pqb.w0(null, pqb.Ji, false);
                                    w04 = pqb.w0(null, pqb.Fi, false);
                                    w05 = pqb.w0(null, pqb.Hi, false);
                                }
                                int i2 = w04;
                                int i3 = w05;
                                int i4 = w02;
                                int i5 = w03;
                                wbd wbdVar = new wbd(context, kqbVar);
                                ((nx0) wbdVar.b).w0 = false;
                                int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                pi piVar = new pi(context, kqbVar, iArr);
                                piVar.setMinValue(0);
                                piVar.setMaxValue(16);
                                piVar.setTextColor(w0);
                                piVar.setValue(0);
                                byte b = 0;
                                piVar.setFormatter(new og(iArr, b));
                                qi qiVar = new qi(context, piVar, b);
                                boolean z2 = true;
                                qiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                qiVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(sc6.M0(2131753862, null));
                                textView.setTextColor(w0);
                                ks2.t(textView, 1, 20.0f);
                                frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 9));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                qiVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                ri riVar = new ri(context, z2, z2, z, (byte) 0);
                                linearLayout.addView(piVar, que.l(1.0f, 0, ep7.s4));
                                riVar.setPadding(0, 0, 0, 0);
                                riVar.setGravity(17);
                                riVar.setTextColor(i5);
                                riVar.setTextSize(gl.M(14.0f));
                                riVar.setTypeface(gl.o());
                                int M = gl.M(8.0f);
                                riVar.setBackgroundDrawable(pqb.i0(M, M, M, M, i2, i3, i3));
                                qiVar.addView(riVar, que.t(-1, 48, 83, 16, 15, 16, 16));
                                riVar.setText(sc6.M0(2131751391, null));
                                piVar.setOnValueChangedListener(new m0(riVar, (byte) 15));
                                riVar.setOnClickListener(new bg((Object) iArr, (Object) piVar, (Object) gjVar, (Object) wbdVar, (byte) 1));
                                nx0 nx0Var = (nx0) wbdVar.b;
                                nx0Var.O = qiVar;
                                nx0Var.show();
                                nx0Var.s0(i4);
                                nx0Var.K(i4);
                            }

                            public static void k0(Context context, kqb kqbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                TLObject b2 = ce7.s1(i).b2(j);
                                LinearLayout j2 = ck9.j(context, 1);
                                j2.addView(new kwa(context, starGift, b2), que.t(-1, -2, 48, 0, -4, 0, 0));
                                TextView textView = new TextView(context);
                                nrb.X(textView, pqb.j5, kqbVar);
                                textView.setTextSize(1, 16.0f);
                                ck9.r(null, null, 2131749357, new Object[]{fg3.G(null, null, b2)}, textView);
                                j2.addView(textView, que.t(-1, -2, 48, 24, 0, 24, 4));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                                alertDialog$Builder.n(j2);
                                alertDialog$Builder.j(sc6.M0(2131749358, null), new sd(runnable, (byte) 1));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.o();
                            }

                            public static wbd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, gfc gfcVar, Runnable runnable, boolean z, boolean z2, kqb kqbVar) {
                                if (context == null) {
                                    return null;
                                }
                                wbd wbdVar = new wbd(context, kqbVar);
                                byte b = 0;
                                ((nx0) wbdVar.b).w0 = false;
                                cs7 cs7Var = new cs7(context, kqbVar);
                                cs7Var.setTextOffset(gl.M(10.0f));
                                cs7Var.setItemCount(5);
                                cs7 cs7Var2 = new cs7(context, kqbVar);
                                cs7Var2.setItemCount(5);
                                cs7Var2.setTextOffset(-gl.M(10.0f));
                                cs7 cs7Var3 = new cs7(context, kqbVar);
                                cs7Var3.setItemCount(5);
                                cs7Var3.setTextOffset(-gl.M(24.0f));
                                hi hiVar = new hi(context, cs7Var, cs7Var2, cs7Var3);
                                hiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                hiVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                me4.w(textView, pqb.j5, kqbVar, 1, 20.0f);
                                frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 1));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setGravity(17);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                hiVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                int i = calendar.get(1) - 149;
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(5);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(1);
                                int i5 = i4 + 1;
                                wd wdVar = new wd(cs7Var3, i5, cs7Var, cs7Var2, i4, i3, i2);
                                System.currentTimeMillis();
                                ii iiVar = new ii(context);
                                linearLayout.addView(cs7Var, que.l(0.25f, 0, ep7.s4));
                                cs7Var.setMinValue(1);
                                cs7Var.setMaxValue(31);
                                cs7Var.setWrapSelectorWheel(false);
                                cs7Var.setFormatter(new e((byte) 16));
                                m0 m0Var = new m0(wdVar, (byte) 9);
                                cs7Var.setOnScrollListener(m0Var);
                                cs7Var2.setMinValue(0);
                                cs7Var2.setMaxValue(11);
                                cs7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(cs7Var2, que.l(0.5f, 0, ep7.s4));
                                cs7Var2.setFormatter(new e((byte) 17));
                                cs7Var2.setOnScrollListener(m0Var);
                                cs7Var3.setMinValue(i);
                                cs7Var3.setMaxValue(i5);
                                cs7Var3.setWrapSelectorWheel(false);
                                cs7Var3.setFormatter(new xd(i5, b));
                                linearLayout.addView(cs7Var3, que.l(0.25f, 0, ep7.s4));
                                cs7Var3.setOnScrollListener(m0Var);
                                if (tL_birthday != null) {
                                    cs7Var.setValue(tL_birthday.day);
                                    cs7Var2.setValue(tL_birthday.month - 1);
                                    if ((tL_birthday.flags & 1) != 0) {
                                        cs7Var3.setValue(tL_birthday.year);
                                    } else {
                                        cs7Var3.setValue(i5);
                                    }
                                } else {
                                    cs7Var.setValue(calendar.get(5));
                                    cs7Var2.setValue(calendar.get(2));
                                    cs7Var3.setValue(i5);
                                }
                                wdVar.run();
                                if (runnable != null) {
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    s76 s76Var = new s76(context, null);
                                    s76Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                                    s76Var.setTextSize(1, 13.0f);
                                    nrb.X(s76Var, pqb.q5, kqbVar);
                                    nrb.G(s76Var, pqb.Xc, kqbVar);
                                    s76Var.setGravity(17);
                                    frameLayout2.addView(s76Var, que.e(-2, -2, 17));
                                    hiVar.addView(frameLayout2, que.o(-1, -2));
                                    int i6 = pdc.t0;
                                    yd ydVar = new yd(i6, s76Var, b);
                                    ydVar.run();
                                    ep7.f(i6).h(frameLayout2, ep7.k0, new cf2(ydVar, (byte) 3));
                                    uv2.r(i6).D(false);
                                }
                                if (z) {
                                    d51 d51Var = new d51(kqbVar, context, false);
                                    d51Var.i(sc6.M0(2131751627, null), false, true);
                                    d51Var.setOnClickListener(new zd(cs7Var3, i5, wdVar, b));
                                    hiVar.addView(d51Var, que.t(-1, 48, 83, 16, 15, 16, 4));
                                }
                                iiVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                iiVar.setGravity(17);
                                nrb.X(iiVar, pqb.Ji, kqbVar);
                                iiVar.setTextSize(1, 14.0f);
                                iiVar.setTypeface(gl.o());
                                iiVar.setText(str2);
                                int M = gl.M(24.0f);
                                int i7 = pqb.Fi;
                                int v0 = pqb.v0(i7, kqbVar);
                                int i8 = pqb.Hi;
                                int v02 = pqb.v0(i8, kqbVar);
                                hf0 i0 = pqb.i0(M, M, M, M, v0, v02, v02);
                                jrb M2 = nrb.M(i7);
                                jrb M3 = nrb.M(i8);
                                iiVar.setBackground(i0);
                                nrb.j(iiVar, i0, M2, M3, kqbVar);
                                g1f.b(iiVar, 0.02f, 1.2f);
                                hiVar.addView(iiVar, que.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                iiVar.setOnClickListener(new ae(cs7Var, cs7Var2, cs7Var3, i5, wbdVar, gfcVar));
                                if (z2) {
                                    d51 d51Var2 = new d51(kqbVar, context, false);
                                    d51Var2.i(sc6.M0(2131753700, null), false, true);
                                    d51Var2.f();
                                    d51Var2.setOnClickListener(new t(wbdVar, gfcVar, (byte) 12));
                                    hiVar.addView(d51Var2, que.t(-1, 48, 83, 16, 4, 16, 16));
                                }
                                ((nx0) wbdVar.b).O = hiVar;
                                return wbdVar;
                            }

                            public static void l0(Context context, kqb kqbVar, String str, boolean z, final zec zecVar) {
                                if (gl.D1(context)) {
                                    final byte b = 1;
                                    final hd[] hdVarArr = new hd[1];
                                    final byte b2 = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                                    String M0 = sc6.M0(2131747498, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextSize(1, 14.0f);
                                    int i = pqb.j5;
                                    nrb.X(textView, i, kqbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(gl.M(14.0f), gl.M(12.0f), gl.M(14.0f), gl.M(12.0f));
                                    ShapeDrawable b0 = pqb.b0(gl.M(22.0f), pqb.p1(0.06f, pqb.v0(i, kqbVar)));
                                    jrb K = nrb.K(0.06f, i);
                                    textView.setBackground(b0);
                                    nrb.j(textView, b0, K, null, kqbVar);
                                    final bh2 bh2Var = new bh2(1, kqbVar, context);
                                    bh2Var.setMultiline(true);
                                    bh2Var.getTextView().getLayoutParams().width = -1;
                                    bh2Var.getTextView().setSingleLine(false);
                                    bh2Var.getTextView().setMaxLines(3);
                                    bh2Var.getTextView().setTextSize(1, 16.0f);
                                    bh2Var.e(sc6.M0(z ? 2131752850 : 2131752849, null), "", false, false, false);
                                    bh2Var.setOnClickListener(new pd(bh2Var, b2));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.addView(textView, que.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    linearLayout.addView(bh2Var, que.t(-1, -2, 3, 8, 6, 8, 4));
                                    alertDialog$Builder.n(linearLayout);
                                    hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
                                    alertDialog$Builder.j(sc6.M0(2131747536, null), new ed() { // from class: qd
                                        @Override // ed
                                        public final void w(hd hdVar2, int i2) {
                                            byte b3 = b2;
                                            hd[] hdVarArr2 = hdVarArr;
                                            bh2 bh2Var2 = bh2Var;
                                            zec zecVar2 = zecVar;
                                            switch (b3) {
                                                case 0:
                                                    zecVar2.a(Boolean.TRUE, Boolean.valueOf(bh2Var2.b()));
                                                    hd hdVar3 = hdVarArr2[0];
                                                    if (hdVar3 != null) {
                                                        hdVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    zecVar2.a(Boolean.FALSE, Boolean.valueOf(bh2Var2.b()));
                                                    hd hdVar4 = hdVarArr2[0];
                                                    if (hdVar4 != null) {
                                                        hdVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), new ed() { // from class: qd
                                        @Override // ed
                                        public final void w(hd hdVar2, int i2) {
                                            byte b3 = b;
                                            hd[] hdVarArr2 = hdVarArr;
                                            bh2 bh2Var2 = bh2Var;
                                            zec zecVar2 = zecVar;
                                            switch (b3) {
                                                case 0:
                                                    zecVar2.a(Boolean.TRUE, Boolean.valueOf(bh2Var2.b()));
                                                    hd hdVar3 = hdVarArr2[0];
                                                    if (hdVar3 != null) {
                                                        hdVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    zecVar2.a(Boolean.FALSE, Boolean.valueOf(bh2Var2.b()));
                                                    hd hdVar4 = hdVarArr2[0];
                                                    if (hdVar4 != null) {
                                                        hdVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    hdVarArr[0] = alertDialog$Builder.o();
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
                            /* JADX WARN: Type inference failed for: r8v8, types: [ed, java.lang.String, kqb] */
                            /* JADX WARN: Type inference failed for: r8v9 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                bh2[] bh2VarArr;
                                bh2 bh2Var;
                                ?? r8;
                                if (eVar == null) {
                                    return;
                                }
                                Context context = eVar.getContext();
                                bh2[] bh2VarArr2 = new bh2[1];
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                cj cjVar = new cj(context, null);
                                ep7.i(cjVar);
                                nrb.X(cjVar, pqb.j5, null);
                                nrb.G(cjVar, pqb.Xc, null);
                                cjVar.setTextSize(1, 16.0f);
                                cjVar.setGravity((sc6.a0 ? 5 : 3) | 48);
                                dj djVar = new dj(context, bh2VarArr2);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.H = (byte) 6;
                                alertDialog$Builder.n(djVar);
                                rb0 rb0Var = new rb0((kqb) null);
                                rb0Var.s(gl.M(18.0f));
                                de0 de0Var = new de0(context);
                                de0Var.setRoundRadius(gl.M(20.0f));
                                djVar.addView(de0Var, que.d(40, 40.0f, (sc6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                qoa qoaVar = new qoa(context);
                                nrb.W(qoaVar, pqb.E8, null);
                                qoaVar.setTextSize(20);
                                qoaVar.setTypeface(gl.o());
                                qoaVar.setGravity((sc6.a0 ? 5 : 3) | 16);
                                qoaVar.setEllipsizeByGradient(true);
                                qoaVar.l(user.first_name, false);
                                if (user.scam) {
                                    qoaVar.i(pqb.f1);
                                } else if (user.fake) {
                                    qoaVar.i(pqb.g1);
                                } else if (user.verified) {
                                    Drawable e = b00.e(context, R.drawable.verified_area);
                                    int i = pqb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    nrb.x(qoaVar, e, i, null, mode);
                                    Drawable e2 = b00.e(context, R.drawable.verified_check);
                                    bh2VarArr = bh2VarArr2;
                                    nrb.x(qoaVar, e2, pqb.A9, null, mode);
                                    qoaVar.i(new in2(e, e2));
                                    TextView textView = new TextView(context);
                                    nrb.X(textView, pqb.m5, null);
                                    byte b = 1;
                                    km8.w(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((!sc6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new rd(user, eVar, alertDialog$Builder, b));
                                    SpannableString valueOf = SpannableString.valueOf(sc6.M0(2131748081, null).concat("  "));
                                    fn2 fn2Var = new fn2(R.drawable.attach_arrow_right, 0);
                                    fn2Var.n = 1;
                                    fn2Var.c(gl.M(10.0f));
                                    valueOf.setSpan(fn2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = sc6.a0;
                                    djVar.addView(qoaVar, que.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                    boolean z2 = sc6.a0;
                                    djVar.addView(textView, que.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    djVar.addView(cjVar, que.d(-2, -2.0f, (!sc6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    bh2Var = new bh2(1, eVar.getResourceProvider(), context);
                                    bh2VarArr[0] = bh2Var;
                                    if (!bh2Var.I) {
                                        ve1 ve1Var = bh2Var.c;
                                        ve1Var.setLines(3);
                                        ve1Var.setMaxLines(3);
                                        ve1Var.setSingleLine(false);
                                    }
                                    bh2VarArr[0].setBackgroundDrawable(pqb.L0(false));
                                    bh2VarArr[0].e(gl.T2(sc6.a0(null, null, 2131747499, cec.r(user))), "", true, false, false);
                                    bh2VarArr[0].setPadding(!sc6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, !sc6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                    bh2VarArr[0].c(true, false);
                                    djVar.addView(bh2VarArr[0], que.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    bh2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 8));
                                    if (cec.B(user)) {
                                        r8 = 0;
                                        rb0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        rb0Var.q(user);
                                        de0Var.g(user, rb0Var);
                                    } else {
                                        rb0Var.p = 0.8f;
                                        rb0Var.f(12);
                                        r8 = 0;
                                        de0Var.n(null, null, rb0Var, user);
                                    }
                                    alertDialog$Builder.j(sc6.M0(2131744564, r8), new sd(runnable, (byte) 2));
                                    alertDialog$Builder.g(sc6.M0(2131752562, r8), r8);
                                    eVar.showDialog(hdVar);
                                    cjVar.setText(gl.O2(sc6.M0(2131752869, r8), -1, 0, new ud(hdVar, context, (byte) 1), r8));
                                }
                                bh2VarArr = bh2VarArr2;
                                TextView textView2 = new TextView(context);
                                nrb.X(textView2, pqb.m5, null);
                                byte b2 = 1;
                                km8.w(textView2, 1, 14.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setGravity((!sc6.a0 ? 5 : 3) | 16);
                                textView2.setEllipsize(TextUtils.TruncateAt.END);
                                textView2.setOnClickListener(new rd(user, eVar, alertDialog$Builder, b2));
                                SpannableString valueOf2 = SpannableString.valueOf(sc6.M0(2131748081, null).concat("  "));
                                fn2 fn2Var2 = new fn2(R.drawable.attach_arrow_right, 0);
                                fn2Var2.n = 1;
                                fn2Var2.c(gl.M(10.0f));
                                valueOf2.setSpan(fn2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                textView2.setText(valueOf2);
                                boolean z3 = sc6.a0;
                                djVar.addView(qoaVar, que.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                boolean z22 = sc6.a0;
                                djVar.addView(textView2, que.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                djVar.addView(cjVar, que.d(-2, -2.0f, (!sc6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                atomicBoolean.set(true);
                                bh2Var = new bh2(1, eVar.getResourceProvider(), context);
                                bh2VarArr[0] = bh2Var;
                                if (!bh2Var.I) {
                                }
                                bh2VarArr[0].setBackgroundDrawable(pqb.L0(false));
                                bh2VarArr[0].e(gl.T2(sc6.a0(null, null, 2131747499, cec.r(user))), "", true, false, false);
                                bh2VarArr[0].setPadding(!sc6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, !sc6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                bh2VarArr[0].c(true, false);
                                djVar.addView(bh2VarArr[0], que.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                bh2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 8));
                                if (cec.B(user)) {
                                }
                                alertDialog$Builder.j(sc6.M0(2131744564, r8), new sd(runnable, (byte) 2));
                                alertDialog$Builder.g(sc6.M0(2131752562, r8), r8);
                                eVar.showDialog(hdVar);
                                cjVar.setText(gl.O2(sc6.M0(2131752869, r8), -1, 0, new ud(hdVar, context, (byte) 1), r8));
                            }

                            public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, m01 m01Var, TLRPC.WebPage webPage, kqb kqbVar) {
                                if (gl.D1(context)) {
                                    String scheme = str == null ? null : Uri.parse(str).getScheme();
                                    if (n01.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                        n01.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), m01Var, null, false, true, false, false);
                                        return;
                                    }
                                    String d = n01.d(str, z);
                                    af2 af2Var = new af2(context, str, j, z2, m01Var);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                                    String M0 = sc6.M0(2131747498, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(d);
                                    textView.setTextSize(1, 14.0f);
                                    int i = pqb.j5;
                                    nrb.X(textView, i, kqbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(gl.M(14.0f), gl.M(12.0f), gl.M(14.0f), gl.M(12.0f));
                                    ShapeDrawable b0 = pqb.b0(gl.M(22.0f), pqb.p1(0.06f, pqb.v0(i, kqbVar)));
                                    jrb K = nrb.K(0.06f, i);
                                    textView.setBackground(b0);
                                    nrb.j(textView, b0, K, null, kqbVar);
                                    LinearLayout j2 = ck9.j(context, 1);
                                    j2.addView(textView, que.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    int i2 = v0d.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        v0d v0dVar = new v0d(context, kqbVar);
                                        v0dVar.setWebPage(webPage);
                                        j2.addView(v0dVar, que.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.n(j2);
                                    hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
                                    alertDialog$Builder.j(sc6.M0(2131747536, null), new m0(af2Var, (byte) 16));
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r5v17 */
                            /* JADX WARN: Type inference failed for: r5v18, types: [ed, java.lang.String, kqb] */
                            /* JADX WARN: Type inference failed for: r5v21 */
                            public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                ?? r5;
                                Context context = eVar.getContext();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                yi yiVar = new yi(context, null);
                                ep7.i(yiVar);
                                nrb.X(yiVar, pqb.j5, null);
                                nrb.G(yiVar, pqb.Xc, null);
                                yiVar.setTextSize(1, 16.0f);
                                yiVar.setGravity((sc6.a0 ? 5 : 3) | 48);
                                FrameLayout frameLayout = new FrameLayout(context);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.H = (byte) 6;
                                alertDialog$Builder.n(frameLayout);
                                rb0 rb0Var = new rb0((kqb) null);
                                rb0Var.s(gl.M(18.0f));
                                de0 de0Var = new de0(context);
                                de0Var.setRoundRadius(gl.M(20.0f));
                                frameLayout.addView(de0Var, que.d(40, 40.0f, (sc6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                qoa qoaVar = new qoa(context);
                                nrb.W(qoaVar, pqb.E8, null);
                                qoaVar.setTextSize(20);
                                qoaVar.setTypeface(gl.o());
                                qoaVar.setGravity((sc6.a0 ? 5 : 3) | 16);
                                qoaVar.setEllipsizeByGradient(true);
                                qoaVar.l(user.first_name, false);
                                if (user.scam) {
                                    qoaVar.i(pqb.f1);
                                } else if (user.fake) {
                                    qoaVar.i(pqb.g1);
                                } else if (user.verified) {
                                    Drawable e = b00.e(context, R.drawable.verified_area);
                                    int i = pqb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    nrb.x(qoaVar, e, i, null, mode);
                                    Drawable e2 = b00.e(context, R.drawable.verified_check);
                                    nrb.x(qoaVar, e2, pqb.A9, null, mode);
                                    qoaVar.i(new in2(e, e2));
                                }
                                TextView textView = new TextView(context);
                                nrb.X(textView, pqb.m5, null);
                                km8.w(textView, 1, 14.0f, 1, 1);
                                textView.setSingleLine(true);
                                textView.setGravity((sc6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setOnClickListener(new rd(user, eVar, alertDialog$Builder, (byte) 0));
                                SpannableString valueOf = SpannableString.valueOf(sc6.M0(2131748081, null).concat("  "));
                                fn2 fn2Var = new fn2(R.drawable.attach_arrow_right, 0);
                                fn2Var.n = 1;
                                fn2Var.c(gl.M(10.0f));
                                valueOf.setSpan(fn2Var, valueOf.length() - 1, valueOf.length(), 33);
                                textView.setText(valueOf);
                                boolean z = sc6.a0;
                                frameLayout.addView(qoaVar, que.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                boolean z2 = sc6.a0;
                                frameLayout.addView(textView, que.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(yiVar, que.d(-2, -2.0f, (sc6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                if (cec.B(user)) {
                                    rb0Var.p = 0.8f;
                                    rb0Var.f(12);
                                    r5 = 0;
                                    de0Var.n(null, null, rb0Var, user);
                                } else {
                                    r5 = 0;
                                    rb0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    rb0Var.q(user);
                                    de0Var.g(user, rb0Var);
                                }
                                byte b = 0;
                                alertDialog$Builder.j(sc6.M0(2131744564, r5), new sd(runnable, b));
                                alertDialog$Builder.g(sc6.M0(2131752562, r5), r5);
                                eVar.showDialog(hdVar, false, new td(runnable2, b));
                                yiVar.setText(gl.O2(sc6.M0(2131752869, r5), -1, 0, new ud(hdVar, context, b), r5));
                            }

                            public static void n0(e eVar, String str, boolean z, boolean z2) {
                                o0(eVar, str, z, true, z2, false, null, null, null);
                            }

                            public static wbd o(Activity activity, lg7 lg7Var, kqb kqbVar) {
                                if (activity == null) {
                                    return null;
                                }
                                wbd wbdVar = new wbd(activity, kqbVar);
                                ((nx0) wbdVar.b).w0 = false;
                                cs7 cs7Var = new cs7(activity, kqbVar);
                                cs7Var.setTextOffset(gl.M(10.0f));
                                cs7Var.setItemCount(5);
                                cs7 cs7Var2 = new cs7(activity, kqbVar);
                                cs7Var2.setItemCount(5);
                                cs7Var2.setTextOffset(-gl.M(10.0f));
                                cs7 cs7Var3 = new cs7(activity, kqbVar);
                                cs7Var3.setItemCount(5);
                                cs7Var3.setTextOffset(-gl.M(24.0f));
                                zh zhVar = new zh(activity, cs7Var, cs7Var2, cs7Var3, (byte) 6);
                                zhVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(activity);
                                zhVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(activity);
                                textView.setText(sc6.M0(2131752089, null));
                                me4.w(textView, pqb.j5, kqbVar, 1, 20.0f);
                                frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 10));
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                zhVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                System.currentTimeMillis();
                                wb wbVar = new wb(activity, (byte) 7);
                                linearLayout.addView(cs7Var, que.l(0.25f, 0, ep7.s4));
                                cs7Var.setMinValue(1);
                                cs7Var.setMaxValue(31);
                                cs7Var.setWrapSelectorWheel(false);
                                cs7Var.setFormatter(new ag((byte) 11));
                                qf qfVar = new qf(cs7Var, cs7Var2, cs7Var3, (byte) 2);
                                cs7Var.setOnValueChangedListener(qfVar);
                                cs7Var2.setMinValue(0);
                                cs7Var2.setMaxValue(11);
                                cs7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(cs7Var2, que.l(0.5f, 0, ep7.s4));
                                cs7Var2.setFormatter(new ag((byte) 12));
                                cs7Var2.setOnValueChangedListener(qfVar);
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(1375315200000L);
                                int i = calendar.get(1);
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(1);
                                cs7Var3.setMinValue(i);
                                cs7Var3.setMaxValue(i2);
                                cs7Var3.setWrapSelectorWheel(false);
                                cs7Var3.setFormatter(new ag((byte) 13));
                                linearLayout.addView(cs7Var3, que.l(0.25f, 0, ep7.s4));
                                cs7Var3.setOnValueChangedListener(qfVar);
                                cs7Var.setValue(31);
                                cs7Var2.setValue(12);
                                cs7Var3.setValue(i2);
                                b(cs7Var, cs7Var2, cs7Var3);
                                wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                wbVar.setGravity(17);
                                nrb.X(wbVar, pqb.Ji, kqbVar);
                                wbVar.setTextSize(1, 14.0f);
                                wbVar.setTypeface(gl.o());
                                wbVar.setText(sc6.M0(2131748811, null));
                                int M = gl.M(8.0f);
                                int i3 = pqb.Fi;
                                int v0 = pqb.v0(i3, kqbVar);
                                int i4 = pqb.Hi;
                                int v02 = pqb.v0(i4, kqbVar);
                                hf0 i0 = pqb.i0(M, M, M, M, v0, v02, v02);
                                jrb M2 = nrb.M(i3);
                                jrb M3 = nrb.M(i4);
                                wbVar.setBackground(i0);
                                nrb.j(wbVar, i0, M2, M3, kqbVar);
                                zhVar.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 16));
                                wbVar.setOnClickListener(new wf(cs7Var, cs7Var2, cs7Var3, calendar, lg7Var, wbdVar, (byte) 2));
                                ((nx0) wbdVar.b).O = zhVar;
                                return wbdVar;
                            }

                            public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, m01 m01Var, TLRPC.WebPage webPage, kqb kqbVar) {
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof cv1 ? ((cv1) eVar).x8 : 0L, m01Var, webPage, kqbVar);
                            }

                            public static void p(e eVar, TLRPC.User user, boolean z) {
                                String M0;
                                String a0;
                                if (eVar.getParentActivity() == null || user == null || cec.z(user) || pdc.h(eVar.getCurrentAccount()).e() == user.id) {
                                    return;
                                }
                                eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                FrameLayout frameLayout = new FrameLayout(parentActivity);
                                byte b = 0;
                                if (z) {
                                    M0 = sc6.M0(2131743256, null);
                                    a0 = sc6.a0("VideoCallAlert", null, 2131743257, cec.r(user));
                                } else {
                                    M0 = sc6.M0(2131752604, null);
                                    a0 = sc6.a0("CallAlert", null, 2131752605, cec.r(user));
                                }
                                uh uhVar = new uh(parentActivity);
                                ep7.i(uhVar);
                                nrb.X(uhVar, pqb.j5, null);
                                uhVar.setTextSize(1, 16.0f);
                                uhVar.setGravity((sc6.a0 ? 5 : 3) | 48);
                                uhVar.setText(gl.T2(a0));
                                rb0 rb0Var = new rb0((kqb) null);
                                rb0Var.s(gl.M(12.0f));
                                rb0Var.p = 1.0f;
                                eVar.getCurrentAccount();
                                rb0Var.q(user);
                                de0 de0Var = new de0(parentActivity);
                                de0Var.setRoundRadius(gl.M(20.0f));
                                de0Var.g(user, rb0Var);
                                frameLayout.addView(de0Var, que.d(40, 40.0f, (sc6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                TextView textView = new TextView(parentActivity);
                                me4.w(textView, pqb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((sc6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(M0);
                                boolean z2 = sc6.a0;
                                frameLayout.addView(textView, que.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(uhVar, que.d(-2, -2.0f, (sc6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(sc6.M0(2131752607, null), new ah(eVar, user, z, b));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                eVar.showDialog(alertDialog$Builder.a);
                            }

                            public static void p0(Activity activity, int i, Runnable runnable, boolean z, kqb kqbVar) {
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                int i2 = ce7.s1(i).g3;
                                if ((i2 & 1) != 0) {
                                    b00.s(null, 2131748432, arrayList, 0, arrayList2);
                                }
                                if ((i2 & 2) != 0) {
                                    b00.s(null, 2131748434, arrayList, 1, arrayList2);
                                }
                                if ((i2 & 4) != 0) {
                                    b00.s(null, 2131748430, arrayList, 3, arrayList2);
                                }
                                arrayList.add(sc6.M0(2131748433, null));
                                byte b = 2;
                                arrayList2.add(2);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
                                alertDialog$Builder.a.S = sc6.M0(2131748431, null);
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(1);
                                alertDialog$Builder.n(linearLayout);
                                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                    r49 r49Var = new r49(activity, kqbVar);
                                    r49Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                                    r49Var.setTag(Integer.valueOf(i3));
                                    a(r49Var, pqb.g7, pqb.E5, null);
                                    r49Var.b((CharSequence) arrayList.get(i3), kha.l0 == ((Integer) arrayList2.get(i3)).intValue());
                                    int i4 = pqb.i6;
                                    hf0 f0 = pqb.f0(pqb.w0(null, i4, false), 2, -1);
                                    jrb M = nrb.M(i4);
                                    r49Var.setBackground(f0);
                                    nrb.j(r49Var, f0, null, M, null);
                                    linearLayout.addView(r49Var);
                                    r49Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, b));
                                }
                                if (!z) {
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                }
                                hd o = alertDialog$Builder.o();
                                if (z) {
                                    o.setCanceledOnTouchOutside(false);
                                }
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                            
                                if (fd2.p0(r35) == false) goto L60;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                            
                                r8 = new bh2(1, r38, r6);
                                r11[0] = r8;
                                r8.setBackgroundDrawable(pqb.L0(false));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                            
                                if (r35 == null) goto L63;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                            
                                r11[0].e(sc6.M0(2131751481, null), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                            
                                r2 = r11[0];
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                            
                                if (sc6.a0 == false) goto L67;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                            
                                r4 = gl.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                            
                                if (sc6.a0 == false) goto L72;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                            
                                r5 = gl.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                            
                                r2.setPadding(r4, 0, r5, 0);
                                r15.addView(r11[0], que.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                r11[0].c(false, false);
                                r11[0].setOnClickListener(new ce(r1, 2));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
                            
                                r5 = gl.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
                            
                                r4 = gl.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:66:0x01bf, code lost:
                            
                                r11[0].e(sc6.a0("DeleteMessagesOptionAlso", null, 2131751482, cec.k(r34, true)), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                            
                                if (fd2.p0(r35) == false) goto L60;
                             */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, jg7 jg7Var, kqb kqbVar) {
                                boolean z2;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (user == null && chat == null) {
                                    return;
                                }
                                int currentAccount = eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, parentActivity);
                                long e = pdc.h(currentAccount).e();
                                bh2[] bh2VarArr = new bh2[1];
                                sh shVar = new sh(parentActivity);
                                ep7.i(shVar);
                                nrb.X(shVar, pqb.j5, null);
                                shVar.setTextSize(1, 16.0f);
                                shVar.setGravity((sc6.a0 ? 5 : 3) | 48);
                                th thVar = new th(parentActivity, bh2VarArr);
                                alertDialog$Builder.n(thVar);
                                TextView textView = new TextView(parentActivity);
                                me4.w(textView, pqb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((sc6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                thVar.addView(textView, que.d(-1, -2.0f, (sc6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                thVar.addView(shVar, que.d(-2, -2.0f, (sc6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                if (i == -1) {
                                    textView.setText(sc6.a0("ClearHistory", null, 2131752046, new Object[0]));
                                    if (user != null) {
                                        shVar.setText(gl.T2(sc6.a0("AreYouSureClearHistoryWithUser", null, 2131754092, cec.r(user))));
                                    } else if (z) {
                                        if (fd2.V(chat)) {
                                            shVar.setText(gl.T2(sc6.a0("AreYouSureClearHistoryWithChannel", null, 2131754095, chat.title)));
                                            z2 = false;
                                        } else {
                                            shVar.setText(gl.T2(sc6.a0("AreYouSureClearHistoryWithChat", null, 2131754094, chat.title)));
                                        }
                                    } else if (chat.megagroup) {
                                        shVar.setText(sc6.M0(2131754097, null));
                                    } else {
                                        shVar.setText(sc6.M0(2131754099, null));
                                    }
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    textView.setText(sc6.G(i, "DeleteDays", new Object[0]));
                                    shVar.setText(sc6.M0(2131751492, null));
                                }
                                boolean[] zArr = new boolean[1];
                                zArr[z2 ? 1 : 0] = z2;
                                if (chat != null && z && fd2.t0(chat)) {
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
                                        if (!fd2.t0(chat)) {
                                            if (!fd2.V(chat)) {
                                            }
                                        }
                                    }
                                }
                                CharSequence M0 = sc6.M0(2131751555, null);
                                if (chat != null && z && fd2.t0(chat) && !fd2.V(chat)) {
                                    M0 = sc6.M0(2131752048, null);
                                }
                                alertDialog$Builder.j(M0, new o(jg7Var, zArr, (byte) 10));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                hd hdVar = alertDialog$Builder.a;
                                eVar.showDialog(hdVar);
                                TextView textView2 = (TextView) hdVar.c(-1);
                                if (textView2 != null) {
                                    nrb.X(textView2, pqb.q7, null);
                                }
                            }

                            public static void q0(int i, kqb kqbVar, e eVar) {
                                if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, eVar.getParentActivity());
                                String M0 = sc6.M0(2131743563, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                if (i == 1) {
                                    hdVar.U = sc6.M0(2131751044, null);
                                } else if (i == 2) {
                                    hdVar.U = sc6.M0(2131751056, null);
                                } else if (i == 3) {
                                    hdVar.U = sc6.M0(2131751050, null);
                                } else if (i == 4) {
                                    hdVar.U = sc6.M0(2131751043, null);
                                } else if (i == 5) {
                                    hdVar.U = sc6.M0(2131751055, null);
                                } else if (i == 6) {
                                    hdVar.U = sc6.M0(2131751049, null);
                                } else if (i == 7) {
                                    hdVar.U = sc6.M0(2131751047, null);
                                } else if (i == 8) {
                                    hdVar.U = sc6.M0(2131751048, null);
                                } else if (i == 9) {
                                    hdVar.U = sc6.M0(2131751039, null);
                                } else if (i == 10) {
                                    hdVar.U = sc6.M0(2131751051, null);
                                } else if (i == 11) {
                                    hdVar.U = sc6.M0(2131751040, null);
                                } else if (i == 12) {
                                    hdVar.U = sc6.M0(2131751052, null);
                                } else if (i == 13) {
                                    hdVar.U = sc6.M0(2131751037, null);
                                } else if (i == 14) {
                                    hdVar.U = sc6.M0(2131751038, null);
                                } else if (i == 15) {
                                    hdVar.U = sc6.M0(2131751045, null);
                                } else if (i == 16) {
                                    hdVar.U = sc6.M0(2131751046, null);
                                } else if (i == 17) {
                                    hdVar.U = sc6.M0(2131751057, null);
                                } else if (i == 18) {
                                    hdVar.U = sc6.M0(2131751058, null);
                                } else if (i == 19) {
                                    hdVar.U = sc6.M0(2131751053, null);
                                } else if (i == 20) {
                                    hdVar.U = sc6.M0(2131751054, null);
                                } else if (i == 21) {
                                    hdVar.U = sc6.M0(2131751041, null);
                                } else if (i == 22) {
                                    hdVar.U = sc6.M0(2131751042, null);
                                }
                                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                                eVar.showDialog(hdVar, true, null);
                            }

                            public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, jg7 jg7Var) {
                                s(eVar, z, false, chat, user, z2, z3, z4, z5, jg7Var, eVar != null ? eVar.getResourceProvider() : null);
                            }

                            public static hd r0(e eVar, String str, String str2, kqb kqbVar) {
                                if (eVar == null) {
                                    eVar = LaunchActivity.S();
                                }
                                if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                    return null;
                                }
                                hd hdVar = L(eVar.getParentActivity(), str, str2, null, null, kqbVar).a;
                                eVar.showDialog(hdVar);
                                return hdVar;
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
                            public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final jg7 jg7Var, final kqb kqbVar) {
                                long j;
                                boolean z7;
                                rb0 rb0Var;
                                TLRPC.Chat chat2;
                                bh2[] bh2VarArr;
                                oh ohVar;
                                ArrayList arrayList;
                                hd hdVar;
                                rb0 rb0Var2;
                                float f;
                                float f2;
                                boolean z8;
                                rb0 rb0Var3;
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
                                final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, parentActivity);
                                long e = pdc.h(currentAccount).e();
                                bh2[] bh2VarArr2 = new bh2[1];
                                oh ohVar2 = new oh(parentActivity);
                                ep7.i(ohVar2);
                                nrb.X(ohVar2, pqb.j5, null);
                                ohVar2.setTextSize(1, 16.0f);
                                ohVar2.setGravity((sc6.a0 ? 5 : 3) | 48);
                                if (!z6 && fd2.T(chat) && fd2.t0(chat)) {
                                    j = e;
                                    z7 = true;
                                } else {
                                    j = e;
                                    z7 = false;
                                }
                                ph phVar = new ph(parentActivity, bh2VarArr2);
                                hd hdVar2 = alertDialog$Builder.a;
                                hdVar2.H = (byte) 6;
                                alertDialog$Builder.n(phVar);
                                rb0 rb0Var4 = new rb0((kqb) null);
                                rb0Var4.s(gl.M(18.0f));
                                de0 de0Var = new de0(parentActivity);
                                de0Var.setRoundRadius(gl.M(15.0f));
                                phVar.addView(de0Var, que.d(30, 30.0f, (sc6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                hn hnVar = new hn(parentActivity, false, false, false);
                                nrb.U(hnVar, pqb.E8, null);
                                hnVar.setTextSize(gl.M(20.0f));
                                hnVar.setTypeface(gl.o());
                                hnVar.setGravity((sc6.a0 ? 5 : 3) | 16);
                                hnVar.setEllipsizeByGradient(true);
                                final boolean z11 = z7;
                                if (z) {
                                    if (z7) {
                                        hnVar.setText(sc6.M0(2131752045, null));
                                    } else {
                                        hnVar.setText(sc6.M0(2131752046, null));
                                    }
                                } else if (chat == null) {
                                    hnVar.setText(sc6.M0(2131751510, null));
                                } else if (fd2.Y(chat)) {
                                    hnVar.setText(sc6.M0(2131751891, null));
                                } else if (!fd2.T(chat)) {
                                    hnVar.setText(sc6.M0(2131748737, null));
                                } else if (chat.monoforum) {
                                    hnVar.setText(sc6.M0(2131748741, null));
                                } else if (chat.megagroup) {
                                    hnVar.setText(sc6.M0(2131748737, null));
                                } else {
                                    hnVar.setText(sc6.M0(2131748750, null));
                                }
                                boolean z12 = sc6.a0;
                                phVar.addView(hnVar, que.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                phVar.addView(ohVar2, que.d(-2, -2.0f, (sc6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                if (fd2.p0(chat)) {
                                    rb0Var = rb0Var4;
                                    chat2 = eVar.getMessagesController().u1(chat.id);
                                } else {
                                    rb0Var = rb0Var4;
                                    chat2 = null;
                                }
                                boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && ce7.s1(currentAccount).V2) && (user != null ? ce7.s1(currentAccount).U2 : ce7.s1(currentAccount).T2) == Integer.MAX_VALUE;
                                final boolean[] zArr = new boolean[1];
                                if (user != null) {
                                    bh2VarArr = bh2VarArr2;
                                    ohVar = ohVar2;
                                    arrayList = (ArrayList) ce7.s1(currentAccount).S.f(user.id);
                                } else {
                                    bh2VarArr = bh2VarArr2;
                                    ohVar = ohVar2;
                                    arrayList = null;
                                }
                                boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((y57) arrayList.get(0)).k == null || (!(((y57) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((y57) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                if (user != null) {
                                    f = 10.0f;
                                    if (user.bot) {
                                        rb0Var2 = rb0Var;
                                        f2 = 8.0f;
                                        if (user.id != 489000) {
                                            bh2 bh2Var = new bh2(1, kqbVar, parentActivity);
                                            bh2VarArr[0] = bh2Var;
                                            bh2Var.setBackground(pqb.L0(false));
                                            bh2VarArr[0].e(sc6.M0(2131753679, null), "", false, false, false);
                                            hdVar = hdVar2;
                                            bh2VarArr[0].setPadding(sc6.a0 ? gl.M(16.0f) : gl.M(8.0f), gl.M(10.0f), sc6.a0 ? gl.M(8.0f) : gl.M(16.0f), gl.M(10.0f));
                                            bh2 bh2Var2 = bh2VarArr[0];
                                            zArr[0] = true;
                                            bh2Var2.c(true, false);
                                            bh2VarArr[0].setMultiline(true);
                                            phVar.addView(bh2VarArr[0], que.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            bh2VarArr[0].setOnClickListener(new ce(zArr, (byte) 1));
                                            rb0Var3 = rb0Var2;
                                            z9 = false;
                                            if (user == null) {
                                                rb0 rb0Var5 = rb0Var3;
                                                if (cec.B(user)) {
                                                    rb0Var5.p = 0.6f;
                                                    rb0Var5.f(12);
                                                    de0Var.n(null, null, rb0Var5, user);
                                                } else if (user.id == j) {
                                                    rb0Var5.p = 0.6f;
                                                    rb0Var5.f(1);
                                                    de0Var.n(null, null, rb0Var5, user);
                                                } else {
                                                    rb0Var5.p = 1.0f;
                                                    eVar.getCurrentAccount();
                                                    rb0Var5.q(user);
                                                    de0Var.g(user, rb0Var5);
                                                }
                                            } else {
                                                rb0 rb0Var6 = rb0Var3;
                                                eVar.getCurrentAccount();
                                                rb0Var6.p(chat2 != null ? chat2 : chat);
                                                de0Var.g(chat2 != null ? chat2 : chat, rb0Var6);
                                            }
                                            if (z2) {
                                                oh ohVar3 = ohVar;
                                                if (!z) {
                                                    str = null;
                                                    if (user != null) {
                                                        if (z3) {
                                                            ohVar3.setText(gl.T2(sc6.a0(null, null, 2131754072, cec.r(user))));
                                                        } else if (user.id == j) {
                                                            ohVar3.setText(gl.T2(sc6.M0(2131754075, null)));
                                                            str = null;
                                                        } else if (!user.bot || user.support) {
                                                            str = null;
                                                            ohVar3.setText(gl.T2(sc6.a0(null, null, 2131754071, cec.r(user))));
                                                        } else {
                                                            str = null;
                                                            ohVar3.setText(gl.T2(sc6.a0(null, null, 2131754073, cec.r(user))));
                                                        }
                                                    } else if (fd2.T(chat)) {
                                                        String a0 = chat2 != null ? sc6.a0(null, null, 2131748092, chat2.title) : chat.title;
                                                        if (chat.megagroup) {
                                                            ohVar3.setText(gl.T2(sc6.a0(null, null, 2131748389, a0)));
                                                        } else {
                                                            ohVar3.setText(gl.T2(sc6.a0(null, null, 2131752353, a0)));
                                                        }
                                                    } else {
                                                        ohVar3.setText(gl.T2(sc6.a0(null, null, 2131754089, chat.title)));
                                                    }
                                                } else if (user == null) {
                                                    String a02 = chat2 != null ? sc6.a0(null, null, 2131748092, chat2.title) : chat.title;
                                                    if (!fd2.T(chat) || (chat.megagroup && !fd2.t0(chat))) {
                                                        str = null;
                                                        ohVar3.setText(gl.T2(sc6.a0(null, null, 2131754094, a02)));
                                                    } else if (chat.megagroup) {
                                                        str = null;
                                                        ohVar3.setText(sc6.M0(2131754097, null));
                                                    } else {
                                                        str = null;
                                                        ohVar3.setText(sc6.M0(2131754099, null));
                                                    }
                                                } else if (z3) {
                                                    str = null;
                                                    ohVar3.setText(gl.T2(sc6.a0(null, null, 2131754093, cec.r(user))));
                                                } else {
                                                    str = null;
                                                    if (user.id == j) {
                                                        ohVar3.setText(gl.T2(sc6.M0(2131754096, null)));
                                                    } else {
                                                        ohVar3.setText(gl.T2(sc6.a0(null, null, 2131754092, cec.r(user))));
                                                    }
                                                }
                                            } else if (cec.D(user)) {
                                                str = null;
                                                ohVar.setText(gl.T2(sc6.M0(2131751538, null)));
                                            } else {
                                                oh ohVar4 = ohVar;
                                                str = null;
                                                if (chat == null || !fd2.V(chat)) {
                                                    ohVar4.setText(gl.T2(sc6.M0(2131751542, null)));
                                                    str = null;
                                                } else {
                                                    ohVar4.setText(gl.T2(sc6.M0(2131751541, null)));
                                                }
                                            }
                                            if (!z2) {
                                                M0 = sc6.M0(2131751547, str);
                                            } else if (z) {
                                                M0 = z11 ? sc6.M0(2131752045, str) : sc6.M0(2131752047, str);
                                            } else if (z9 && zArr[0]) {
                                                M0 = sc6.M0(fd2.V(chat) ? 2131752388 : 2131751487, str);
                                            } else {
                                                M0 = fd2.T(chat) ? chat.monoforum ? sc6.M0(2131748741, str) : chat.megagroup ? sc6.M0(2131748736, str) : sc6.M0(2131748748, str) : sc6.M0(2131751510, str);
                                            }
                                            hd hdVar3 = hdVar;
                                            alertDialog$Builder.j(M0, new ed() { // from class: lg
                                                @Override // ed
                                                public final void w(hd hdVar4, int i) {
                                                    boolean z15 = z11;
                                                    final boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final jg7 jg7Var2 = jg7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = cec.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final kqb kqbVar2 = kqbVar;
                                                        if (D) {
                                                            ij.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, jg7Var2, kqbVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            rg7 a03 = rg7.a0(eVar2.getCurrentAccount());
                                                            a03.a.c(new sf7(a03, user2.id, new lg7() { // from class: ee
                                                                @Override // lg7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    jg7 jg7Var3 = jg7Var2;
                                                                    if (i2 < 50) {
                                                                        jg7Var3.A(zArr3[0]);
                                                                    } else {
                                                                        ij.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, jg7Var3, kqbVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (fd2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            final m01 g = alertDialog$Builder.a.g(-1, true, true);
                                                            g.d();
                                                            TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                            tL_channels_getFutureCreatorAfterLeave.channel = ce7.i1(chat3);
                                                            final int i2 = currentAccount;
                                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                            hc hcVar = new hc((byte) 0);
                                                            final Activity activity = parentActivity;
                                                            connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, hcVar, new zec() { // from class: fe
                                                                @Override // zec
                                                                public final void a(Object obj, Object obj2) {
                                                                    TLRPC.User user3 = (TLRPC.User) obj;
                                                                    m01.this.c(false);
                                                                    TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                    jg7 jg7Var3 = jg7Var2;
                                                                    if (user4 == null) {
                                                                        jg7Var3.A(z16 || zArr2[0]);
                                                                        return;
                                                                    }
                                                                    Activity activity2 = activity;
                                                                    TLRPC.Chat chat4 = chat3;
                                                                    se seVar = new se(activity2, chat4, user4, i2, jg7Var3, kqbVar2, (byte) 0);
                                                                    te teVar = new te(jg7Var3, (byte) 0);
                                                                    e eVar3 = eVar2;
                                                                    if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                        return;
                                                                    }
                                                                    Context context = eVar3.getContext();
                                                                    TLRPC.User f3 = pdc.h(eVar3.getCurrentAccount()).f();
                                                                    boolean V = fd2.V(chat4);
                                                                    FrameLayout frameLayout = new FrameLayout(context);
                                                                    frameLayout.setClipToPadding(false);
                                                                    frameLayout.setClipChildren(false);
                                                                    de0 de0Var2 = new de0(context);
                                                                    rb0 rb0Var7 = new rb0((kqb) null);
                                                                    rb0Var7.q(f3);
                                                                    de0Var2.setRoundRadius(gl.M(30.0f));
                                                                    de0Var2.g(f3, rb0Var7);
                                                                    frameLayout.addView(de0Var2, que.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                    ImageView imageView = new ImageView(context);
                                                                    imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                    nrb.s(imageView, pqb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                    frameLayout.addView(imageView, que.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                    qh qhVar = new qh(context);
                                                                    rb0 rb0Var8 = new rb0((kqb) null);
                                                                    rb0Var8.q(user4);
                                                                    qhVar.setRoundRadius(gl.M(30.0f));
                                                                    qhVar.g(user4, rb0Var8);
                                                                    frameLayout.addView(qhVar, que.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                    de0 de0Var3 = new de0(context);
                                                                    rb0 rb0Var9 = new rb0((kqb) null);
                                                                    rb0Var9.p(chat4);
                                                                    de0Var3.setRoundRadius(gl.M(12.0f));
                                                                    de0Var3.g(chat4, rb0Var9);
                                                                    frameLayout.addView(de0Var3, que.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                    hd hdVar5 = alertDialog$Builder2.a;
                                                                    hdVar5.P0 = -1.0f;
                                                                    hdVar5.W = frameLayout;
                                                                    hdVar5.S = sc6.M0(V ? 2131748746 : 2131748738, null);
                                                                    hdVar5.U = gl.T2(sc6.a0(null, null, V ? 2131748747 : 2131748739, cec.r(user4), chat4.title));
                                                                    alertDialog$Builder2.g(sc6.M0(2131754195, null), new m0(seVar, (byte) 11));
                                                                    alertDialog$Builder2.h(sc6.M0(2131752562, null), null);
                                                                    alertDialog$Builder2.j(sc6.M0(V ? 2131748750 : 2131748736, null), new m0(teVar, (byte) 12));
                                                                    hdVar5.show();
                                                                    View c = hdVar5.c(-1);
                                                                    if (c instanceof TextView) {
                                                                        nrb.X((TextView) c, pqb.q7, null);
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                        jg7Var2 = jg7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    jg7Var2.A(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                            eVar.showDialog(hdVar3);
                                            textView = (TextView) hdVar3.c(-1);
                                            if (textView == null) {
                                                nrb.X(textView, pqb.q7, null);
                                                return;
                                            }
                                            return;
                                        }
                                        hdVar = hdVar2;
                                        if (!z2 || (((!z3 || z) && !z13) || cec.z(user) || z14)) {
                                            z8 = (z4 || z || chat == null || !chat.creator) ? false : true;
                                            if (!z8) {
                                                rb0Var3 = rb0Var2;
                                                z9 = z8;
                                                if (user == null) {
                                                }
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                                hd hdVar32 = hdVar;
                                                alertDialog$Builder.j(M0, new ed() { // from class: lg
                                                    @Override // ed
                                                    public final void w(hd hdVar4, int i) {
                                                        boolean z15 = z11;
                                                        final boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final jg7 jg7Var2 = jg7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = cec.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final kqb kqbVar2 = kqbVar;
                                                            if (D) {
                                                                ij.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, jg7Var2, kqbVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                rg7 a03 = rg7.a0(eVar2.getCurrentAccount());
                                                                a03.a.c(new sf7(a03, user2.id, new lg7() { // from class: ee
                                                                    @Override // lg7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        jg7 jg7Var3 = jg7Var2;
                                                                        if (i2 < 50) {
                                                                            jg7Var3.A(zArr3[0]);
                                                                        } else {
                                                                            ij.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, jg7Var3, kqbVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (fd2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                final m01 g = alertDialog$Builder.a.g(-1, true, true);
                                                                g.d();
                                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                                tL_channels_getFutureCreatorAfterLeave.channel = ce7.i1(chat3);
                                                                final int i2 = currentAccount;
                                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                                hc hcVar = new hc((byte) 0);
                                                                final Activity activity = parentActivity;
                                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, hcVar, new zec() { // from class: fe
                                                                    @Override // zec
                                                                    public final void a(Object obj, Object obj2) {
                                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                                        m01.this.c(false);
                                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                        jg7 jg7Var3 = jg7Var2;
                                                                        if (user4 == null) {
                                                                            jg7Var3.A(z16 || zArr2[0]);
                                                                            return;
                                                                        }
                                                                        Activity activity2 = activity;
                                                                        TLRPC.Chat chat4 = chat3;
                                                                        se seVar = new se(activity2, chat4, user4, i2, jg7Var3, kqbVar2, (byte) 0);
                                                                        te teVar = new te(jg7Var3, (byte) 0);
                                                                        e eVar3 = eVar2;
                                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                            return;
                                                                        }
                                                                        Context context = eVar3.getContext();
                                                                        TLRPC.User f3 = pdc.h(eVar3.getCurrentAccount()).f();
                                                                        boolean V = fd2.V(chat4);
                                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                                        frameLayout.setClipToPadding(false);
                                                                        frameLayout.setClipChildren(false);
                                                                        de0 de0Var2 = new de0(context);
                                                                        rb0 rb0Var7 = new rb0((kqb) null);
                                                                        rb0Var7.q(f3);
                                                                        de0Var2.setRoundRadius(gl.M(30.0f));
                                                                        de0Var2.g(f3, rb0Var7);
                                                                        frameLayout.addView(de0Var2, que.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                        ImageView imageView = new ImageView(context);
                                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                        nrb.s(imageView, pqb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                        frameLayout.addView(imageView, que.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                        qh qhVar = new qh(context);
                                                                        rb0 rb0Var8 = new rb0((kqb) null);
                                                                        rb0Var8.q(user4);
                                                                        qhVar.setRoundRadius(gl.M(30.0f));
                                                                        qhVar.g(user4, rb0Var8);
                                                                        frameLayout.addView(qhVar, que.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                        de0 de0Var3 = new de0(context);
                                                                        rb0 rb0Var9 = new rb0((kqb) null);
                                                                        rb0Var9.p(chat4);
                                                                        de0Var3.setRoundRadius(gl.M(12.0f));
                                                                        de0Var3.g(chat4, rb0Var9);
                                                                        frameLayout.addView(de0Var3, que.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                        hd hdVar5 = alertDialog$Builder2.a;
                                                                        hdVar5.P0 = -1.0f;
                                                                        hdVar5.W = frameLayout;
                                                                        hdVar5.S = sc6.M0(V ? 2131748746 : 2131748738, null);
                                                                        hdVar5.U = gl.T2(sc6.a0(null, null, V ? 2131748747 : 2131748739, cec.r(user4), chat4.title));
                                                                        alertDialog$Builder2.g(sc6.M0(2131754195, null), new m0(seVar, (byte) 11));
                                                                        alertDialog$Builder2.h(sc6.M0(2131752562, null), null);
                                                                        alertDialog$Builder2.j(sc6.M0(V ? 2131748750 : 2131748736, null), new m0(teVar, (byte) 12));
                                                                        hdVar5.show();
                                                                        View c = hdVar5.c(-1);
                                                                        if (c instanceof TextView) {
                                                                            nrb.X((TextView) c, pqb.q7, null);
                                                                        }
                                                                    }
                                                                });
                                                                return;
                                                            }
                                                            jg7Var2 = jg7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        jg7Var2.A(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                                eVar.showDialog(hdVar32);
                                                textView = (TextView) hdVar32.c(-1);
                                                if (textView == null) {
                                                }
                                            }
                                        } else {
                                            z8 = false;
                                        }
                                        bh2 bh2Var3 = new bh2(1, kqbVar, parentActivity);
                                        bh2VarArr[0] = bh2Var3;
                                        bh2Var3.setBackground(pqb.L0(false));
                                        if (!z8) {
                                            if (!fd2.T(chat) || chat.megagroup) {
                                                bh2VarArr[0].e(sc6.M0(2131751493, null), "", false, false, false);
                                            } else {
                                                bh2VarArr[0].e(sc6.M0(2131751514, null), "", false, false, false);
                                            }
                                            z10 = true;
                                        } else if (z) {
                                            z10 = true;
                                            bh2VarArr[0].e(sc6.a0(null, null, 2131752037, cec.k(user, true)), "", false, false, false);
                                        } else {
                                            z10 = true;
                                            bh2VarArr[0].e(sc6.a0(null, null, 2131751482, cec.k(user, true)), "", false, false, false);
                                        }
                                        bh2VarArr[0].setMultiline(z10);
                                        rb0Var3 = rb0Var2;
                                        bh2VarArr[0].setPadding(!sc6.a0 ? gl.M(16.0f) : gl.M(f2), gl.M(f), !sc6.a0 ? gl.M(f2) : gl.M(16.0f), gl.M(f));
                                        phVar.addView(bh2VarArr[0], que.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        kg kgVar = new kg(z8, chat, alertDialog$Builder, zArr);
                                        bh2VarArr[0].setOnClickListener(new t(zArr, kgVar, (byte) 15));
                                        if (z5) {
                                            bh2 bh2Var4 = bh2VarArr[0];
                                            zArr[0] = true;
                                            bh2Var4.c(true, false);
                                            kgVar.run();
                                        }
                                        z9 = z8;
                                        if (user == null) {
                                        }
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                        hd hdVar322 = hdVar;
                                        alertDialog$Builder.j(M0, new ed() { // from class: lg
                                            @Override // ed
                                            public final void w(hd hdVar4, int i) {
                                                boolean z15 = z11;
                                                final boolean z16 = z2;
                                                final boolean[] zArr2 = zArr;
                                                final jg7 jg7Var2 = jg7Var;
                                                boolean z17 = true;
                                                if (!z15 && !z16 && !z3) {
                                                    final TLRPC.User user2 = user;
                                                    boolean D = cec.D(user2);
                                                    final e eVar2 = eVar;
                                                    final boolean z18 = z;
                                                    final TLRPC.Chat chat3 = chat;
                                                    final boolean z19 = z4;
                                                    final boolean z20 = z6;
                                                    final kqb kqbVar2 = kqbVar;
                                                    if (D) {
                                                        ij.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, jg7Var2, kqbVar2);
                                                        return;
                                                    }
                                                    if (user2 != null && zArr2[0]) {
                                                        rg7 a03 = rg7.a0(eVar2.getCurrentAccount());
                                                        a03.a.c(new sf7(a03, user2.id, new lg7() { // from class: ee
                                                            @Override // lg7
                                                            public final void a(int i2) {
                                                                boolean[] zArr3 = zArr2;
                                                                jg7 jg7Var3 = jg7Var2;
                                                                if (i2 < 50) {
                                                                    jg7Var3.A(zArr3[0]);
                                                                } else {
                                                                    ij.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, jg7Var3, kqbVar2);
                                                                }
                                                            }
                                                        }, (byte) 0));
                                                        return;
                                                    }
                                                    if (fd2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                        final m01 g = alertDialog$Builder.a.g(-1, true, true);
                                                        g.d();
                                                        TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                        tL_channels_getFutureCreatorAfterLeave.channel = ce7.i1(chat3);
                                                        final int i2 = currentAccount;
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                        hc hcVar = new hc((byte) 0);
                                                        final Activity activity = parentActivity;
                                                        connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, hcVar, new zec() { // from class: fe
                                                            @Override // zec
                                                            public final void a(Object obj, Object obj2) {
                                                                TLRPC.User user3 = (TLRPC.User) obj;
                                                                m01.this.c(false);
                                                                TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                jg7 jg7Var3 = jg7Var2;
                                                                if (user4 == null) {
                                                                    jg7Var3.A(z16 || zArr2[0]);
                                                                    return;
                                                                }
                                                                Activity activity2 = activity;
                                                                TLRPC.Chat chat4 = chat3;
                                                                se seVar = new se(activity2, chat4, user4, i2, jg7Var3, kqbVar2, (byte) 0);
                                                                te teVar = new te(jg7Var3, (byte) 0);
                                                                e eVar3 = eVar2;
                                                                if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                    return;
                                                                }
                                                                Context context = eVar3.getContext();
                                                                TLRPC.User f3 = pdc.h(eVar3.getCurrentAccount()).f();
                                                                boolean V = fd2.V(chat4);
                                                                FrameLayout frameLayout = new FrameLayout(context);
                                                                frameLayout.setClipToPadding(false);
                                                                frameLayout.setClipChildren(false);
                                                                de0 de0Var2 = new de0(context);
                                                                rb0 rb0Var7 = new rb0((kqb) null);
                                                                rb0Var7.q(f3);
                                                                de0Var2.setRoundRadius(gl.M(30.0f));
                                                                de0Var2.g(f3, rb0Var7);
                                                                frameLayout.addView(de0Var2, que.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                ImageView imageView = new ImageView(context);
                                                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                nrb.s(imageView, pqb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                frameLayout.addView(imageView, que.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                qh qhVar = new qh(context);
                                                                rb0 rb0Var8 = new rb0((kqb) null);
                                                                rb0Var8.q(user4);
                                                                qhVar.setRoundRadius(gl.M(30.0f));
                                                                qhVar.g(user4, rb0Var8);
                                                                frameLayout.addView(qhVar, que.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                de0 de0Var3 = new de0(context);
                                                                rb0 rb0Var9 = new rb0((kqb) null);
                                                                rb0Var9.p(chat4);
                                                                de0Var3.setRoundRadius(gl.M(12.0f));
                                                                de0Var3.g(chat4, rb0Var9);
                                                                frameLayout.addView(de0Var3, que.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                hd hdVar5 = alertDialog$Builder2.a;
                                                                hdVar5.P0 = -1.0f;
                                                                hdVar5.W = frameLayout;
                                                                hdVar5.S = sc6.M0(V ? 2131748746 : 2131748738, null);
                                                                hdVar5.U = gl.T2(sc6.a0(null, null, V ? 2131748747 : 2131748739, cec.r(user4), chat4.title));
                                                                alertDialog$Builder2.g(sc6.M0(2131754195, null), new m0(seVar, (byte) 11));
                                                                alertDialog$Builder2.h(sc6.M0(2131752562, null), null);
                                                                alertDialog$Builder2.j(sc6.M0(V ? 2131748750 : 2131748736, null), new m0(teVar, (byte) 12));
                                                                hdVar5.show();
                                                                View c = hdVar5.c(-1);
                                                                if (c instanceof TextView) {
                                                                    nrb.X((TextView) c, pqb.q7, null);
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                    jg7Var2 = jg7Var2;
                                                }
                                                if (!z16 && !zArr2[0]) {
                                                    z17 = false;
                                                }
                                                jg7Var2.A(z17);
                                            }
                                        });
                                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                        eVar.showDialog(hdVar322);
                                        textView = (TextView) hdVar322.c(-1);
                                        if (textView == null) {
                                        }
                                    } else {
                                        hdVar = hdVar2;
                                        rb0Var2 = rb0Var;
                                    }
                                } else {
                                    hdVar = hdVar2;
                                    rb0Var2 = rb0Var;
                                    f = 10.0f;
                                }
                                f2 = 8.0f;
                                if (z2) {
                                }
                                if (z4) {
                                }
                                if (!z8) {
                                }
                                bh2 bh2Var32 = new bh2(1, kqbVar, parentActivity);
                                bh2VarArr[0] = bh2Var32;
                                bh2Var32.setBackground(pqb.L0(false));
                                if (!z8) {
                                }
                                bh2VarArr[0].setMultiline(z10);
                                rb0Var3 = rb0Var2;
                                bh2VarArr[0].setPadding(!sc6.a0 ? gl.M(16.0f) : gl.M(f2), gl.M(f), !sc6.a0 ? gl.M(f2) : gl.M(16.0f), gl.M(f));
                                phVar.addView(bh2VarArr[0], que.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                kg kgVar2 = new kg(z8, chat, alertDialog$Builder, zArr);
                                bh2VarArr[0].setOnClickListener(new t(zArr, kgVar2, (byte) 15));
                                if (z5) {
                                }
                                z9 = z8;
                                if (user == null) {
                                }
                                if (z2) {
                                }
                                if (!z2) {
                                }
                                hd hdVar3222 = hdVar;
                                alertDialog$Builder.j(M0, new ed() { // from class: lg
                                    @Override // ed
                                    public final void w(hd hdVar4, int i) {
                                        boolean z15 = z11;
                                        final boolean z16 = z2;
                                        final boolean[] zArr2 = zArr;
                                        final jg7 jg7Var2 = jg7Var;
                                        boolean z17 = true;
                                        if (!z15 && !z16 && !z3) {
                                            final TLRPC.User user2 = user;
                                            boolean D = cec.D(user2);
                                            final e eVar2 = eVar;
                                            final boolean z18 = z;
                                            final TLRPC.Chat chat3 = chat;
                                            final boolean z19 = z4;
                                            final boolean z20 = z6;
                                            final kqb kqbVar2 = kqbVar;
                                            if (D) {
                                                ij.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, jg7Var2, kqbVar2);
                                                return;
                                            }
                                            if (user2 != null && zArr2[0]) {
                                                rg7 a03 = rg7.a0(eVar2.getCurrentAccount());
                                                a03.a.c(new sf7(a03, user2.id, new lg7() { // from class: ee
                                                    @Override // lg7
                                                    public final void a(int i2) {
                                                        boolean[] zArr3 = zArr2;
                                                        jg7 jg7Var3 = jg7Var2;
                                                        if (i2 < 50) {
                                                            jg7Var3.A(zArr3[0]);
                                                        } else {
                                                            ij.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, jg7Var3, kqbVar2);
                                                        }
                                                    }
                                                }, (byte) 0));
                                                return;
                                            }
                                            if (fd2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                final m01 g = alertDialog$Builder.a.g(-1, true, true);
                                                g.d();
                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                tL_channels_getFutureCreatorAfterLeave.channel = ce7.i1(chat3);
                                                final int i2 = currentAccount;
                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                hc hcVar = new hc((byte) 0);
                                                final Activity activity = parentActivity;
                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, hcVar, new zec() { // from class: fe
                                                    @Override // zec
                                                    public final void a(Object obj, Object obj2) {
                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                        m01.this.c(false);
                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                        jg7 jg7Var3 = jg7Var2;
                                                        if (user4 == null) {
                                                            jg7Var3.A(z16 || zArr2[0]);
                                                            return;
                                                        }
                                                        Activity activity2 = activity;
                                                        TLRPC.Chat chat4 = chat3;
                                                        se seVar = new se(activity2, chat4, user4, i2, jg7Var3, kqbVar2, (byte) 0);
                                                        te teVar = new te(jg7Var3, (byte) 0);
                                                        e eVar3 = eVar2;
                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                            return;
                                                        }
                                                        Context context = eVar3.getContext();
                                                        TLRPC.User f3 = pdc.h(eVar3.getCurrentAccount()).f();
                                                        boolean V = fd2.V(chat4);
                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                        frameLayout.setClipToPadding(false);
                                                        frameLayout.setClipChildren(false);
                                                        de0 de0Var2 = new de0(context);
                                                        rb0 rb0Var7 = new rb0((kqb) null);
                                                        rb0Var7.q(f3);
                                                        de0Var2.setRoundRadius(gl.M(30.0f));
                                                        de0Var2.g(f3, rb0Var7);
                                                        frameLayout.addView(de0Var2, que.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                        ImageView imageView = new ImageView(context);
                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                        nrb.s(imageView, pqb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                        frameLayout.addView(imageView, que.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                        qh qhVar = new qh(context);
                                                        rb0 rb0Var8 = new rb0((kqb) null);
                                                        rb0Var8.q(user4);
                                                        qhVar.setRoundRadius(gl.M(30.0f));
                                                        qhVar.g(user4, rb0Var8);
                                                        frameLayout.addView(qhVar, que.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                        de0 de0Var3 = new de0(context);
                                                        rb0 rb0Var9 = new rb0((kqb) null);
                                                        rb0Var9.p(chat4);
                                                        de0Var3.setRoundRadius(gl.M(12.0f));
                                                        de0Var3.g(chat4, rb0Var9);
                                                        frameLayout.addView(de0Var3, que.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                        hd hdVar5 = alertDialog$Builder2.a;
                                                        hdVar5.P0 = -1.0f;
                                                        hdVar5.W = frameLayout;
                                                        hdVar5.S = sc6.M0(V ? 2131748746 : 2131748738, null);
                                                        hdVar5.U = gl.T2(sc6.a0(null, null, V ? 2131748747 : 2131748739, cec.r(user4), chat4.title));
                                                        alertDialog$Builder2.g(sc6.M0(2131754195, null), new m0(seVar, (byte) 11));
                                                        alertDialog$Builder2.h(sc6.M0(2131752562, null), null);
                                                        alertDialog$Builder2.j(sc6.M0(V ? 2131748750 : 2131748736, null), new m0(teVar, (byte) 12));
                                                        hdVar5.show();
                                                        View c = hdVar5.c(-1);
                                                        if (c instanceof TextView) {
                                                            nrb.X((TextView) c, pqb.q7, null);
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            jg7Var2 = jg7Var2;
                                        }
                                        if (!z16 && !zArr2[0]) {
                                            z17 = false;
                                        }
                                        jg7Var2.A(z17);
                                    }
                                });
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                eVar.showDialog(hdVar3222);
                                textView = (TextView) hdVar3222.c(-1);
                                if (textView == null) {
                                }
                            }

                            public static hd s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                TextView textView;
                                hd M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                eVar.showDialog(M);
                                if (z && (textView = (TextView) M.c(-1)) != null) {
                                    nrb.X(textView, pqb.q7, null);
                                }
                                return M;
                            }

                            public static hd t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, kqb kqbVar) {
                                int i2;
                                SharedPreferences sharedPreferences = ce7.s1(pdc.t0).X3;
                                final String p = dr7.p(j, j2, false);
                                if (j != 0) {
                                    StringBuilder sb = new StringBuilder("color_");
                                    sb.append(p);
                                    i2 = sharedPreferences.contains(sb.toString()) ? uv6.g("color_", p, sharedPreferences, -16776961) : fg3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                } else {
                                    i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                }
                                LinearLayout m = ks2.m(activity, 1);
                                String[] strArr = {sc6.M0(2131751969, null), sc6.M0(2131751974, null), sc6.M0(2131751963, null), sc6.M0(2131751975, null), sc6.M0(2131751976, null), sc6.M0(2131751977, null), sc6.M0(2131751965, null), sc6.M0(2131751970, null), sc6.M0(2131751964, null)};
                                final int[] iArr = {i2};
                                for (int i3 = 0; i3 < 9; i3++) {
                                    r49 r49Var = new r49(activity, kqbVar);
                                    r49Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                                    r49Var.setTag(Integer.valueOf(i3));
                                    int i4 = nnb.e[i3];
                                    r49Var.a(i4, i4);
                                    r49Var.b(strArr[i3], i2 == nnb.f[i3]);
                                    m.addView(r49Var);
                                    r49Var.setOnClickListener(new mf(m, iArr));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
                                String M0 = sc6.M0(2131748735, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                alertDialog$Builder.n(m);
                                alertDialog$Builder.j(sc6.M0(2131745270, null), new ed() { // from class: nf
                                    @Override // ed
                                    public final void w(hd hdVar2, int i5) {
                                        SharedPreferences.Editor edit = ce7.s1(pdc.t0).X3.edit();
                                        long j3 = j;
                                        int[] iArr2 = iArr;
                                        if (j3 != 0) {
                                            edit.putInt(b00.i("color_", p), iArr2[0]);
                                            dr7.n(pdc.t0).f(j3, j2);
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
                                            dr7.n(pdc.t0).g(i6);
                                        }
                                        edit.commit();
                                        runnable.run();
                                    }
                                });
                                alertDialog$Builder.h(sc6.M0(2131748734, null), new kf(j, i, (Object) runnable, (byte) 1));
                                if (j != 0) {
                                    alertDialog$Builder.g(sc6.M0(2131751557, null), new o(p, runnable, (byte) 5));
                                }
                                return hdVar;
                            }

                            public static void t0(String str, e eVar) {
                                if (str == null) {
                                    return;
                                }
                                Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                            }

                            public static void u(e eVar, String str, String str2, String str3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = sc6.M0(2131751745, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = sc6.a0("ContactNotRegistered", null, 2131751746, uv2.m(0, str, str2));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.j(sc6.M0(2131748920, null), new ye((byte) 0, str3, eVar));
                                eVar.showDialog(hdVar);
                            }

                            public static hd u0(Context context, String str, boolean z) {
                                if (context == null || str == null) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                String M0 = sc6.M0(R.string.AppName, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = str;
                                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                                if (z) {
                                    alertDialog$Builder.g(sc6.M0(2131743468, null), new pg(context, (byte) 1));
                                }
                                return alertDialog$Builder.o();
                            }

                            public static AlertDialog$Builder v(Activity activity, final lg7 lg7Var) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                int i = pqb.L5;
                                final byte b = 0;
                                alertDialog$Builder.l(R.raw.permission_request_contacts, 72, pqb.w0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.a.U = gl.T2(sc6.M0(2131751731, null));
                                alertDialog$Builder.j(sc6.M0(2131751730, null), new ed() { // from class: ug
                                    @Override // ed
                                    public final void w(hd hdVar, int i2) {
                                        byte b2 = b;
                                        lg7 lg7Var2 = lg7Var;
                                        switch (b2) {
                                            case 0:
                                                lg7Var2.a(1);
                                                break;
                                            default:
                                                lg7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                final byte b2 = 1;
                                alertDialog$Builder.g(sc6.M0(2131751729, null), new ed() { // from class: ug
                                    @Override // ed
                                    public final void w(hd hdVar, int i2) {
                                        byte b22 = b2;
                                        lg7 lg7Var2 = lg7Var;
                                        switch (b22) {
                                            case 0:
                                                lg7Var2.a(1);
                                                break;
                                            default:
                                                lg7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                return alertDialog$Builder;
                            }

                            public static void v0(cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.set(2, cs7Var2.getValue());
                                calendar.set(1, cs7Var3.getValue());
                                cs7Var.setMinValue(1);
                                cs7Var.setMaxValue(calendar.getActualMaximum(5));
                            }

                            public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, af afVar) {
                                if (context == null) {
                                    return null;
                                }
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                final cs7 cs7Var = new cs7(context, null);
                                final cs7 cs7Var2 = new cs7(context, null);
                                final cs7 cs7Var3 = new cs7(context, null);
                                linearLayout.addView(cs7Var2, que.l(0.3f, 0, -2));
                                final byte b = 0;
                                cs7Var2.setOnScrollListener(new zr7() { // from class: pf
                                    @Override // zr7
                                    public final void b(int i7) {
                                        byte b2 = b;
                                        cs7 cs7Var4 = cs7Var3;
                                        cs7 cs7Var5 = cs7Var;
                                        cs7 cs7Var6 = cs7Var2;
                                        boolean z2 = z;
                                        switch (b2) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    ij.d(cs7Var6, cs7Var5, cs7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    ij.d(cs7Var6, cs7Var5, cs7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    ij.d(cs7Var6, cs7Var5, cs7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                cs7Var.setMinValue(0);
                                cs7Var.setMaxValue(11);
                                linearLayout.addView(cs7Var, que.l(0.3f, 0, -2));
                                cs7Var.setFormatter(new e((byte) 22));
                                cs7Var.setOnValueChangedListener(new qf(cs7Var2, cs7Var, cs7Var3, (byte) 0));
                                final byte b2 = 1;
                                cs7Var.setOnScrollListener(new zr7() { // from class: pf
                                    @Override // zr7
                                    public final void b(int i7) {
                                        byte b22 = b2;
                                        cs7 cs7Var4 = cs7Var3;
                                        cs7 cs7Var5 = cs7Var;
                                        cs7 cs7Var6 = cs7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    ij.d(cs7Var6, cs7Var5, cs7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    ij.d(cs7Var6, cs7Var5, cs7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    ij.d(cs7Var6, cs7Var5, cs7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i7 = calendar.get(1);
                                cs7Var3.setMinValue(i + i7);
                                cs7Var3.setMaxValue(i2 + i7);
                                cs7Var3.setValue(i7 + i3);
                                linearLayout.addView(cs7Var3, que.l(0.4f, 0, -2));
                                cs7Var3.setOnValueChangedListener(new qf(cs7Var2, cs7Var, cs7Var3, (byte) 1));
                                final byte b3 = 2;
                                cs7Var3.setOnScrollListener(new zr7() { // from class: pf
                                    @Override // zr7
                                    public final void b(int i72) {
                                        byte b22 = b3;
                                        cs7 cs7Var4 = cs7Var3;
                                        cs7 cs7Var5 = cs7Var;
                                        cs7 cs7Var6 = cs7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i72 == 0) {
                                                    ij.d(cs7Var6, cs7Var5, cs7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i72 == 0) {
                                                    ij.d(cs7Var6, cs7Var5, cs7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i72 == 0) {
                                                    ij.d(cs7Var6, cs7Var5, cs7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                v0(cs7Var2, cs7Var, cs7Var3);
                                if (z) {
                                    d(cs7Var2, cs7Var, cs7Var3);
                                }
                                if (i4 != -1) {
                                    cs7Var2.setValue(i4);
                                    cs7Var.setValue(i5);
                                    cs7Var3.setValue(i6);
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                alertDialog$Builder.a.S = str;
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(sc6.M0(2131745270, null), new rf(z, cs7Var2, cs7Var, cs7Var3, afVar));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                return alertDialog$Builder;
                            }

                            public static void x(Context context, String str, String str2, long j, gj gjVar) {
                                if (context == null) {
                                    return;
                                }
                                int w0 = pqb.w0(null, pqb.j5, false);
                                int w02 = pqb.w0(null, pqb.h5, false);
                                pqb.w0(null, pqb.Aj, false);
                                pqb.w0(null, pqb.Ej, false);
                                pqb.w0(null, pqb.E8, false);
                                pqb.w0(null, pqb.G8, false);
                                pqb.w0(null, pqb.i6, false);
                                int w03 = pqb.w0(null, pqb.Ji, false);
                                int w04 = pqb.w0(null, pqb.Fi, false);
                                int w05 = pqb.w0(null, pqb.Hi, false);
                                wbd wbdVar = new wbd(context, (kqb) null);
                                ((nx0) wbdVar.b).w0 = false;
                                cs7 cs7Var = new cs7(context, null);
                                cs7Var.setTextColor(w0);
                                cs7Var.setTextOffset(gl.M(10.0f));
                                cs7Var.setItemCount(5);
                                ei eiVar = new ei(context, null);
                                eiVar.setItemCount(5);
                                eiVar.setTextColor(w0);
                                eiVar.setTextOffset(-gl.M(10.0f));
                                gi giVar = new gi(context, null);
                                giVar.setItemCount(5);
                                giVar.setTextColor(w0);
                                giVar.setTextOffset(-gl.M(34.0f));
                                cs7 cs7Var2 = cs7Var;
                                zh zhVar = new zh(context, cs7Var2, eiVar, giVar, (byte) 2);
                                zhVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                zhVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                textView.setTextColor(w0);
                                textView.setTextSize(1, 20.0f);
                                textView.setTypeface(gl.o());
                                frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 4));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                zhVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                wb wbVar = new wb(context, (byte) 2);
                                linearLayout.addView(cs7Var2, que.l(0.5f, 0, ep7.s4));
                                cs7Var2.setMinValue(0);
                                cs7Var2.setMaxValue(365);
                                cs7Var2.setWrapSelectorWheel(false);
                                cs7Var2.setFormatter(new e((byte) 25));
                                he heVar = new he((Object) cs7Var2, (Object) eiVar, (Object) giVar, (byte) 1);
                                cs7Var2.setOnValueChangedListener(heVar);
                                eiVar.setMinValue(0);
                                eiVar.setMaxValue(23);
                                linearLayout.addView(eiVar, que.l(0.2f, 0, ep7.s4));
                                eiVar.setFormatter(new e((byte) 26));
                                eiVar.setOnValueChangedListener(heVar);
                                giVar.setMinValue(0);
                                giVar.setMaxValue(59);
                                giVar.setValue(0);
                                giVar.setFormatter(new e((byte) 27));
                                linearLayout.addView(giVar, que.l(0.3f, 0, ep7.s4));
                                giVar.setOnValueChangedListener(heVar);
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
                                        giVar.setValue(calendar.get(12));
                                        eiVar.setValue(calendar.get(11));
                                        cs7Var2 = cs7Var2;
                                        cs7Var2.setValue(timeInMillis);
                                    } else {
                                        cs7Var2 = cs7Var2;
                                    }
                                }
                                g(null, null, 0L, 0L, 0, cs7Var2, eiVar, giVar);
                                wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                wbVar.setGravity(17);
                                wbVar.setTextColor(w03);
                                wbVar.setTextSize(1, 14.0f);
                                wbVar.setTypeface(gl.o());
                                int M = gl.M(8.0f);
                                wbVar.setBackgroundDrawable(pqb.i0(M, M, M, M, w04, w05, w05));
                                wbVar.setText(str2);
                                zhVar.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 16));
                                wbVar.setOnClickListener(new wf(cs7Var2, eiVar, giVar, calendar, gjVar, wbdVar, (byte) 0));
                                nx0 nx0Var = (nx0) wbdVar.b;
                                nx0Var.O = zhVar;
                                nx0Var.show();
                                nx0Var.s0(w02);
                                nx0Var.K(w02);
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
                            /* JADX WARN: Type inference failed for: r8v32, types: [ed, java.lang.String, kqb] */
                            /* JADX WARN: Type inference failed for: r8v34 */
                            /* JADX WARN: Type inference failed for: r8v57 */
                            /* JADX WARN: Type inference failed for: r8v58 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final y57 y57Var, final SparseArray[] sparseArrayArr, final t57 t57Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final jm1 jm1Var, final kqb kqbVar) {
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
                                hd hdVar;
                                int i6;
                                boolean z9;
                                boolean z10;
                                boolean z11;
                                bh2 bh2Var;
                                String str;
                                int i7;
                                int i8;
                                TLRPC.MessageAction messageAction;
                                final boolean z12;
                                hd hdVar2;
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
                                y57 y57Var2 = y57Var;
                                boolean z15 = i2 == 1;
                                boolean z16 = i2 == 3;
                                if (eVar == null) {
                                    return;
                                }
                                if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, kqbVar, parentActivity);
                                float f = jm1Var != null ? 0.5f : 0.6f;
                                hd hdVar3 = alertDialog$Builder2.a;
                                hdVar3.R0 = f;
                                int size = t57Var != null ? t57Var.d.size() : y57Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                if (encryptedChat != null) {
                                    z = z16;
                                    j2 = fg3.E(encryptedChat.id);
                                } else {
                                    z = z16;
                                    j2 = user != null ? user.id : -chat.id;
                                }
                                if (z15) {
                                    if (y57Var2 == null || (message = y57Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                        if (t57Var != null) {
                                            ArrayList arrayList = t57Var.d;
                                            if (!arrayList.isEmpty() && arrayList.get(0) != null && ((y57) arrayList.get(0)).k != null && ((y57) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                int i15 = ((y57) arrayList.get(0)).k.date;
                                                i13 = ((y57) arrayList.get(0)).k.schedule_repeat_period;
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
                                        String a0 = sc6.a0(null, null, 2131748263, Integer.valueOf(i13));
                                        if (i13 == 31536000) {
                                            a0 = sc6.M0(2131748259, null);
                                        } else if (i13 >= 2592000) {
                                            a0 = sc6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                        } else if (i13 >= 604800) {
                                            a0 = sc6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                        } else if (i13 >= 86400) {
                                            a0 = sc6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                        }
                                        String str4 = a0;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, kqbVar, parentActivity);
                                        String M0 = sc6.M0(2131748257, null);
                                        hd hdVar4 = alertDialog$Builder3.a;
                                        hdVar4.S = M0;
                                        hdVar4.U = sc6.M0(2131748258, null);
                                        final int i16 = i12;
                                        alertDialog$Builder3.g(str4, new ed() { // from class: yg
                                            @Override // ed
                                            public final void w(hd hdVar5, int i17) {
                                                t57 t57Var2 = t57.this;
                                                int i18 = currentAccount;
                                                e eVar2 = eVar;
                                                int i19 = i16;
                                                int i20 = i13;
                                                if (t57Var2 != null) {
                                                    ArrayList arrayList2 = t57Var2.d;
                                                    if (!arrayList2.isEmpty()) {
                                                        eaa.B(i18).t((y57) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                        return;
                                                    }
                                                }
                                                eaa.B(i18).t(y57Var, eVar2, i19 + i20, i20);
                                            }
                                        });
                                        final long j3 = j2;
                                        final boolean z17 = z;
                                        alertDialog$Builder3.h(sc6.M0(2131748270, null), new ed() { // from class: ch
                                            @Override // ed
                                            public final void w(hd hdVar5, int i17) {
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
                                                long e = z18 ? pdc.h(i20).e() : j3;
                                                y57 y57Var3 = y57Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j6 = j;
                                                int i21 = i;
                                                int i22 = i2;
                                                ArrayList arrayList5 = null;
                                                if (y57Var3 != null) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    t57 t57Var2 = t57Var;
                                                    if (t57Var2 != null) {
                                                        ArrayList arrayList7 = t57Var2.d;
                                                        int i23 = 0;
                                                        while (i23 < arrayList7.size()) {
                                                            y57 y57Var4 = (y57) arrayList7.get(i23);
                                                            arrayList6.add(Integer.valueOf(y57Var4.e1()));
                                                            if (encryptedChat2 != null) {
                                                                arrayList4 = arrayList6;
                                                                if (y57Var4.k.random_id == 0 || y57Var4.D == 10) {
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                } else {
                                                                    if (arrayList5 == null) {
                                                                        arrayList5 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList8 = arrayList5;
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                    arrayList8.add(Long.valueOf(y57Var4.k.random_id));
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
                                                        arrayList6.add(Integer.valueOf(y57Var3.e1()));
                                                        if (encryptedChat2 != null && y57Var3.k.random_id != 0 && y57Var3.D != 10) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(Long.valueOf(y57Var3.k.random_id));
                                                            arrayList3 = arrayList9;
                                                            ce7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = y57Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                        }
                                                    }
                                                    arrayList3 = arrayList5;
                                                    ce7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = y57Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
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
                                                                y57 y57Var5 = (y57) sparseArrayArr2[i24].valueAt(i26);
                                                                long j8 = y57Var5.k.random_id;
                                                                if (j8 != 0 && y57Var5.D != 10) {
                                                                    arrayList11.add(Long.valueOf(j8));
                                                                }
                                                            }
                                                            arrayList2 = arrayList11;
                                                        } else {
                                                            arrayList2 = null;
                                                        }
                                                        ce7.s1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                        sparseArrayArr2[i24].clear();
                                                        i24--;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        });
                                        alertDialog$Builder3.j(sc6.M0(2131752562, null), null);
                                        alertDialog$Builder3.c(-2);
                                        alertDialog$Builder3.c(-3);
                                        final byte b = 2;
                                        hdVar4.O = new DialogInterface.OnDismissListener() { // from class: zg
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b2 = b;
                                                jm1 jm1Var2 = jm1Var;
                                                switch (b2) {
                                                    case 0:
                                                        jm1Var2.run();
                                                        break;
                                                    case 1:
                                                        if (jm1Var2 != null) {
                                                            jm1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (jm1Var2 != null) {
                                                            jm1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                    y57Var2 = y57Var;
                                }
                                final jm1 jm1Var2 = jm1Var;
                                final int i17 = currentAccount;
                                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                ce7.s1(i17).l4.h.g(TimeUnit.SECONDS);
                                if (y57Var2 != null) {
                                    z3 = !y57Var2.T2() || Math.abs(currentTime - y57Var2.k.date) > 86400;
                                    if (y57Var2.P3()) {
                                        TLRPC.Message message2 = y57Var2.k;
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
                                                y57 y57Var3 = (y57) sparseArrayArr[i3].valueAt(i19);
                                                if (y57Var3.T2()) {
                                                    i4 = i19;
                                                } else {
                                                    i4 = i19;
                                                }
                                                z18 = true;
                                                if (y57Var3.P3()) {
                                                    TLRPC.Message message3 = y57Var3.k;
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
                                if (t57Var != null) {
                                    ArrayList arrayList2 = t57Var.d;
                                    z6 = z4;
                                    z5 = z3;
                                    int i20 = 0;
                                    while (i20 < arrayList2.size()) {
                                        y57 y57Var4 = (y57) arrayList2.get(i20);
                                        if (y57Var4.P3()) {
                                            TLRPC.Message message4 = y57Var4.k;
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
                                boolean z20 = user != null && ce7.s1(i17).V2;
                                int i21 = user != null ? ce7.s1(i17).U2 : ce7.s1(i17).T2;
                                if (encryptedChat == null && user != null && z20) {
                                    z7 = z20;
                                    if (i21 == Integer.MAX_VALUE) {
                                        z8 = true;
                                        if (chat != null || !chat.megagroup || z15 || z) {
                                            i5 = i17;
                                            if (!z15 || z || fd2.T(chat) || encryptedChat != null) {
                                                hdVar = hdVar3;
                                                i6 = 0;
                                                z9 = false;
                                            } else {
                                                if ((user == null || user.id == pdc.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                    i6 = 0;
                                                    z11 = false;
                                                } else if (y57Var2 != null) {
                                                    i6 = (y57Var2.m4() || !((messageAction = y57Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(y57Var2.N3() || z7 || fd2.N(chat)) || currentTime - y57Var2.k.date > i21)) ? 0 : 1;
                                                    z11 = !y57Var2.N3();
                                                } else {
                                                    int i22 = 1;
                                                    z11 = false;
                                                    int i23 = 0;
                                                    while (i22 >= 0) {
                                                        int i24 = 0;
                                                        while (true) {
                                                            i8 = i22;
                                                            if (i24 < sparseArrayArr[i22].size()) {
                                                                y57 y57Var5 = (y57) sparseArrayArr[i8].valueAt(i24);
                                                                int i25 = i24;
                                                                TLRPC.MessageAction messageAction3 = y57Var5.k.action;
                                                                boolean z21 = z11;
                                                                if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((y57Var5.N3() || z7 || (chat != null && fd2.w(2, chat))) && currentTime - y57Var5.k.date <= i21)) {
                                                                    i23++;
                                                                    if (!z21 && !y57Var5.N3()) {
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
                                                if (i6 <= 0 || !z5 || (user != null && cec.z(user))) {
                                                    hdVar = hdVar3;
                                                    z9 = z11;
                                                } else {
                                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                    bh2 bh2Var2 = new bh2(1, kqbVar, parentActivity);
                                                    bh2Var2.setBackgroundDrawable(pqb.L0(false));
                                                    if (z8) {
                                                        bh2Var = bh2Var2;
                                                        bh2Var.e(sc6.a0("DeleteMessagesOptionAlso", null, 2131751482, cec.k(user, true)), "", false, false, false);
                                                    } else {
                                                        bh2Var = bh2Var2;
                                                        if (chat == null) {
                                                            str = null;
                                                            i7 = 2131751483;
                                                        } else if (z11 || i6 == size) {
                                                            bh2Var.e(sc6.M0(2131751497, null), "", false, false, false);
                                                        } else {
                                                            i7 = 2131751483;
                                                            str = null;
                                                        }
                                                        bh2Var.e(sc6.M0(i7, str), "", false, false, false);
                                                    }
                                                    bh2 bh2Var3 = bh2Var;
                                                    bh2Var3.setPadding(sc6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, sc6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                                    frameLayout.addView(bh2Var3, que.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    bh2Var3.setOnClickListener(new ce(zArr, (byte) 4));
                                                    alertDialog$Builder2.n(frameLayout);
                                                    hdVar3.H = (byte) 9;
                                                    hdVar = hdVar3;
                                                    z9 = z11;
                                                    z10 = true;
                                                }
                                            }
                                            z10 = false;
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            if (y57Var2 != null) {
                                                TLRPC.MessageAction messageAction4 = y57Var2.k.action;
                                                if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                    if (t57Var != null) {
                                                        arrayList3.addAll(t57Var.d);
                                                    } else {
                                                        arrayList3.add(y57Var2);
                                                    }
                                                }
                                                i9 = (!y57Var2.m4() && y57.B0(y57Var2.k) == j && ((messageAction2 = y57Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && y57Var2.N3() && currentTime - y57Var2.k.date <= i21) ? 1 : 0;
                                            } else {
                                                int i26 = 1;
                                                int i27 = 0;
                                                while (i26 >= 0) {
                                                    int i28 = i27;
                                                    int i29 = 0;
                                                    while (i29 < sparseArrayArr[i26].size()) {
                                                        y57 y57Var6 = (y57) sparseArrayArr[i26].valueAt(i29);
                                                        int i30 = i29;
                                                        if (i26 == 1 && y57Var6.N3()) {
                                                            TLRPC.Message message5 = y57Var6.k;
                                                            i10 = i26;
                                                            if (message5.action == null && currentTime - message5.date <= i21) {
                                                                i28++;
                                                            }
                                                        } else {
                                                            i10 = i26;
                                                        }
                                                        arrayList3.add(y57Var6);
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
                                            ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new dh(b2)).mapToLong(new eh(b2)).distinct().mapToObj(new LongFunction() { // from class: fh
                                                @Override // java.util.function.LongFunction
                                                public final Object apply(long j4) {
                                                    int i32 = i17;
                                                    return j4 > 0 ? ce7.s1(i32).X1(Long.valueOf(j4)) : ce7.s1(i32).M0(Long.valueOf(-j4));
                                                }
                                            }).filter(new dh((byte) 1)).filter(new gh((byte) 0, pdc.h(i17).e())).collect(Collectors.toCollection(new bm1((byte) 0)));
                                            if (!arrayList4.isEmpty()) {
                                                if (channelParticipantArr != null) {
                                                    ve3 ve3Var = new ve3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                    if (jm1Var2 != null) {
                                                        final byte b3 = 0;
                                                        ve3Var.I0 = new DialogInterface.OnDismissListener() { // from class: zg
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b22 = b3;
                                                                jm1 jm1Var22 = jm1Var2;
                                                                switch (b22) {
                                                                    case 0:
                                                                        jm1Var22.run();
                                                                        break;
                                                                    case 1:
                                                                        if (jm1Var22 != null) {
                                                                            jm1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        if (jm1Var22 != null) {
                                                                            jm1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                    }
                                                    ve3Var.show();
                                                    return;
                                                }
                                                final hd[] hdVarArr = {new hd(3, null, parentActivity)};
                                                final int size2 = arrayList4.size();
                                                final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                int[] iArr = new int[size2];
                                                int[] iArr2 = new int[1];
                                                final int i32 = 0;
                                                while (i32 < size2) {
                                                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                                                    tL_channels_getParticipant.channel = ce7.i1(chat);
                                                    tL_channels_getParticipant.participant = ce7.k1((TLObject) arrayList4.get(i32));
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                    ArrayList arrayList5 = arrayList4;
                                                    final int[] iArr3 = iArr2;
                                                    final int[] iArr4 = iArr;
                                                    final jm1 jm1Var3 = jm1Var2;
                                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: hh
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            final int[] iArr5 = iArr3;
                                                            final int[] iArr6 = iArr4;
                                                            final int i33 = i32;
                                                            final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                            final int i34 = size2;
                                                            final hd[] hdVarArr2 = hdVarArr;
                                                            final e eVar2 = eVar;
                                                            final TLRPC.User user2 = user;
                                                            final TLRPC.Chat chat2 = chat;
                                                            final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                            final TLRPC.ChatFull chatFull2 = chatFull;
                                                            final long j4 = j;
                                                            final y57 y57Var7 = y57Var;
                                                            final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                            final t57 t57Var2 = t57Var;
                                                            final int i35 = i;
                                                            final int i36 = i2;
                                                            final Runnable runnable2 = runnable;
                                                            final jm1 jm1Var4 = jm1Var3;
                                                            final kqb kqbVar2 = kqbVar;
                                                            gl.d3(new Runnable() { // from class: oe
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    hd[] hdVarArr3 = hdVarArr2;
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
                                                                            hdVarArr3[0].dismiss();
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                        hdVarArr3[0] = null;
                                                                        ij.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, y57Var7, sparseArrayArr2, t57Var2, i35, i36, channelParticipantArr4, runnable2, jm1Var4, kqbVar2);
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    };
                                                    int i33 = i32;
                                                    iArr4[i33] = connectionsManager.sendRequest(tL_channels_getParticipant, requestDelegate);
                                                    jm1Var2 = jm1Var;
                                                    size2 = size2;
                                                    iArr = iArr4;
                                                    iArr2 = iArr3;
                                                    i32 = i33 + 1;
                                                    i17 = i17;
                                                    arrayList4 = arrayList5;
                                                }
                                                gl.e3(new s87((Object) hdVarArr, (Object) iArr, i17, (Object) jm1Var, (Object) eVar, (byte) 3), 1000L);
                                                return;
                                            }
                                            i5 = i17;
                                            if (i31 <= 0 || !z5) {
                                                z14 = false;
                                            } else {
                                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                bh2 bh2Var4 = new bh2(1, kqbVar, parentActivity);
                                                bh2Var4.setBackgroundDrawable(pqb.L0(false));
                                                bh2Var4.e(sc6.M0(2131751483, null), "", false, false, false);
                                                bh2Var4.setPadding(sc6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, sc6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                                frameLayout2.addView(bh2Var4, que.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                bh2Var4.setOnClickListener(new ce(zArr, (byte) 3));
                                                alertDialog$Builder2.n(frameLayout2);
                                                hdVar3.H = (byte) 9;
                                                z14 = true;
                                            }
                                            hdVar = hdVar3;
                                            z10 = z14;
                                            i6 = i31;
                                            z9 = false;
                                        }
                                        hd hdVar5 = hdVar;
                                        int i34 = i6;
                                        final long j4 = j2;
                                        int i35 = size;
                                        boolean z22 = z2;
                                        z12 = z;
                                        final int i36 = i5;
                                        final byte b4 = 1;
                                        ed edVar = new ed() { // from class: bh
                                            /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                            /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                            /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                            /* JADX WARN: Type inference failed for: r3v13 */
                                            /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                            /* JADX WARN: Type inference failed for: r3v15 */
                                            @Override // ed
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final void w(hd hdVar6, int i37) {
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
                                                long e = z23 ? pdc.h(i41).e() : j4;
                                                y57 y57Var7 = y57Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j9 = j;
                                                int i42 = i;
                                                boolean[] zArr2 = zArr;
                                                int i43 = i2;
                                                ArrayList arrayList9 = null;
                                                if (y57Var7 != null) {
                                                    ArrayList arrayList10 = new ArrayList();
                                                    ArrayList arrayList11 = new ArrayList();
                                                    t57 t57Var2 = t57Var;
                                                    if (t57Var2 != null) {
                                                        ArrayList arrayList12 = t57Var2.d;
                                                        c = 0;
                                                        int i44 = 0;
                                                        while (i44 < arrayList12.size()) {
                                                            y57 y57Var8 = (y57) arrayList12.get(i44);
                                                            int i45 = i41;
                                                            if (y57.c3(y57Var8.k)) {
                                                                arrayList10.add(y57Var8);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(y57Var8.e1()));
                                                                if (encryptedChat2 != null) {
                                                                    j8 = e;
                                                                    if (y57Var8.k.random_id != 0 && y57Var8.D != 10) {
                                                                        if (arrayList9 == null) {
                                                                            arrayList9 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList13 = arrayList9;
                                                                        arrayList13.add(Long.valueOf(y57Var8.k.random_id));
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
                                                        if (y57.c3(y57Var7.k)) {
                                                            arrayList10.add(y57Var7);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(y57Var7.e1()));
                                                            if (encryptedChat2 != null && y57Var7.k.random_id != 0 && y57Var7.D != 10) {
                                                                ArrayList arrayList14 = new ArrayList();
                                                                arrayList14.add(Long.valueOf(y57Var7.k.random_id));
                                                                arrayList7 = arrayList14;
                                                                long j10 = (j9 == 0 && (peer = y57Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                if (arrayList11.isEmpty()) {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                    ce7.s1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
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
                                                                    y57 y57Var9 = (y57) obj;
                                                                    ce7 s1 = ce7.s1(i38);
                                                                    ArrayList arrayList15 = new ArrayList();
                                                                    arrayList15.add(Integer.valueOf(y57Var9.e1()));
                                                                    if (j6 == 0 || !fg3.y(j6)) {
                                                                        j7 = 0;
                                                                    } else {
                                                                        TLRPC.Chat M02 = s1.M0(Long.valueOf(-j6));
                                                                        j7 = fd2.T(M02) ? M02.id : 0L;
                                                                    }
                                                                    s1.t3(arrayList15, j6);
                                                                    rg7 messagesStorage = s1.getMessagesStorage();
                                                                    int P0 = y57Var9.P0();
                                                                    messagesStorage.getClass();
                                                                    ej6 ej6Var = new ej6(i39);
                                                                    ArrayList arrayList16 = new ArrayList(i39);
                                                                    arrayList16.add(Integer.valueOf(P0));
                                                                    ej6Var.k(j6, arrayList16);
                                                                    messagesStorage.J(new hb7((Object) messagesStorage, (Object) ej6Var, (boolean) r3, (byte) 2));
                                                                    s1.getMessagesStorage().P0(j6, arrayList15, true, true, y57.c5(y57Var9.k) ? 9 : r3, i42);
                                                                    s1.getMessagesStorage().T1(j6, j7, arrayList15, null);
                                                                    ep7 notificationCenter = s1.getNotificationCenter();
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
                                                                    notificationCenter.k(ep7.v, objArr);
                                                                    if (!y57.c5(y57Var9.k) || y57Var9.a5()) {
                                                                        TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                        tL_deleteMessage.peer = s1.j1(y57.B0(y57Var9.k));
                                                                        TLRPC.Message message6 = y57Var9.k;
                                                                        tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                        tL_deleteMessage.id = y57Var9.P0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new pp0(r3));
                                                                    } else {
                                                                        TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                        tL_deleteWelcomeMessage.peer = s1.j1(y57.B0(y57Var9.k));
                                                                        tL_deleteWelcomeMessage.id = y57Var9.P0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new pp0(r3));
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
                                                                y57 y57Var10 = (y57) sparseArrayArr2[i47].valueAt(i49);
                                                                int i50 = i46;
                                                                long j12 = y57Var10.k.random_id;
                                                                if (j12 != 0 && y57Var10.D != 10) {
                                                                    arrayList6.add(Long.valueOf(j12));
                                                                }
                                                                i49++;
                                                                i46 = i50;
                                                            }
                                                        } else {
                                                            arrayList6 = null;
                                                        }
                                                        int i51 = i46;
                                                        ce7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                        sparseArrayArr2[i47].clear();
                                                        i47--;
                                                        i46 = i51;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        };
                                        if (z12) {
                                            hdVar2 = hdVar5;
                                            str2 = null;
                                            if (i35 == 1) {
                                                hdVar2.S = sc6.M0(2131751453, null);
                                            } else {
                                                hdVar2.S = sc6.a0(null, null, 2131751476, sc6.G(i35, "messages", new Object[0]));
                                            }
                                        } else if (i35 == 1) {
                                            str2 = null;
                                            hdVar2 = hdVar5;
                                            hdVar2.S = sc6.M0(2131743483, null);
                                        } else {
                                            hdVar2 = hdVar5;
                                            str2 = null;
                                            hdVar2.S = sc6.a0(null, null, 2131743484, sc6.G(i35, "messages", new Object[0]));
                                        }
                                        if (z12) {
                                            if (chat == null || !z9) {
                                                if (!z10 || z8 || i34 == i35) {
                                                    if (chat == null || !chat.megagroup || z15) {
                                                        if (i35 == 1) {
                                                            hdVar2.U = sc6.M0(2131754078, null);
                                                        } else {
                                                            hdVar2.U = sc6.M0(2131754086, null);
                                                        }
                                                    } else if (i35 == 1) {
                                                        hdVar2.U = sc6.M0((y57Var == null || !y57.c3(y57Var.k)) ? 2131754077 : 2131754078, null);
                                                    } else {
                                                        hdVar2.U = sc6.M0(2131754085, null);
                                                    }
                                                } else if (chat != null) {
                                                    hdVar2.U = sc6.a0("DeleteMessagesTextGroup", null, 2131751478, sc6.G(i34, "messages", new Object[0]));
                                                } else {
                                                    hdVar2.U = gl.T2(sc6.a0("DeleteMessagesText", null, 2131751479, sc6.G(i34, "messages", new Object[0]), cec.k(user, true)));
                                                }
                                            } else if (z10 && i34 != i35) {
                                                hdVar2.U = sc6.a0(null, null, 2131751477, sc6.G(i34, "messages", new Object[0]));
                                            } else if (i35 == 1) {
                                                hdVar2.U = sc6.M0(2131754078, null);
                                            } else {
                                                hdVar2.U = sc6.M0(2131754086, null);
                                            }
                                        } else if (i35 == 1) {
                                            hdVar2.U = sc6.M0(2131754048, str2);
                                        } else {
                                            hdVar2.U = sc6.M0(2131754049, str2);
                                        }
                                        if (y57Var == null) {
                                            z13 = y57Var.u3() && !y57.l3(y57Var.k);
                                            if (z13) {
                                                long j5 = ((TLRPC.TL_messageMediaGiveaway) y57Var.k.media).until_date * 1000;
                                                str3 = sc6.D0().t0().format(new Date(j5));
                                                z13 = System.currentTimeMillis() < j5;
                                            }
                                            str3 = null;
                                        } else if (i35 == 1) {
                                            boolean z23 = false;
                                            str3 = null;
                                            for (int i37 = 1; i37 >= 0; i37--) {
                                                for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                    y57 y57Var7 = (y57) sparseArrayArr[i37].valueAt(i38);
                                                    boolean z24 = y57Var7.u3() && !y57.l3(y57Var7.k);
                                                    if (z24) {
                                                        long j6 = ((TLRPC.TL_messageMediaGiveaway) y57Var7.k.media).until_date * 1000;
                                                        str3 = sc6.D0().t0().format(new Date(j6));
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
                                                int g = (int) ce7.s1(i36).l4.h.g(timeUnit);
                                                hdVar2.S = sc6.M0(2131743979, null);
                                                hdVar2.U = gl.T2(sc6.a0(null, null, 2131743978, Integer.valueOf(g)));
                                                alertDialog$Builder4.j(sc6.M0(2131743981, null), edVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else if (!z13 || z12) {
                                                alertDialog$Builder4.j(sc6.M0(z12 ? 2131746040 : 2131751555, null), edVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else {
                                                hdVar2.S = sc6.M0(2131753464, null);
                                                hdVar2.U = gl.T2(sc6.a0(null, null, 2131753465, str3));
                                                alertDialog$Builder4.h(sc6.M0(2131751555, null), edVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            }
                                        } else {
                                            int g2 = (int) ce7.s1(i36).l4.h.g(timeUnit);
                                            r8 = 0;
                                            hdVar2.S = sc6.M0(2131743982, null);
                                            hdVar2.U = gl.T2(sc6.a0(null, null, 2131743980, Integer.valueOf(g2)));
                                            AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                            alertDialog$Builder5.j(sc6.M0(2131743981, null), edVar);
                                            alertDialog$Builder = alertDialog$Builder5;
                                        }
                                        alertDialog$Builder.g(sc6.M0(2131752562, r8), r8);
                                        hdVar2.O = new DialogInterface.OnDismissListener() { // from class: zg
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b22 = b4;
                                                jm1 jm1Var22 = jm1Var;
                                                switch (b22) {
                                                    case 0:
                                                        jm1Var22.run();
                                                        break;
                                                    case 1:
                                                        if (jm1Var22 != null) {
                                                            jm1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (jm1Var22 != null) {
                                                            jm1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        eVar.showDialog(hdVar2);
                                        textView = (TextView) hdVar2.c(-1);
                                        if (textView != null) {
                                            nrb.X(textView, pqb.q7, r8);
                                        }
                                        textView2 = (TextView) hdVar2.c(-3);
                                        if (textView2 == null) {
                                            hdVar2.u0.setPadding(gl.M(12.0f), gl.M(0.0f), gl.M(8.0f), gl.M(12.0f));
                                            ((ViewGroup.MarginLayoutParams) hdVar2.u0.getLayoutParams()).topMargin = gl.M(-8.0f);
                                            nrb.X(textView2, pqb.q7, null);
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
                                hdVar = hdVar3;
                                i6 = 0;
                                z9 = false;
                                z10 = false;
                                hd hdVar52 = hdVar;
                                int i342 = i6;
                                final long j42 = j2;
                                int i352 = size;
                                boolean z222 = z2;
                                z12 = z;
                                final int i362 = i5;
                                final byte b42 = 1;
                                ed edVar2 = new ed() { // from class: bh
                                    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                    /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                    /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                    /* JADX WARN: Type inference failed for: r3v13 */
                                    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                    /* JADX WARN: Type inference failed for: r3v15 */
                                    @Override // ed
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void w(hd hdVar6, int i372) {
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
                                        long e = z232 ? pdc.h(i41).e() : j42;
                                        y57 y57Var72 = y57Var;
                                        TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                        long j9 = j;
                                        int i42 = i;
                                        boolean[] zArr2 = zArr;
                                        int i43 = i2;
                                        ArrayList arrayList9 = null;
                                        if (y57Var72 != null) {
                                            ArrayList arrayList10 = new ArrayList();
                                            ArrayList arrayList11 = new ArrayList();
                                            t57 t57Var2 = t57Var;
                                            if (t57Var2 != null) {
                                                ArrayList arrayList12 = t57Var2.d;
                                                c = 0;
                                                int i44 = 0;
                                                while (i44 < arrayList12.size()) {
                                                    y57 y57Var8 = (y57) arrayList12.get(i44);
                                                    int i45 = i41;
                                                    if (y57.c3(y57Var8.k)) {
                                                        arrayList10.add(y57Var8);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(y57Var8.e1()));
                                                        if (encryptedChat2 != null) {
                                                            j8 = e;
                                                            if (y57Var8.k.random_id != 0 && y57Var8.D != 10) {
                                                                if (arrayList9 == null) {
                                                                    arrayList9 = new ArrayList();
                                                                }
                                                                ArrayList arrayList13 = arrayList9;
                                                                arrayList13.add(Long.valueOf(y57Var8.k.random_id));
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
                                                if (y57.c3(y57Var72.k)) {
                                                    arrayList10.add(y57Var72);
                                                } else {
                                                    arrayList11.add(Integer.valueOf(y57Var72.e1()));
                                                    if (encryptedChat2 != null && y57Var72.k.random_id != 0 && y57Var72.D != 10) {
                                                        ArrayList arrayList14 = new ArrayList();
                                                        arrayList14.add(Long.valueOf(y57Var72.k.random_id));
                                                        arrayList7 = arrayList14;
                                                        long j10 = (j9 == 0 && (peer = y57Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                        if (arrayList11.isEmpty()) {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                            ce7.s1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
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
                                                            y57 y57Var9 = (y57) obj;
                                                            ce7 s1 = ce7.s1(i382);
                                                            ArrayList arrayList15 = new ArrayList();
                                                            arrayList15.add(Integer.valueOf(y57Var9.e1()));
                                                            if (j62 == 0 || !fg3.y(j62)) {
                                                                j7 = 0;
                                                            } else {
                                                                TLRPC.Chat M02 = s1.M0(Long.valueOf(-j62));
                                                                j7 = fd2.T(M02) ? M02.id : 0L;
                                                            }
                                                            s1.t3(arrayList15, j62);
                                                            rg7 messagesStorage = s1.getMessagesStorage();
                                                            int P0 = y57Var9.P0();
                                                            messagesStorage.getClass();
                                                            ej6 ej6Var = new ej6(i39);
                                                            ArrayList arrayList16 = new ArrayList(i39);
                                                            arrayList16.add(Integer.valueOf(P0));
                                                            ej6Var.k(j62, arrayList16);
                                                            messagesStorage.J(new hb7((Object) messagesStorage, (Object) ej6Var, (boolean) r3, (byte) 2));
                                                            s1.getMessagesStorage().P0(j62, arrayList15, true, true, y57.c5(y57Var9.k) ? 9 : r3, i42);
                                                            s1.getMessagesStorage().T1(j62, j7, arrayList15, null);
                                                            ep7 notificationCenter = s1.getNotificationCenter();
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
                                                            notificationCenter.k(ep7.v, objArr);
                                                            if (!y57.c5(y57Var9.k) || y57Var9.a5()) {
                                                                TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                tL_deleteMessage.peer = s1.j1(y57.B0(y57Var9.k));
                                                                TLRPC.Message message6 = y57Var9.k;
                                                                tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                tL_deleteMessage.id = y57Var9.P0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new pp0(r3));
                                                            } else {
                                                                TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                tL_deleteWelcomeMessage.peer = s1.j1(y57.B0(y57Var9.k));
                                                                tL_deleteWelcomeMessage.id = y57Var9.P0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new pp0(r3));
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
                                                        y57 y57Var10 = (y57) sparseArrayArr2[i47].valueAt(i49);
                                                        int i50 = i46;
                                                        long j12 = y57Var10.k.random_id;
                                                        if (j12 != 0 && y57Var10.D != 10) {
                                                            arrayList6.add(Long.valueOf(j12));
                                                        }
                                                        i49++;
                                                        i46 = i50;
                                                    }
                                                } else {
                                                    arrayList6 = null;
                                                }
                                                int i51 = i46;
                                                ce7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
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
                                if (y57Var == null) {
                                }
                                TimeUnit timeUnit2 = TimeUnit.HOURS;
                                if (z6) {
                                }
                                alertDialog$Builder.g(sc6.M0(2131752562, r8), r8);
                                hdVar2.O = new DialogInterface.OnDismissListener() { // from class: zg
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b22 = b42;
                                        jm1 jm1Var22 = jm1Var;
                                        switch (b22) {
                                            case 0:
                                                jm1Var22.run();
                                                break;
                                            case 1:
                                                if (jm1Var22 != null) {
                                                    jm1Var22.run();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (jm1Var22 != null) {
                                                    jm1Var22.run();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                eVar.showDialog(hdVar2);
                                textView = (TextView) hdVar2.c(-1);
                                if (textView != null) {
                                }
                                textView2 = (TextView) hdVar2.c(-3);
                                if (textView2 == null) {
                                }
                            }

                            public static hd z(LaunchActivity launchActivity) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                String M0 = sc6.M0(2131748463, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = sc6.M0(2131748464, null);
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.j(sc6.M0(2131748466, null), new od(launchActivity, (byte) 2));
                                return hdVar;
                            }
                        }
