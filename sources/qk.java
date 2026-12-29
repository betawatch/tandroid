// default package

import android.app.Activity;
import android.app.Dialog;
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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class qk {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static ze A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder X2 = nm.X2(fj6.M0(2131746836, null));
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = X2;
        int i = yle.F5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, yle.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(fj6.M0(2131746832, null), new hg(activity, (byte) 0));
        alertDialog$Builder.g(fj6.M0(2131751695, null), null);
        return zeVar;
    }

    public static ze B(Activity activity, boolean z, k2d k2dVar, vm7 vm7Var, ule uleVar) {
        int[] iArr = new int[1];
        String[] strArr = {fj6.M0(2131745140, null), fj6.M0(2131745139, null), fj6.M0(2131745138, null), fj6.M0(2131745137, null)};
        LinearLayout m = sh4.m(activity, 1);
        m.setPadding(0, 0, 0, nm.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(fj6.M0(2131748480, null));
        } else if (k2dVar != null) {
            textView.setText(fj6.a0(null, null, 2131748477, faf.k(k2dVar, true)));
        } else {
            textView.setText(fj6.M0(2131748478, null));
        }
        ane.X(textView, yle.d5, uleVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((fj6.a0 ? 5 : 3) | 48);
        byte b = 4;
        m.addView(textView, euh.t(-2, -2, (fj6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            qc9 qc9Var = new qc9(activity, uleVar);
            qc9Var.d = (byte) 42;
            qc9Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            qc9Var.setTag(Integer.valueOf(i));
            a(qc9Var, yle.a7, yle.y5, uleVar);
            qc9Var.b(strArr[i], iArr[0] == i);
            m.addView(qc9Var);
            qc9Var.setOnClickListener(new eh(iArr, m));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, activity);
        ze zeVar = alertDialog$Builder.a;
        if (z) {
            zeVar.V = fj6.M0(2131748479, null);
        } else {
            int i2 = yle.F5;
            int f = uleVar != null ? uleVar.f(i2) : yle.v0(null, i2, false);
            zeVar.f0 = new roa(activity, 0);
            zeVar.g0 = f;
            zeVar.h0 = -1;
            if (uleVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(fj6.M0(2131744982, null), new n(iArr, vm7Var, b));
        alertDialog$Builder.h(fj6.M0(2131752532, null), null);
        return zeVar;
    }

    public static dz0 C(final long j, final long j2, final ule uleVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        dz0 j3 = nu8.j(eVar.getParentActivity(), false, 1, uleVar);
        j3.R = fj6.M0(2131747456, null);
        j3.S = true;
        CharSequence[] charSequenceArr = {fj6.a0("MuteFor", null, 2131747913, fj6.G(1, "Hours", new Object[0])), fj6.a0("MuteFor", null, 2131747913, fj6.G(8, "Hours", new Object[0])), fj6.a0("MuteFor", null, 2131747913, fj6.G(2, "Days", new Object[0])), fj6.M0(2131747914, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: li
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                int i2;
                if (i == 0) {
                    i2 = 0;
                } else {
                    int i3 = 1;
                    if (i != 1) {
                        i3 = 2;
                        if (i != 2) {
                            i3 = 3;
                        }
                    }
                    i2 = i3;
                }
                dz7.n(t9f.w0).T(j, i2, j2);
                e eVar2 = eVar;
                if (v41.a(eVar2)) {
                    v41.z(eVar2, i2, 0, uleVar).j();
                }
            }
        };
        j3.O = charSequenceArr;
        j3.N = onClickListener;
        return j3;
    }

    public static void D(Context context, ule uleVar, ok okVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = yle.d5;
        if (uleVar != null) {
            v0 = uleVar.f(i);
            v02 = uleVar.f(yle.b5);
            uleVar.f(yle.sj);
            uleVar.f(yle.wj);
            uleVar.f(yle.y8);
            uleVar.f(yle.A8);
            uleVar.f(yle.c6);
            v03 = uleVar.f(yle.Bi);
            v04 = uleVar.f(yle.xi);
            v05 = uleVar.f(yle.zi);
        } else {
            v0 = yle.v0(null, i, false);
            v02 = yle.v0(null, yle.b5, false);
            yle.v0(null, yle.sj, false);
            yle.v0(null, yle.wj, false);
            yle.v0(null, yle.y8, false);
            yle.v0(null, yle.A8, false);
            yle.v0(null, yle.c6, false);
            v03 = yle.v0(null, yle.Bi, false);
            v04 = yle.v0(null, yle.xi, false);
            v05 = yle.v0(null, yle.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        j75 j75Var = new j75(context, uleVar);
        ((dz0) j75Var.b).x0 = false;
        int[] iArr = {30, 60, ex7.E1, ex7.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        fk fkVar = new fk(context, uleVar, iArr);
        fkVar.setMinValue(0);
        fkVar.setMaxValue(20);
        fkVar.setTextColor(v0);
        fkVar.setValue(0);
        byte b = 1;
        fkVar.setFormatter(new hi(iArr, b));
        bk bkVar = new bk(context, fkVar, b);
        bkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        bkVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131747911, null));
        textView.setTextColor(v0);
        eu2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 12));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        bkVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        yb ybVar = new yb(context, (byte) 10);
        linearLayout.addView(fkVar, euh.l(1.0f, 0, ex7.s4));
        fkVar.setOnValueChangedListener(new sh((byte) 19));
        ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        ybVar.setGravity(17);
        ybVar.setTextColor(v03);
        ybVar.setTextSize(1, 14.0f);
        ybVar.setTypeface(nm.o());
        int M = nm.M(8.0f);
        ybVar.setBackgroundDrawable(yle.h0(M, M, M, M, i2, i3, i3));
        ybVar.setText(fj6.M0(2131753820, null));
        bkVar.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
        ybVar.setOnClickListener(new th((Object) iArr, (Object) fkVar, (Object) okVar, (Object) j75Var, (byte) 2));
        dz0 dz0Var = (dz0) j75Var.b;
        dz0Var.Q = bkVar;
        dz0Var.show();
        dz0Var.p0(v02);
        dz0Var.E(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        HashMap hashMap = new HashMap();
        int i = yle.F5;
        hashMap.put("info1", Integer.valueOf(yle.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(yle.v0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, yle.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        zeVar.a0 = true;
        alertDialog$Builder.j(fj6.M0(2131751964, null), null);
        zeVar.X = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ze F(Activity activity, long j, final long j2, int i, final Runnable runnable, ule uleVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = mk7.w1(t9f.w0).c4;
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
            charSequenceArr = new String[]{fj6.M0(2131747412, null), fj6.M0(2131747414, null), fj6.M0(2131747413, null), fj6.M0(2131747415, null), fj6.M0(2131747411, null)};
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
                charSequenceArr2[0] = fj6.M0(2131747414, null);
                charSequenceArr2[1] = fj6.M0(2131747413, null);
                charSequenceArr2[c] = fj6.M0(2131747415, null);
                charSequenceArr2[3] = fj6.M0(2131747411, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = fj6.M0(2131747414, null);
            charSequenceArr22[1] = fj6.M0(2131747413, null);
            charSequenceArr22[c] = fj6.M0(2131747415, null);
            charSequenceArr22[3] = fj6.M0(2131747411, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = sh4.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, uleVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            qc9 qc9Var = new qc9(activity, uleVar);
            qc9Var.setPadding(nm.M(4.0f), i7, nm.M(4.0f), i7);
            qc9Var.setTag(Integer.valueOf(i8));
            a(qc9Var, yle.a7, yle.y5, uleVar);
            qc9Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            m.addView(qc9Var);
            qc9Var.setOnClickListener(new View.OnClickListener() { // from class: ph
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = mk7.w1(t9f.w0).c4.edit();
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
                        dz7.n(t9f.w0).f(j4, j2);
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
                        dz7.n(t9f.w0).g(i13);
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
        String M0 = fj6.M0(2131747438, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(fj6.M0(2131752532, null), null);
        return zeVar;
    }

    public static void G(int i, long j, y73 y73Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            fi fiVar = new fi(i, j, y73Var, context, photo);
            dz0 dz0Var = new dz0(1, (ule) y73Var, context, true);
            dz0Var.D();
            dz0Var.R = fj6.M0(2131745741, null);
            dz0Var.S = true;
            CharSequence[] charSequenceArr = {fj6.M0(2131745750, null), fj6.M0(2131745756, null), fj6.M0(2131745749, null), fj6.M0(2131745758, null), fj6.M0(2131745755, null), fj6.M0(2131745753, null), fj6.M0(2131745752, null), fj6.M0(2131745754, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            gi giVar = new gi(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, y73Var, fiVar, (byte) 0);
            dz0Var.O = charSequenceArr;
            dz0Var.P = iArr;
            dz0Var.N = giVar;
            dz0Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r2v44, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.view.View, android.widget.TextView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [jg7] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static j75 H(final Context context, final long j, long j2, int i, boolean z, final ok okVar, Runnable runnable, nk nkVar, ule uleVar) {
        ?? r22;
        lj ljVar;
        Context context2;
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        boolean[] zArr;
        c08 c08Var;
        long j3;
        int i2;
        r7 r7Var;
        boolean[] zArr2;
        long j4;
        int[] iArr;
        String[] strArr;
        FrameLayout frameLayout2;
        boolean[] zArr3;
        int i3;
        int[] iArr2;
        float f;
        int i4;
        lj ljVar2;
        float f2;
        final Calendar calendar;
        String[] strArr2;
        FrameLayout frameLayout3;
        r7 r7Var2;
        ?? r8;
        final r7 r7Var3;
        dz0 dz0Var;
        int i5;
        lc9 lc9Var;
        k2d b2;
        h3d h3dVar;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = t9f.h(t9f.w0).e();
        final j75 j75Var = new j75(context, uleVar);
        ((dz0) j75Var.b).x0 = false;
        c08 c08Var2 = new c08(context, uleVar);
        int i6 = nkVar.a;
        int i7 = nkVar.c;
        int i8 = nkVar.b;
        c08Var2.setTextColor(i6);
        c08Var2.setTextOffset(nm.M(10.0f));
        c08Var2.setItemCount(5);
        final oj ojVar = new oj(context, uleVar);
        ojVar.setWrapSelectorWheel(true);
        ojVar.setAllItemsCount(24);
        ojVar.setItemCount(5);
        ojVar.setTextColor(i6);
        ojVar.setTextOffset(-nm.M(10.0f));
        final pj pjVar = new pj(context, uleVar);
        pjVar.setWrapSelectorWheel(true);
        pjVar.setAllItemsCount(60);
        pjVar.setItemCount(5);
        pjVar.setTextColor(i6);
        pjVar.setTextOffset(-nm.M(34.0f));
        ?? frameLayout4 = new FrameLayout(context);
        lj ljVar3 = new lj(context, c08Var2, ojVar, pjVar, (byte) 1);
        ljVar3.setClipToPadding(false);
        ljVar3.setClipChildren(false);
        ljVar3.setOrientation(1);
        frameLayout4.addView(ljVar3, euh.c(-1.0f, -1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout4.addView(frameLayout5, euh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout6 = new FrameLayout(context);
        ljVar3.addView(frameLayout6, euh.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(fj6.M0(2131745037, null));
        } else {
            r22 = 0;
            textView.setText(fj6.M0(2131745388, null));
        }
        textView.setTextColor(i6);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        frameLayout6.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 13));
        boolean[] zArr4 = new boolean[1];
        zArr4[r22] = true;
        if (!gj3.D(j) || j == e || (b2 = mk7.w1(t9f.w0).b2(Long.valueOf(j))) == null || b2.bot || (h3dVar = b2.status) == null || h3dVar.expires <= 0) {
            ljVar = ljVar3;
            context2 = context;
            viewGroup = frameLayout6;
            frameLayout = frameLayout5;
            zArr = zArr4;
            c08Var = c08Var2;
            j3 = e;
            i2 = -1;
            r7Var = null;
        } else {
            String k = faf.k(b2, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            frameLayout = frameLayout5;
            zArr = zArr4;
            ljVar = ljVar3;
            c08Var = c08Var2;
            j3 = e;
            i2 = -1;
            r7 r7Var4 = new r7(context, null, 0, nkVar.a, false, uleVar);
            context2 = context;
            r7Var4.setLongClickEnabled(z2);
            r7Var4.setSubMenuOpenSide(2);
            r7Var4.setIcon(R.drawable.ic_ab_other);
            r7Var4.setBackground(yle.d0(i7, 1, -1));
            viewGroup = frameLayout6;
            viewGroup.addView(r7Var4, euh.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var4.g(1, fj6.a0(null, null, 2131745379, str));
            r7Var4.setContentDescription(fj6.M0(2131754834, null));
            r7Var = r7Var4;
        }
        byte b = 12;
        if (r7Var != null) {
            r7Var.setOnClickListener(new s(r7Var, nkVar, b));
            zArr2 = zArr;
            r7Var.setDelegate(new ag((Object) okVar, (Object) zArr2, (Object) j75Var, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        lc9 lc9Var2 = new lc9(context2);
        final ic9 ic9Var = new ic9(R.raw.notify_toggle, nm.M(24.0f), nm.M(24.0f), true, null);
        ic9Var.F(true);
        ic9Var.h = true;
        ic9Var.start();
        ic9Var.I(40);
        ic9Var.L(40);
        lc9Var2.setScaleType(ImageView.ScaleType.CENTER);
        lc9Var2.setAnimation(ic9Var);
        lc9Var2.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
        lc9Var2.setBackground(yle.d0(i7, 1, i2));
        viewGroup.addView(lc9Var2, euh.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        lj ljVar4 = ljVar;
        ljVar4.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final yb ybVar = new yb(context2, (byte) 4);
        linearLayout.addView(c08Var, euh.l(0.5f, 0, ex7.s4));
        c08Var.setMinValue(0);
        c08Var.setMaxValue(365);
        c08Var.setWrapSelectorWheel(false);
        c08Var.setFormatter(new pb3((byte) 19));
        final c08 c08Var3 = c08Var;
        final long j5 = j3;
        a08 a08Var = new a08() { // from class: qg
            @Override // a08
            public final void f(c08 c08Var4, int i9) {
                qk.g(yb.this, null, 0L, 0L, j5 == j ? 1 : 0, c08Var3, ojVar, pjVar);
            }
        };
        c08Var3.setOnValueChangedListener(a08Var);
        ojVar.setMinValue(0);
        ojVar.setMaxValue(23);
        linearLayout.addView(ojVar, euh.l(0.2f, 0, ex7.s4));
        ojVar.setFormatter(new pb3((byte) 21));
        ojVar.setOnValueChangedListener(a08Var);
        pjVar.setMinValue(0);
        pjVar.setMaxValue(59);
        pjVar.setValue(0);
        pjVar.setFormatter(new pb3((byte) 22));
        linearLayout.addView(pjVar, euh.l(0.3f, 0, ex7.s4));
        pjVar.setOnValueChangedListener(a08Var);
        if (j2 <= 0 || j2 == 2147483646) {
            j4 = j5;
        } else {
            long j6 = 1000 * j2;
            j4 = j5;
            calendar2.setTimeInMillis(System.currentTimeMillis());
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            calendar2.set(11, 0);
            int timeInMillis = (int) ((j6 - calendar2.getTimeInMillis()) / 86400000);
            calendar2.setTimeInMillis(j6);
            if (timeInMillis >= 0) {
                pjVar.setValue(calendar2.get(12));
                ojVar.setValue(calendar2.get(11));
                c08Var3.setValue(timeInMillis);
            }
        }
        final boolean[] zArr5 = {true};
        g(ybVar, null, 0L, 0L, j4 == j ? 1 : 0, c08Var3, ojVar, pjVar);
        if (ConnectionsManager.getInstance(t9f.w0).isTestBackend()) {
            iArr = new int[]{0, 60, ex7.W4, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{fj6.M0(2131748106, null), "Every minute", "Every 5 minutes", fj6.M0(2131748108, null), fj6.M0(2131748105, null), fj6.M0(2131748109, null), fj6.M0(2131748107, null), fj6.M0(2131748111, null), fj6.M0(2131748110, null), fj6.M0(2131748104, null)};
            frameLayout2 = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            frameLayout2 = null;
            strArr = new String[]{fj6.M0(2131748106, null), fj6.M0(2131748108, null), fj6.M0(2131748105, null), fj6.M0(2131748109, null), fj6.M0(2131748107, null), fj6.M0(2131748111, null), fj6.M0(2131748110, null), fj6.M0(2131748104, null)};
        }
        if (z) {
            zArr3 = zArr2;
            i3 = i8;
            iArr2 = iArr;
            f = 34.0f;
            i4 = 0;
            ljVar2 = ljVar4;
            f2 = 14.0f;
            calendar = calendar2;
            strArr2 = strArr;
            frameLayout3 = frameLayout2;
            r7Var2 = r7Var;
            r8 = frameLayout3;
        } else {
            ?? frameLayout7 = new FrameLayout(context2);
            f2 = 14.0f;
            int s = yle.s(i8, yle.q1(0.075f, i6));
            int q1 = yle.q1(0.1f, i6);
            zArr3 = zArr2;
            ?? textView2 = new TextView(context2);
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i6);
            textView2.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
            int M = nm.M(14.0f);
            int s2 = yle.s(s, q1);
            textView2.setBackground(yle.h0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            strArr2 = strArr;
            f = 34.0f;
            calendar = calendar2;
            i3 = i8;
            int[] iArr4 = iArr;
            i4 = 0;
            jg7 jg7Var = new jg7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            jg7Var.run();
            frameLayout7.addView(textView2, euh.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ?? r2 = ljVar4;
            r2.addView(frameLayout7, euh.o(-1, -2));
            r7 r7Var5 = r7Var;
            r8 = jg7Var;
            r7Var2 = r7Var5;
            frameLayout2 = textView2;
            frameLayout3 = frameLayout7;
            ljVar2 = r2;
        }
        r7 r7Var6 = r7Var2;
        ybVar.setPadding(nm.M(f), i4, nm.M(f), i4);
        ybVar.setGravity(17);
        ybVar.setTextColor(nkVar.g);
        ybVar.setTextSize(1, f2);
        ybVar.setTypeface(nm.o());
        int i9 = nkVar.h;
        float[] fArr = new float[1];
        fArr[i4] = 24.0f;
        ybVar.setBackground(qle.e(i9, fArr));
        ljVar2.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
        int i10 = i3;
        final long j7 = j4;
        final boolean[] zArr6 = zArr3;
        ybVar.setOnClickListener(new View.OnClickListener() { // from class: jh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr5[0] = false;
                int i11 = j7 == j ? 1 : 0;
                c08 c08Var4 = c08Var3;
                oj ojVar2 = ojVar;
                pj pjVar2 = pjVar;
                boolean g = qk.g(null, null, 0L, 0L, i11, c08Var4, ojVar2, pjVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar3 = calendar;
                calendar3.setTimeInMillis(currentTimeMillis);
                calendar3.add(6, c08Var4.getValue());
                calendar3.set(11, ojVar2.getValue());
                calendar3.set(12, pjVar2.getValue());
                if (g) {
                    calendar3.set(13, 0);
                    calendar3.set(14, 0);
                }
                okVar.C((int) (calendar3.getTimeInMillis() / 1000), iArr3[0], zArr6[0]);
                ((dz0) j75Var.b).z0.run();
            }
        });
        dz0 dz0Var2 = (dz0) j75Var.b;
        dz0Var2.Q = frameLayout4;
        dz0Var2.show();
        dz0Var2.setOnDismissListener(new nh(runnable, zArr5));
        dz0Var2.p0(i10);
        dz0Var2.E(i10);
        if (frameLayout2 != null) {
            r7Var3 = r7Var6;
            String[] strArr3 = strArr2;
            i5 = 1;
            lc9Var = lc9Var2;
            dz0Var = dz0Var2;
            frameLayout2.setOnClickListener(new ri(frameLayout, uleVar, dz0Var, frameLayout3, iArr2, strArr3, iArr3, (jg7) r8));
        } else {
            r7Var3 = r7Var6;
            dz0Var = dz0Var2;
            i5 = 1;
            lc9Var = lc9Var2;
        }
        final an5[] an5VarArr = new an5[i5];
        final dz0 dz0Var3 = dz0Var;
        final boolean[] zArr7 = zArr3;
        lc9Var.setOnClickListener(new View.OnClickListener() { // from class: of
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr8 = zArr7;
                byte b3 = 0;
                boolean z3 = zArr8[0];
                zArr8[0] = !z3;
                ic9 ic9Var2 = ic9Var;
                int i11 = ic9Var2.e0;
                if (z3) {
                    if (i11 < 40) {
                        ic9Var2.I(40);
                    }
                    ic9Var2.L(80);
                    ic9Var2.start();
                } else {
                    if (i11 >= 40) {
                        ic9Var2.I(0);
                    }
                    ic9Var2.L(40);
                    ic9Var2.start();
                }
                an5[] an5VarArr2 = an5VarArr;
                an5 an5Var = an5VarArr2[0];
                if (an5Var != null) {
                    an5Var.f(true);
                    an5VarArr2[0] = null;
                }
                mk7 w1 = mk7.w1(t9f.w0);
                long j8 = j;
                k2d b22 = w1.b2(Long.valueOf(j8));
                bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(-j8));
                an5 an5Var2 = new an5(context, 3);
                an5VarArr2[0] = an5Var2;
                an5Var2.t();
                an5Var2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                an5Var2.s(20.0f);
                an5Var2.u(nm.M(12.0f), nm.M(4.0f), yle.q1(0.25f, -16777216));
                if (qe2.V(O0)) {
                    M0 = fj6.M0(zArr8[0] ? 2131745383 : 2131745387, null);
                } else if (O0 != null || b22 == null) {
                    M0 = fj6.M0(zArr8[0] ? 2131745381 : 2131745385, null);
                } else if (j8 == j7) {
                    M0 = fj6.M0(zArr8[0] ? 2131745380 : 2131745384, null);
                } else {
                    M0 = fj6.a0(null, null, zArr8[0] ? 2131745382 : 2131745386, faf.l(b22));
                }
                an5Var2.v(M0);
                an5Var2.d = 5000L;
                an5Var2.p(1.0f, -((r7Var3 != null ? 42 : -8) + 20));
                an5Var2.u0 = new ni(an5Var2, b3);
                dz0 dz0Var4 = dz0Var3;
                dz0Var4.b.setClipToPadding(false);
                dz0Var4.b.setClipChildren(false);
                dz0Var4.b.addView(an5Var2, euh.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                an5Var2.y();
            }
        });
        return j75Var;
    }

    public static j75 I(Context context, long j, ok okVar, ule uleVar) {
        return H(context, j, -1L, 0, false, okVar, null, new nk(uleVar), uleVar);
    }

    public static void J(Context context, long j, ok okVar) {
        H(context, j, -1L, 0, false, okVar, null, new nk(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, ule uleVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        if (str == null) {
            str = fj6.M0(R.string.AppName, null);
        }
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(str3, new cg(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static ze M(Context context, ule uleVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = charSequence;
        alertDialog$Builder.j(str2, new cg(runnable, (byte) 4));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        return zeVar;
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, ule uleVar, an7 an7Var) {
        Activity X = nm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        ze[] zeVarArr = new ze[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        pk pkVar = new pk(context);
        pkVar.setTextSize(1, 16.0f);
        int i2 = yle.d5;
        ane.X(pkVar, i2, uleVar);
        ane.D(pkVar, yle.Gi, uleVar);
        pkVar.setHint(str3);
        pkVar.setFocusable(true);
        pkVar.setInputType(147457);
        pkVar.setImeOptions(6);
        pkVar.setMaxLines(10);
        pkVar.setPadding(nm.M(16.0f), nm.M(11.0f), nm.M(16.0f), nm.M(11.0f));
        pkVar.setCursorWidth(1.5f);
        pkVar.B(yle.k6, uleVar);
        if (str4 != null) {
            pkVar.setText(str4);
        }
        pkVar.setOnEditorActionListener(new sg(pkVar, i, an7Var, zeVarArr, currentFocus, (byte) 0));
        pkVar.addTextChangedListener(new rj(i, pkVar));
        ShapeDrawable Z = yle.Z(nm.M(22.0f), yle.q1(0.06f, yle.u0(i2, uleVar)));
        wme K = ane.K(0.06f, i2);
        pkVar.setBackground(Z);
        ane.j(pkVar, Z, K, null, uleVar);
        LinearLayout j = y69.j(context, 1);
        j.addView(pkVar, euh.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        zeVar.a = Math.min(nm.M(320.0f), (nm.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new tg(pkVar, i, an7Var, b));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new pb3((byte) 20));
        zeVarArr[0] = zeVar;
        if (eVar != null) {
            nm.Z2(X, eVar.getClassGuid());
        }
        ze zeVar2 = zeVarArr[0];
        zeVar2.n0 = false;
        zeVar2.setOnDismissListener(new ug(pkVar, eVar, X, b));
        zeVarArr[0].setOnShowListener(new vg(pkVar, b));
        zeVarArr[0].show();
        pkVar.setSelection(pkVar.getText().length());
    }

    public static void P(Context context, e eVar, ule uleVar, an7 an7Var) {
        O(context, eVar, fj6.M0(2131744219, null), fj6.M0(2131744226, null), fj6.M0(2131744200, null), null, 12, fj6.M0(2131751676, null), uleVar, an7Var);
    }

    public static j75 Q(Context context, long j, final ok okVar, ule uleVar, int i) {
        kk kkVar;
        int v0 = yle.v0(null, yle.d5, false);
        int v02 = yle.v0(null, yle.b5, false);
        yle.v0(null, yle.sj, false);
        yle.v0(null, yle.wj, false);
        yle.v0(null, yle.y8, false);
        yle.v0(null, yle.A8, false);
        int i2 = yle.c6;
        yle.v0(null, i2, false);
        int v03 = yle.v0(null, yle.Bi, false);
        int v04 = yle.v0(null, yle.xi, false);
        yle.v0(null, yle.zi, false);
        if (context == null) {
            return null;
        }
        final j75 j75Var = new j75(context, uleVar);
        ((dz0) j75Var.b).x0 = false;
        final c08 c08Var = new c08(context, uleVar);
        c08Var.setTextColor(v0);
        c08Var.setTextOffset(nm.M(10.0f));
        c08Var.setItemCount(5);
        final kk kkVar2 = new kk(context, uleVar);
        kkVar2.setWrapSelectorWheel(true);
        kkVar2.setAllItemsCount(24);
        kkVar2.setItemCount(5);
        kkVar2.setTextColor(v0);
        kkVar2.setTextOffset(-nm.M(10.0f));
        final lk lkVar = new lk(context, uleVar);
        lkVar.setWrapSelectorWheel(true);
        lkVar.setAllItemsCount(60);
        lkVar.setItemCount(5);
        lkVar.setTextColor(v0);
        lkVar.setTextOffset(-nm.M(34.0f));
        lj ljVar = new lj(context, c08Var, kkVar2, lkVar, (byte) 6);
        ljVar.setOrientation(1);
        LinearLayout j2 = y69.j(context, 1);
        ljVar.addView(j2, euh.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(i == 1 ? 2131743789 : 2131746626, null));
        textView.setTextColor(v0);
        eu2.t(textView, 1, 20.0f);
        j2.addView(textView, euh.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new q8((byte) 2));
        TextView textView2 = new TextView(context);
        ane.X(textView2, yle.t6, uleVar);
        eu2.q(14.0f, 1, 2131746625, textView2, null);
        j2.addView(textView2, euh.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new q8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ljVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i3 = calendar.get(1);
        ou2 ou2Var = mk7.w1(t9f.w0).r4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ou2Var.g(timeUnit) << 1;
        final long g2 = mk7.w1(t9f.w0).r4.j.g(timeUnit) - 86400;
        final yb ybVar = new yb(context, (byte) 12);
        linearLayout.addView(c08Var, euh.l(0.5f, 0, ex7.s4));
        c08Var.setMinValue(0);
        c08Var.setMaxValue(365);
        c08Var.setWrapSelectorWheel(false);
        c08Var.setFormatter(new xf(i3, (byte) 1));
        final int i4 = i == 1 ? 5 : 3;
        a08 a08Var = new a08() { // from class: lh
            @Override // a08
            public final void f(c08 c08Var2, int i5) {
                qk.g(yb.this, null, g, g2, i4, c08Var, kkVar2, lkVar);
            }
        };
        c08Var.setOnValueChangedListener(a08Var);
        kkVar2.setMinValue(0);
        kkVar2.setMaxValue(23);
        linearLayout.addView(kkVar2, euh.l(0.2f, 0, ex7.s4));
        kkVar2.setFormatter(new pb3((byte) 24));
        kkVar2.setOnValueChangedListener(a08Var);
        lkVar.setMinValue(0);
        lkVar.setMaxValue(59);
        lkVar.setValue(0);
        lkVar.setFormatter(new pb3((byte) 25));
        linearLayout.addView(lkVar, euh.l(0.3f, 0, ex7.s4));
        lkVar.setOnValueChangedListener(a08Var);
        if (j <= 0 || j == 2147483646) {
            kkVar = kkVar2;
        } else {
            long j3 = 1000 * j;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            kkVar = kkVar2;
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                lkVar.setValue(calendar.get(12));
                kkVar.setValue(calendar.get(11));
                c08Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        final kk kkVar3 = kkVar;
        g(ybVar, null, g, g2, i4, c08Var, kkVar3, lkVar);
        ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        ybVar.setGravity(17);
        ybVar.setTextColor(v03);
        ybVar.setTextSize(1, 14.0f);
        ybVar.setTypeface(nm.o());
        ybVar.setBackground(qle.e(v04, 8.0f));
        ljVar.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 4));
        final int i5 = i4;
        ybVar.setOnClickListener(new View.OnClickListener() { // from class: mh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i5;
                c08 c08Var2 = c08Var;
                kk kkVar4 = kkVar3;
                lk lkVar2 = lkVar;
                boolean g3 = qk.g(null, null, j4, j5, b, c08Var2, kkVar4, lkVar2);
                long epochMilli = LocalDate.now().plusDays(c08Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, kkVar4.getValue());
                calendar2.set(12, lkVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                okVar.C((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((dz0) j75Var.b).z0.run();
            }
        });
        u0i.b(ybVar, 0.02f, 1.2f);
        yb ybVar2 = new yb(context, (byte) 13);
        ybVar2.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        ybVar2.setGravity(17);
        ybVar2.setText(fj6.M0(i == 1 ? 2131748072 : 2131746623, null));
        ybVar2.setTextColor(v04);
        ybVar2.setTextSize(1, 14.0f);
        int M = nm.M(8.0f);
        int i6 = yle.X5;
        int v05 = yle.v0(null, i6, false);
        int v06 = yle.v0(null, i2, false);
        qw9 h0 = yle.h0(M, M, M, M, v05, v06, v06);
        wme M2 = ane.M(i6);
        wme M3 = ane.M(i2);
        ybVar2.setBackground(h0);
        ane.j(ybVar2, h0, M2, M3, null);
        ljVar.addView(ybVar2, euh.t(-1, 48, 83, 16, 0, 16, 16));
        ybVar2.setOnClickListener(new b0(zArr, okVar, j75Var, (byte) 3));
        u0i.b(ybVar2, 0.02f, 1.2f);
        dz0 dz0Var = (dz0) j75Var.b;
        dz0Var.Q = ljVar;
        dz0Var.show();
        dz0Var.setOnDismissListener(new h5(zArr));
        dz0Var.p0(v02);
        dz0Var.E(v02);
        return j75Var;
    }

    public static ze R(e eVar, ule uleVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        od6 od6Var = new od6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(fj6.M0(2131753938, null).replace("\n", "<br>")));
        byte b = 0;
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
        int i = 0;
        while (true) {
            byte b2 = 1;
            if (i >= uRLSpanArr.length) {
                od6Var.setText(spannableString);
                od6Var.setTextSize(1, 16.0f);
                ane.G(od6Var, yle.e5, uleVar);
                ane.C(od6Var, yle.f5, uleVar);
                od6Var.setPadding(nm.M(23.0f), 0, nm.M(23.0f), 0);
                od6Var.setMovementMethod(new jm(b));
                ane.X(od6Var, yle.d5, uleVar);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, eVar.getParentActivity());
                alertDialog$Builder.n(od6Var);
                String M0 = fj6.M0(2131753939, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                alertDialog$Builder.j(fj6.M0(2131753937, null), new h6(eVar, (byte) 2));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                return zeVar;
            }
            URLSpan uRLSpan = uRLSpanArr[i];
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new jj(uRLSpan.getURL(), eVar, b2), spanStart, spanEnd, 0);
            i++;
        }
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, ule uleVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        alertDialog$Builder.a.V = fj6.M0(2131748193, null);
        c08 c08Var = new c08(context, null);
        c08Var.setMinValue(0);
        c08Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            c08Var.setValue(i);
        } else if (i == 30) {
            c08Var.setValue(16);
        } else if (i == 60) {
            c08Var.setValue(17);
        } else if (i == 3600) {
            c08Var.setValue(18);
        } else if (i == 86400) {
            c08Var.setValue(19);
        } else if (i == 604800) {
            c08Var.setValue(20);
        } else if (i == 0) {
            c08Var.setValue(0);
        }
        c08Var.setFormatter(new sh((byte) 10));
        alertDialog$Builder.n(c08Var);
        alertDialog$Builder.g(fj6.M0(2131751277, null), new n(encryptedChat, c08Var, (byte) 6));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, xle xleVar, wle wleVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        pk pkVar = new pk(parentActivity);
        String str2 = null;
        pkVar.setBackground(null);
        ane.F(pkVar, yle.o5, yle.p5, yle.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = fj6.M0(2131747859, null);
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131751676, null), new xha((byte) 7));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(nm.X2(fj6.M0(2131751037, null)));
        } else {
            textView.setText(fj6.M0(2131751038, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(nm.M(23.0f), nm.M(12.0f), nm.M(23.0f), nm.M(6.0f));
        int i3 = yle.d5;
        ane.X(textView, i3, null);
        linearLayout.addView(textView, euh.o(-1, -2));
        pkVar.setTextSize(1, 16.0f);
        ane.X(pkVar, i3, null);
        pkVar.setMaxLines(1);
        pkVar.setLines(1);
        pkVar.setInputType(16385);
        pkVar.setGravity(51);
        pkVar.setSingleLine(true);
        pkVar.setImeOptions(6);
        pkVar.B(yle.A6, null);
        pkVar.setCursorSize(nm.M(20.0f));
        pkVar.setCursorWidth(1.5f);
        pkVar.setPadding(0, nm.M(4.0f), 0, 0);
        linearLayout.addView(pkVar, euh.t(-1, 36, 51, 24, 6, 24, 0));
        pkVar.setOnEditorActionListener(new xi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        h50.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        h50.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        h50.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        h50.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        h50.s(16711680, hashMap, "Red", 16711807, "Rose");
        h50.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        h50.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        h50.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        h50.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        h50.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        h50.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        h50.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        h50.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        h50.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        h50.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        h50.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        h50.s(65280, hashMap, "Green", 43115, "Jade");
        h50.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        h50.s(776785, hashMap, "Malachite", 10026904, "Mint");
        h50.s(11394989, hashMap, "Moss", 3234721, "Azure");
        h50.s(ex7.d4, hashMap, "Blue", 18347, "Cobalt");
        h50.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        h50.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        h50.s(128, hashMap, "Navy", 3101086, "Sapphire");
        h50.s(7788522, hashMap, "Sky", 32896, "Teal");
        h50.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        h50.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        h50.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        h50.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        h50.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        h50.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        h50.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        h50.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        h50.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        h50.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        h50.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        h50.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        h50.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        h50.s(15653316, hashMap, "Almond", 16776656, "Cream");
        h50.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        h50.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        h50.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        h50.s(16777215, hashMap, "White", 8421504, "Gray");
        h50.s(0, hashMap, "Black", 15266260, "Chrome");
        h50.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        h50.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        h50.s(2499381, hashMap, "Steel", 5220413, "Apple");
        h50.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        h50.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        wle i4 = wleVar == null ? yle.B0().i(false) : wleVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = nm.q(yle.q0())[0];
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
            str = zt6.q((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        pkVar.setText(str);
        pkVar.setSelection(pkVar.length());
        vg vgVar = new vg(pkVar, b);
        ze zeVar = alertDialog$Builder.a;
        zeVar.setOnShowListener(vgVar);
        eVar.showDialog(zeVar);
        pkVar.requestFocus();
        zeVar.d(-1).setOnClickListener(new yi(eVar, pkVar, wleVar, xleVar, zeVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, ubf ubfVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int v0 = yle.v0(null, yle.d5, false);
        int v02 = yle.v0(null, yle.b5, false);
        yle.v0(null, yle.sj, false);
        yle.v0(null, yle.wj, false);
        yle.v0(null, yle.y8, false);
        yle.v0(null, yle.A8, false);
        yle.v0(null, yle.c6, false);
        yle.v0(null, yle.Bi, false);
        yle.v0(null, yle.xi, false);
        yle.v0(null, yle.zi, false);
        final byte b2 = 1;
        dz0 j = nu8.j(activity, false, 1, null);
        j.x0 = false;
        kj kjVar = new kj(activity, null);
        lj ljVar = new lj(activity, kjVar);
        ljVar.setOrientation(0);
        ljVar.setWeightSum(1.0f);
        kjVar.setAllItemsCount(24);
        kjVar.setItemCount(5);
        kjVar.setTextColor(v0);
        kjVar.setGravity(5);
        kjVar.setTextOffset(-nm.M(12.0f));
        mj mjVar = new mj(activity, null);
        mjVar.setWrapSelectorWheel(true);
        mjVar.setAllItemsCount(60);
        mjVar.setItemCount(5);
        mjVar.setTextColor(v0);
        mjVar.setGravity(3);
        mjVar.setTextOffset(nm.M(12.0f));
        final zh zhVar = new zh(i2, i3, kjVar, mjVar, i, ljVar);
        ljVar.addView(kjVar, euh.l(0.5f, 0, ex7.s4));
        kjVar.setFormatter(new sh((byte) 8));
        kjVar.setOnValueChangedListener(new a08() { // from class: ai
            @Override // a08
            public final void f(c08 c08Var, int i4) {
                byte b3 = b;
                zh zhVar2 = zhVar;
                switch (b3) {
                    case 0:
                        zhVar2.a(Boolean.TRUE);
                        break;
                    default:
                        zhVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        ljVar.addView(mjVar, euh.l(0.5f, 0, ex7.s4));
        mjVar.setFormatter(new sh((byte) 9));
        mjVar.setOnValueChangedListener(new a08() { // from class: ai
            @Override // a08
            public final void f(c08 c08Var, int i4) {
                byte b3 = b2;
                zh zhVar2 = zhVar;
                switch (b3) {
                    case 0:
                        zhVar2.a(Boolean.TRUE);
                        break;
                    default:
                        zhVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        zhVar.a(Boolean.FALSE);
        nj njVar = new nj(activity, kjVar, mjVar);
        njVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 8));
        njVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
        njVar.addView(ljVar, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        w61 w61Var = new w61(null, activity, true);
        w61Var.setRoundRadius(24);
        w61Var.i(fj6.M0(2131745195, null), false, true);
        w61Var.setOnClickListener(new g5(r1, b2));
        njVar.addView(w61Var, euh.t(-1, 48, 0, 16, 12, 16, 12));
        j.Q = njVar;
        j.show();
        j.setOnDismissListener(new ug(ubfVar, kjVar, mjVar, b2));
        j.p0(v02);
        j.E(v02);
        dz0[] dz0VarArr = {j};
    }

    public static ze V(Activity activity, final long j, final long j2, String str, final Runnable runnable, ule uleVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = mk7.w1(t9f.w0).c4;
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
            strArr = new String[]{fj6.M0(2131743028, null), fj6.M0(2131744889, null), fj6.M0(2131748329, null), fj6.M0(2131743027, null)};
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
            strArr = new String[]{fj6.M0(2131743027, null), fj6.M0(2131743028, null), fj6.M0(2131744889, null), fj6.M0(2131748329, null), fj6.M0(2131747353, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = sh4.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            qc9 qc9Var = new qc9(activity, uleVar);
            qc9Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            qc9Var.setTag(Integer.valueOf(i3));
            a(qc9Var, yle.a7, yle.y5, uleVar);
            qc9Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            m.addView(qc9Var);
            qc9Var.setOnClickListener(new View.OnClickListener() { // from class: gh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = mk7.w1(t9f.w0).c4.edit();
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
                        dz7.n(t9f.w0).f(j3, j2);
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
                            dz7.n(t9f.w0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            dz7.n(t9f.w0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = t9f.w0;
                            if (equals) {
                                dz7.n(i6).g(4);
                            } else {
                                dz7.n(i6).g(1);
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
        String M0 = fj6.M0(2131743029, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(fj6.M0(2131752532, null), null);
        return zeVar;
    }

    public static ze W(Context context, ule uleVar, String[] strArr, int i, String str, String str2, pv2 pv2Var) {
        ule uleVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    uleVar2 = uleVar;
                    z = true;
                    break;
                }
            }
        }
        uleVar2 = uleVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, context);
        int i2 = yle.F5;
        alertDialog$Builder.l(i, 72, yle.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder X2 = nm.X2(str);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = X2;
        alertDialog$Builder.j(fj6.M0(z ? 2131746832 : 2131752852, null), new rh(z, (Object) context, (Object) atomicBoolean, (Object) pv2Var, (byte) 0));
        alertDialog$Builder.g(fj6.M0(2131752847, null), new n(atomicBoolean, pv2Var, (byte) 3));
        zeVar.setOnDismissListener(new yg(atomicBoolean, pv2Var, b));
        return zeVar;
    }

    public static void X(int i, long j, int i2, ubf ubfVar) {
        Y(i, j, i2, ubfVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, ubf ubfVar, long j2) {
        ule y73Var;
        ule uleVar;
        bxb bxbVar;
        char c;
        Activity activity;
        long Q1 = mk7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = gj3.j(mk7.w1(i).R2(j));
        }
        long j3 = i2 * Q1;
        h7b.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            ubfVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = Q1;
        final vh vhVar = new vh(i, j3, j, ubfVar, j4, (byte) 0);
        if (j4 <= mk7.w1(i).d4.getLong(nu8.n(j, "ask_paid_message_", "_price"), 0L)) {
            vhVar.run();
            return true;
        }
        Activity v0 = nm.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.s0().W0()) {
            if (T == null) {
                uleVar = null;
                String r = gj3.r(i, j);
                if (qe2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) nm.X2(fj6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, fj6.M0(2131748160, null), spannableStringBuilder, fj6.M0(2131748173, null), fj6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ubf() { // from class: vf
                    @Override // ubf
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = mk7.w1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(nu8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            h7b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        nm.h3(vhVar);
                    }
                }, uleVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                y73Var = T.getResourceProvider();
                uleVar = y73Var;
                String r2 = gj3.r(i, j);
                if (qe2.o0(i, j)) {
                    r2 = lt4.h(i, j);
                } else if (T instanceof yv1) {
                    yv1 yv1Var = (yv1) T;
                    if (yv1Var.z4 && yv1Var.a() == j && (bxbVar = yv1Var.y4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = gj3.r(i, -bxbVar.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) nm.X2(fj6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) nm.X2(fj6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) nm.X2(fj6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) nm.X2(fj6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, fj6.M0(2131748160, null), spannableStringBuilder2, fj6.M0(2131748173, null), fj6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ubf() { // from class: vf
                            @Override // ubf
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = mk7.w1(i4).d4.edit();
                                    long j5 = j;
                                    edit.putLong(nu8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    h7b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                nm.h3(vhVar);
                            }
                        }, uleVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) nm.X2(fj6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, fj6.M0(2131748160, null), spannableStringBuilder22, fj6.M0(2131748173, null), fj6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ubf() { // from class: vf
                    @Override // ubf
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = mk7.w1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(nu8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            h7b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        nm.h3(vhVar);
                    }
                }, uleVar, true);
                return true;
            }
        }
        y73Var = new y73();
        uleVar = y73Var;
        String r22 = gj3.r(i, j);
        if (qe2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) nm.X2(fj6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, fj6.M0(2131748160, null), spannableStringBuilder222, fj6.M0(2131748173, null), fj6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ubf() { // from class: vf
            @Override // ubf
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = mk7.w1(i4).d4.edit();
                    long j5 = j;
                    edit.putLong(nu8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    h7b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                nm.h3(vhVar);
            }
        }, uleVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, ubf ubfVar) {
        ule y73Var;
        ule uleVar;
        if (arrayList.isEmpty()) {
            ubfVar.a(new HashMap());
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
            long Q1 = mk7.w1(i).Q1(longValue);
            if (Q1 <= j && longValue > j) {
                Q1 = gj3.j(mk7.w1(i).R2(longValue));
            }
            hashMap.put(l, Long.valueOf(Q1));
            j2 += Q1;
            long j3 = j;
            h7b.v(i, false).P.put(l, Integer.valueOf(i2));
            if (Q1 > j3) {
                i5++;
            }
            if (Q1 > j3 && z && mk7.w1(i).d4.getLong(nu8.n(longValue, "ask_paid_message_", "_price"), j3) < Q1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            ubfVar.a(hashMap);
            return false;
        }
        Activity v0 = nm.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.s0().W0()) {
            if (T == null) {
                uleVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) nm.X2(fj6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) nm.X2(fj6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fj6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, fj6.M0(2131748160, null), spannableStringBuilder, fj6.M0(2131748173, null), fj6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new uf(i, max, uleVar, ubfVar, v0, arrayList, hashMap), uleVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                y73Var = T.getResourceProvider();
                uleVar = y73Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) nm.X2(fj6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) nm.X2(fj6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fj6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, fj6.M0(2131748160, null), spannableStringBuilder2, fj6.M0(2131748173, null), fj6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new uf(i, max, uleVar, ubfVar, v0, arrayList, hashMap), uleVar, true);
                return true;
            }
        }
        y73Var = new y73();
        uleVar = y73Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) nm.X2(fj6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) nm.X2(fj6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fj6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, fj6.M0(2131748160, null), spannableStringBuilder22, fj6.M0(2131748173, null), fj6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new uf(i, max, uleVar, ubfVar, v0, arrayList, hashMap), uleVar, true);
        return true;
    }

    public static void a(qc9 qc9Var, int i, int i2, ule uleVar) {
        for (int i3 = 0; i3 < qc9Var.getChildCount(); i3++) {
            View childAt = qc9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                ane.O((RadioButton) childAt, i, i2, uleVar);
                return;
            }
        }
        qc9Var.a(yle.u0(i, uleVar), yle.u0(i2, uleVar));
    }

    public static boolean a0(int i, long j) {
        long Q1 = mk7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = gj3.j(mk7.w1(i).R2(j));
        }
        return Q1 > 0 && Q1 > mk7.w1(i).d4.getLong(nu8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(c08 c08Var, c08 c08Var2, c08 c08Var3) {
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
        c08Var3.setMaxValue(i5);
        c08Var3.setMinValue(i2);
        int value = c08Var3.getValue();
        c08Var2.setMaxValue(value == i5 ? i6 : 11);
        c08Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = c08Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        c08Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        c08Var.setMinValue(i);
    }

    public static void b0(pk pkVar, ze zeVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            nm.x1(pkVar);
            String obj = pkVar.getText().toString();
            int i = yle.a;
            xle xleVar = new xle();
            xleVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            xleVar.a = obj;
            yle.e0 = yle.b1(yle.I.m0);
            xleVar.I = t9f.w0;
            yle.w1(xleVar, true, true, false);
            ex7.e().k(ex7.x4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), xleVar);
            zeVar.dismiss();
            SharedPreferences g1 = mk7.g1();
            if (g1.getBoolean("themehint", false)) {
                return;
            }
            g1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), fj6.M0(2131751633, null), 1).show();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public static long c(w61 w61Var, c08 c08Var, c08 c08Var2, c08 c08Var3, c08 c08Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((c08Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (c08Var2.getValue() - 120) % 12);
        c08Var.setMinValue(1);
        c08Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = c08Var.getValue();
        int value3 = c08Var3.getValue();
        int value4 = c08Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (w61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            w61Var.setText(fj6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Dialog c0(final int i, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (tL_error != null && tL_error.code != 406 && (str = tL_error.text) != null && !"SIM_BIND_REQUIRED".equals(str)) {
            if (!"SIM_BIND_LIMITED".equals(tL_error.text)) {
                if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                    final long l = h7b.l(tLObject);
                    if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                        m = gj3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    } else if (tLObject instanceof v5e) {
                        m = gj3.m(((v5e) tLObject).peer);
                    } else if (tLObject instanceof u5e) {
                        m = gj3.m(((u5e) tLObject).peer);
                    } else if (tLObject instanceof b0e) {
                        m = gj3.m(((b0e) tLObject).to_peer);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                        m = gj3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                    } else {
                        j = 0;
                        if (l > 0) {
                            h7b.v(i, false).n(new Runnable() { // from class: ji
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ule y73Var;
                                    Activity v0 = nm.v0();
                                    e T = LaunchActivity.T();
                                    if (!PhotoViewer.s0().W0()) {
                                        if (T == null) {
                                            y73Var = null;
                                        } else if (!T.hasShownSheet()) {
                                            y73Var = T.getResourceProvider();
                                        }
                                        ule uleVar = y73Var;
                                        int i2 = i;
                                        long j2 = j;
                                        new a9b(v0, uleVar, l, 13, gj3.r(i2, j2), new sd((byte) 10), j2).show();
                                    }
                                    y73Var = new y73();
                                    ule uleVar2 = y73Var;
                                    int i22 = i;
                                    long j22 = j;
                                    new a9b(v0, uleVar2, l, 13, gj3.r(i22, j22), new sd((byte) 10), j22).show();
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
                        r0(eVar, fj6.M0(2131749008, null), fj6.M0(2131749009, null), null);
                        return null;
                    }
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                    if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                        long m2 = gj3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                        if (m2 >= 0) {
                            str2 = faf.k(mk7.w1(i).b2(Long.valueOf(m2)), true);
                        } else {
                            bxb O0 = mk7.w1(i).O0(Long.valueOf(-m2));
                            str2 = O0 != null ? O0.title : "";
                        }
                        r0(eVar == null ? LaunchActivity.R() : eVar, fj6.M0(2131748145, null), fj6.a0(null, null, 2131748146, str2), null);
                        mk7.w1(i).o2(0, m2);
                        return null;
                    }
                    boolean z2 = tLObject instanceof t3e;
                    if (z2 || (tLObject instanceof nyd) || (tLObject instanceof myd) || (tLObject instanceof m6e)) {
                        g8c g8cVar = z2 ? ((t3e) tLObject).peer : tLObject instanceof m6e ? ((m6e) tLObject).peer : null;
                        e R = eVar == null ? LaunchActivity.R() : eVar;
                        if (tL_error.text.contains("USER_IS_BLOCKED")) {
                            r0(R, fj6.M0(2131748895, null), fj6.M0(2131748894, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                            r0(R, fj6.M0(2131748895, null), fj6.M0(2131748886, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                            if (g8cVar instanceof q8c) {
                                r0(R, fj6.M0(2131748895, null), fj6.M0(2131748900, null), null);
                                return null;
                            }
                            r0(R, fj6.M0(2131748895, null), fj6.M0(2131748901, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                            r0(R, fj6.M0(2131748895, null), fj6.M0(2131748897, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                            r0(R, fj6.M0(2131748895, null), fj6.M0(2131748899, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                            r0(R, fj6.M0(2131748895, null), fj6.M0(2131748896, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                            r0(R, fj6.M0(2131748895, null), fj6.M0(2131748898, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                            r0(R, fj6.M0(2131748895, null), fj6.M0(2131748893, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            j0(tL_error.text, R);
                            return null;
                        }
                        r0(R, fj6.M0(2131748895, null), fj6.M0(2131751028, null) + "\n" + tL_error.text, null);
                    } else {
                        if ((tLObject instanceof yod) || (tLObject instanceof gnd)) {
                            e R2 = eVar == null ? LaunchActivity.R() : eVar;
                            if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                                r0(R2, null, fj6.M0(2131748821, null), null);
                                return null;
                            }
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                r0(R2, null, fj6.M0(2131750605, null), null);
                                return null;
                            }
                            if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                                u0(R2.getParentActivity(), fj6.M0(2131743235, null), true);
                                return null;
                            }
                            r0(R2, null, fj6.M0(2131751028, null) + "\n" + tL_error.text, null);
                            return null;
                        }
                        boolean z3 = tLObject instanceof xtd;
                        int i2 = ex7.O0;
                        if (z3 || (tLObject instanceof etd) || (tLObject instanceof wtd) || (tLObject instanceof iyd) || (tLObject instanceof l6e) || (tLObject instanceof ftd) || (tLObject instanceof qzd) || (tLObject instanceof pzd) || (tLObject instanceof x3e) || (tLObject instanceof dbe)) {
                            String str3 = tL_error.text;
                            if (eVar != null) {
                                if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                    e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                    return null;
                                }
                                if (eVar.getParentActivity() != null) {
                                    eVar.showDialog(new kb6(5, i, null, eVar.getParentActivity(), eVar));
                                    return null;
                                }
                                if (z3 || (tLObject instanceof wtd)) {
                                    eVar.presentFragment(new eve(0));
                                    return null;
                                }
                                eVar.presentFragment(new eve(1));
                                return null;
                            }
                            if (str3.equals("PEER_FLOOD")) {
                                ex7.f(i).k(i2, 1);
                                return null;
                            }
                        } else {
                            if (tLObject instanceof uyd) {
                                e R3 = eVar == null ? LaunchActivity.R() : eVar;
                                if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R3.getParentActivity() != null) {
                                        R3.showDialog(new kb6(5, i, null, R3.getParentActivity(), R3));
                                        return null;
                                    }
                                    R3.presentFragment(new eve(2));
                                    return null;
                                }
                                e eVar2 = R3;
                                if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                    j0(tL_error.text, eVar2);
                                    return null;
                                }
                                e0(tL_error, eVar2, false, false, tLObject);
                                return null;
                            }
                            if (tLObject instanceof ysd) {
                                e R4 = eVar == null ? LaunchActivity.R() : eVar;
                                if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R4.getParentActivity() != null) {
                                        R4.showDialog(new kb6(5, i, null, R4.getParentActivity(), R4));
                                        return null;
                                    }
                                    R4.presentFragment(new eve(2));
                                    return null;
                                }
                                e eVar3 = R4;
                                if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                    j0(tL_error.text, eVar3);
                                    return null;
                                }
                                e0(tL_error, eVar3, false, false, tLObject);
                                return null;
                            }
                            if (tLObject instanceof xzd) {
                                if (!tL_error.text.equals("MESSAGE_NOT_MODIFIED")) {
                                    if (eVar != null) {
                                        r0(eVar, null, fj6.M0(2131751194, null), null);
                                        return null;
                                    }
                                    t0(fj6.M0(2131751194, null), null);
                                    return null;
                                }
                            } else {
                                if (z || (tLObject instanceof wwd) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof u5e) || (tLObject instanceof b0e) || (tLObject instanceof v5e) || (tLObject instanceof z5e)) {
                                    long m3 = z ? gj3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? gj3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof wwd ? gj3.m(((wwd) tLObject).peer) : tLObject instanceof u5e ? gj3.m(((u5e) tLObject).peer) : tLObject instanceof b0e ? gj3.m(((b0e) tLObject).to_peer) : tLObject instanceof v5e ? gj3.m(((v5e) tLObject).peer) : tLObject instanceof z5e ? gj3.m(((z5e) tLObject).peer) : 0L;
                                    String str4 = tL_error.text;
                                    if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                        String str5 = tL_error.text;
                                        str5.getClass();
                                        switch (str5) {
                                            case "USER_BANNED_IN_CHANNEL":
                                                ex7.f(i).k(i2, 5);
                                                return null;
                                            case "PEER_FLOOD":
                                                ex7.f(i).k(i2, 0);
                                                return null;
                                            case "SCHEDULE_TOO_MUCH":
                                                t0(fj6.M0(2131748135, null), eVar);
                                                return null;
                                        }
                                    }
                                    String str6 = tL_error.text;
                                    bxb O02 = m3 < 0 ? mk7.w1(i).O0(Long.valueOf(-m3)) : null;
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
                                        Method dump skipped, instructions count: 2654
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: qk.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):android.app.Dialog");
                                }

                                public static void d(c08 c08Var, c08 c08Var2, c08 c08Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i = 1;
                                    int i2 = calendar.get(1);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(5);
                                    c08Var3.setMinValue(i2);
                                    int value = c08Var3.getValue();
                                    c08Var2.setMinValue(value == i2 ? i3 : 0);
                                    int value2 = c08Var2.getValue();
                                    if (value == i2 && value2 == i3) {
                                        i = i4;
                                    }
                                    c08Var.setMinValue(i);
                                }

                                public static void d0(Context context, ule uleVar, String str, d5d d5dVar, final ubf ubfVar, s72 s72Var) {
                                    Activity X = nm.X(context);
                                    final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                    final ze[] zeVarArr = new ze[1];
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                                    String M0 = fj6.M0(2131746684, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = fj6.M0(2131746685, null);
                                    final xj xjVar = new xj(context);
                                    xjVar.setTextSize(1, 16.0f);
                                    int i = yle.d5;
                                    ane.X(xjVar, i, uleVar);
                                    ane.D(xjVar, yle.Gi, uleVar);
                                    xjVar.setHint(fj6.M0(2131746683, null));
                                    xjVar.setInputType(17);
                                    xjVar.setImeOptions(6);
                                    xjVar.setMaxLines(10);
                                    xjVar.setSingleLine(false);
                                    xjVar.setPadding(nm.M(16.0f), nm.M(13.0f), nm.M(16.0f), nm.M(13.0f));
                                    xjVar.setCursorWidth(1.5f);
                                    xjVar.B(yle.k6, uleVar);
                                    if (str != null) {
                                        xjVar.setText(str);
                                        xjVar.setSelection(str.length());
                                    }
                                    xjVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: bi
                                        @Override // android.widget.TextView.OnEditorActionListener
                                        public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                            if (i2 != 6) {
                                                return false;
                                            }
                                            xj xjVar2 = xj.this;
                                            String trim = xjVar2.getText().toString().trim();
                                            if (!(TextUtils.isEmpty(trim) ? false : qk.a.matcher(trim.trim()).matches())) {
                                                nm.E3(xjVar2);
                                                return true;
                                            }
                                            ubfVar.a(trim);
                                            ze zeVar2 = zeVarArr[0];
                                            if (zeVar2 != null) {
                                                zeVar2.dismiss();
                                            }
                                            View view = currentFocus;
                                            if (view != null) {
                                                view.requestFocus();
                                            }
                                            return true;
                                        }
                                    });
                                    ShapeDrawable Z = yle.Z(nm.M(22.0f), yle.q1(0.06f, yle.u0(i, uleVar)));
                                    wme K = ane.K(0.06f, i);
                                    xjVar.setBackground(Z);
                                    ane.j(xjVar, Z, K, null, uleVar);
                                    LinearLayout j = y69.j(context, 1);
                                    j.addView(xjVar, euh.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                    int i2 = mzf.f;
                                    if (d5dVar != null && (d5dVar.site_name != null || d5dVar.title != null || d5dVar.description != null || d5dVar.photo != null || d5dVar.document != null)) {
                                        mzf mzfVar = new mzf(context, uleVar);
                                        mzfVar.setWebPage(d5dVar);
                                        j.addView(mzfVar, euh.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.b();
                                    alertDialog$Builder.n(j);
                                    zeVar.a = Math.min(nm.M(320.0f), (nm.q.x * 85) / 100);
                                    alertDialog$Builder.j(fj6.M0(2131751277, null), new n(xjVar, ubfVar, (byte) 5));
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), new sh((byte) 11));
                                    if (s72Var != null) {
                                        alertDialog$Builder.h(fj6.M0(2131751521, null), new l0(s72Var, (byte) 16));
                                    }
                                    zeVarArr[0] = zeVar;
                                    zeVar.n0 = false;
                                    zeVar.setOnDismissListener(new n1(xjVar, (byte) 2));
                                    zeVarArr[0].setOnShowListener(new ci(xjVar, b));
                                    zeVarArr[0].show();
                                    TextView textView = (TextView) zeVarArr[0].d(-3);
                                    if (textView != null) {
                                        ane.X(textView, yle.k7, null);
                                    }
                                }

                                public static void e(TextView textView, c08 c08Var, vj vjVar, wj wjVar) {
                                    int value = c08Var.getValue();
                                    int value2 = vjVar.getValue();
                                    int value3 = wjVar.getValue();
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
                                    textView.setText(fj6.a0(null, null, 2131746705, fj6.a0(null, null, 2131746704, i > 0 ? fj6.G(i, "Days", new Object[0]) : "", i2 > 0 ? fj6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? fj6.G(i3, "Minutes", new Object[0]) : "").trim()));
                                }

                                public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                    AlertDialog$Builder alertDialog$Builder;
                                    ze zeVar;
                                    byte b;
                                    if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = fj6.M0(R.string.AppName, null);
                                    zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    String str = tL_error.text;
                                    str.getClass();
                                    b = 1;
                                    switch (str) {
                                        case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                            zeVar.X = fj6.M0(2131748364, null);
                                            break;
                                        case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                            zeVar.X = fj6.M0(2131746123, null);
                                            break;
                                        case "USERS_TOO_FEW":
                                            zeVar.X = fj6.M0(2131751671, null);
                                            break;
                                        case "USER_BLOCKED":
                                        case "USER_BOT":
                                        case "USER_ID_INVALID":
                                            if (!z) {
                                                zeVar.X = fj6.M0(2131749031, null);
                                                break;
                                            } else {
                                                zeVar.X = fj6.M0(2131752195, null);
                                                break;
                                            }
                                        case "USER_RESTRICTED":
                                            zeVar.X = fj6.M0(2131743143, null);
                                            break;
                                        case "PEER_FLOOD":
                                            zeVar.X = fj6.M0(2131747662, null);
                                            alertDialog$Builder.g(fj6.M0(2131747932, null), new h6(eVar, b));
                                            break;
                                        case "BOTS_TOO_MUCH":
                                            if (!z) {
                                                zeVar.X = fj6.M0(2131749029, null);
                                                break;
                                            } else {
                                                zeVar.X = fj6.M0(2131752193, null);
                                                break;
                                            }
                                        case "USER_KICKED":
                                        case "CHAT_ADMIN_BAN_REQUIRED":
                                            if (!(tLObject instanceof wtd)) {
                                                zeVar.X = fj6.M0(2131754470, null);
                                                break;
                                            } else {
                                                zeVar.X = fj6.M0(2131754357, null);
                                                break;
                                            }
                                        case "YOU_BLOCKED_USER":
                                            zeVar.X = fj6.M0(2131742153, null);
                                            break;
                                        case "USER_ADMIN_INVALID":
                                            zeVar.X = fj6.M0(2131754458, null);
                                            break;
                                        case "USERS_TOO_MUCH":
                                            if (!z) {
                                                zeVar.X = fj6.M0(2131749032, null);
                                                break;
                                            } else {
                                                zeVar.X = fj6.M0(2131752196, null);
                                                break;
                                            }
                                        case "ADMINS_TOO_MUCH":
                                            if (!z) {
                                                zeVar.X = fj6.M0(2131749030, null);
                                                break;
                                            } else {
                                                zeVar.X = fj6.M0(2131752194, null);
                                                break;
                                            }
                                        case "CHANNELS_TOO_MUCH":
                                            zeVar.V = fj6.M0(2131752207, null);
                                            if (!(tLObject instanceof ysd)) {
                                                zeVar.X = fj6.M0(2131752208, null);
                                                break;
                                            } else {
                                                zeVar.X = fj6.M0(2131752209, null);
                                                break;
                                            }
                                        case "USER_CHANNELS_TOO_MUCH":
                                            zeVar.V = fj6.M0(2131752207, null);
                                            zeVar.X = fj6.M0(2131743172, null);
                                            break;
                                        case "USER_NOT_MUTUAL_CONTACT":
                                            if (!z) {
                                                zeVar.X = fj6.M0(2131749028, null);
                                                break;
                                            } else {
                                                zeVar.X = fj6.M0(2131752192, null);
                                                break;
                                            }
                                        case "CHAT_ADMIN_INVITE_REQUIRED":
                                            zeVar.X = fj6.M0(2131754469, null);
                                            break;
                                        case "USER_PRIVACY_RESTRICTED":
                                            if (!z2) {
                                                if (!z) {
                                                    zeVar.X = fj6.M0(2131748751, null);
                                                    break;
                                                } else {
                                                    zeVar.X = fj6.M0(2131748754, null);
                                                    break;
                                                }
                                            } else {
                                                zeVar.X = fj6.M0(2131748753, null);
                                                break;
                                            }
                                        case "USER_ALREADY_PARTICIPANT":
                                            zeVar.V = fj6.M0(2131742716, null);
                                            zeVar.X = fj6.M0(2131742786, null);
                                            break;
                                        default:
                                            zeVar.X = fj6.M0(2131751028, null) + "\n" + tL_error.text;
                                            break;
                                    }
                                    h50.v(null, 2131747363, alertDialog$Builder, null);
                                }

                                public static void f(int i, bxb bxbVar, efd efdVar) {
                                    k2d k2dVar;
                                    if (efdVar == null || efdVar.missing_invitees.isEmpty() || bxbVar == null) {
                                        return;
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList<ejc> arrayList4 = efdVar.missing_invitees;
                                    int size = arrayList4.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        ejc ejcVar = arrayList4.get(i2);
                                        i2++;
                                        ejc ejcVar2 = ejcVar;
                                        if (efdVar.updates != null) {
                                            for (int i3 = 0; i3 < efdVar.updates.users.size(); i3++) {
                                                k2dVar = efdVar.updates.users.get(i3);
                                                if (k2dVar.id == ejcVar2.user_id) {
                                                    break;
                                                }
                                            }
                                        }
                                        k2dVar = null;
                                        if (k2dVar == null) {
                                            k2dVar = mk7.w1(i).b2(Long.valueOf(ejcVar2.user_id));
                                        }
                                        if (k2dVar != null) {
                                            arrayList.add(k2dVar);
                                            if (ejcVar2.premium_required_for_pm) {
                                                arrayList2.add(Long.valueOf(k2dVar.id));
                                            }
                                            if (ejcVar2.premium_would_allow_invite) {
                                                arrayList3.add(Long.valueOf(k2dVar.id));
                                            }
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        return;
                                    }
                                    nm.i3(new xe7(i, (Object) bxbVar, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 2), 200L);
                                }

                                public static ze f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, ubf ubfVar, ule uleVar, boolean z) {
                                    if (activity == null) {
                                        ubfVar.a(Boolean.FALSE);
                                        return null;
                                    }
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, activity);
                                    oi2[] oi2VarArr = new oi2[1];
                                    boolean[] zArr = {false};
                                    yb ybVar = new yb(activity, (byte) 14);
                                    ex7.i(ybVar);
                                    ane.X(ybVar, yle.d5, uleVar);
                                    ybVar.setTextSize(1, 16.0f);
                                    byte b2 = 5;
                                    ybVar.setGravity((fj6.a0 ? 5 : 3) | 48);
                                    ybVar.setText(charSequence);
                                    fj fjVar = new fj(activity, oi2VarArr, (byte) 4);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.K = (byte) 6;
                                    alertDialog$Builder.n(fjVar);
                                    TextView textView = new TextView(activity);
                                    sh4.w(textView, yle.y8, uleVar, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((fj6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(str);
                                    fjVar.addView(textView, euh.d(-1, -2.0f, (fj6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                    fjVar.addView(ybVar, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                    if (!TextUtils.isEmpty(charSequence2)) {
                                        oi2 oi2Var = new oi2(1, uleVar, activity);
                                        oi2VarArr[0] = oi2Var;
                                        int i = yle.c6;
                                        qw9 d0 = yle.d0(yle.u0(i, uleVar), 7, nm.M(12.0f));
                                        wme M = ane.M(i);
                                        oi2Var.setBackground(d0);
                                        ane.j(oi2Var, d0, null, M, uleVar);
                                        oi2VarArr[0].setMultiline(true);
                                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) oi2VarArr[0].getCheckBoxView().getLayoutParams();
                                        layoutParams.topMargin = 0;
                                        layoutParams.gravity = (fj6.a0 ? 5 : 3) | 16;
                                        oi2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                        oi2VarArr[0].e(charSequence2, "", false, false, false);
                                        oi2VarArr[0].setPadding(fj6.a0 ? nm.M(4.0f) : 0, nm.M(12.0f), fj6.a0 ? 0 : nm.M(4.0f), nm.M(12.0f));
                                        fjVar.addView(oi2VarArr[0], euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                        oi2VarArr[0].setOnClickListener(new kf(zArr, b2));
                                    }
                                    alertDialog$Builder.j(str2, new ej(b, ubfVar, zArr));
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    if (z) {
                                        zeVar.Y0 = true;
                                    }
                                    zeVar.show();
                                    return zeVar;
                                }

                                public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, c08 c08Var, c08 c08Var2, c08 c08Var3) {
                                    long j3;
                                    int i2;
                                    long j4;
                                    int i3;
                                    int i4;
                                    int i5;
                                    boolean z;
                                    boolean z2;
                                    String G;
                                    int value = c08Var.getValue();
                                    int value2 = c08Var2.getValue();
                                    int value3 = c08Var3.getValue();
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
                                    c08Var.setMinValue(0);
                                    if (j6 > 0) {
                                        c08Var.setMaxValue(i3);
                                    }
                                    int value4 = c08Var.getValue();
                                    c08Var2.setMinValue(value4 == 0 ? i8 : 0);
                                    if (j6 > 0) {
                                        c08Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                    }
                                    int value5 = c08Var2.getValue();
                                    c08Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                    if (j6 > 0) {
                                        c08Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                    }
                                    int value6 = c08Var3.getValue();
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
                                        textView.setText(fj6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                    }
                                    if (textView2 != null) {
                                        int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                        if (i11 > 86400) {
                                            z2 = false;
                                            G = fj6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                        } else {
                                            z2 = false;
                                            z2 = false;
                                            z2 = false;
                                            G = i11 >= 3600 ? fj6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? fj6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : fj6.G(i11, "SecondsSchedule", new Object[0]);
                                        }
                                        if (textView2.getTag() != null) {
                                            z = true;
                                            Object[] objArr = new Object[1];
                                            objArr[z2 ? 1 : 0] = G;
                                            textView2.setText(fj6.a0("VoipChannelScheduleInfo", null, 2131742873, objArr));
                                        } else {
                                            z = true;
                                            Object[] objArr2 = new Object[1];
                                            objArr2[z2 ? 1 : 0] = G;
                                            textView2.setText(fj6.a0("VoipGroupScheduleInfo", null, 2131742752, objArr2));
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
                                /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String, re, ule] */
                                /* JADX WARN: Type inference failed for: r14v7 */
                                /* JADX WARN: Type inference failed for: r16v1 */
                                /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                                /* JADX WARN: Type inference failed for: r16v3 */
                                /* JADX WARN: Type inference failed for: r17v0, types: [oi2] */
                                /* JADX WARN: Type inference failed for: r23v0, types: [oi2] */
                                /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                                /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r9v0 */
                                /* JADX WARN: Type inference failed for: r9v1 */
                                /* JADX WARN: Type inference failed for: r9v5, types: [oi2[]] */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void g0(e eVar, long j, final k2d k2dVar, final bxb bxbVar, final TLRPC.EncryptedChat encryptedChat, final boolean z, dxb dxbVar, final vm7 vm7Var, ule uleVar) {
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
                                    final j5 accountInstance = eVar.getAccountInstance();
                                    ?? alertDialog$Builder = new AlertDialog$Builder(0, uleVar, eVar.getParentActivity());
                                    SharedPreferences sharedPreferences = mk7.w1(eVar.getCurrentAccount()).c4;
                                    int i = 1;
                                    if (encryptedChat == null) {
                                        j2 = j;
                                        if (!zt6.y("dialog_bar_report", j2, sharedPreferences, false)) {
                                            z2 = false;
                                            ze zeVar = alertDialog$Builder.a;
                                            if (k2dVar == null) {
                                                zeVar.V = fj6.a0("BlockUserTitle", null, 2131753639, faf.k(k2dVar, true));
                                                zeVar.X = nm.X2(fj6.a0("BlockUserAlert", null, 2131753645, faf.k(k2dVar, true)));
                                                String M02 = fj6.M0(2131753647, null);
                                                int i2 = 2;
                                                r9 = new oi2[2];
                                                int i3 = 0;
                                                ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                                linearLayout.setOrientation(1);
                                                int i4 = 0;
                                                while (i4 < i2) {
                                                    if (i4 != 0 || z2) {
                                                        oi2 oi2Var = new oi2(i, uleVar, eVar.getParentActivity());
                                                        r9[i4] = oi2Var;
                                                        oi2Var.setBackgroundDrawable(yle.L0(i3));
                                                        r9[i4].setTag(Integer.valueOf(i4));
                                                        if (i4 == 0) {
                                                            r9[i4].e(fj6.M0(2131751425, null), "", true, false, false);
                                                            str2 = M02;
                                                        } else {
                                                            str2 = M02;
                                                            r9[i4].e(fj6.a0("DeleteThisChat", null, 2131751405, new Object[i3]), "", true, false, false);
                                                        }
                                                        byte b = 0;
                                                        r9[i4].setPadding(fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                                                        linearLayout.addView(r9[i4], euh.o(-1, -2));
                                                        r9[i4].setOnClickListener(new si(r9, b));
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
                                                if (bxbVar == null || !z) {
                                                    str = null;
                                                    str = null;
                                                    zeVar.V = fj6.M0(2131745729, null);
                                                    if (!qe2.T(bxbVar) || bxbVar.megagroup) {
                                                        zeVar.X = fj6.M0(2131745733, null);
                                                    } else {
                                                        zeVar.X = fj6.M0(2131745734, null);
                                                    }
                                                } else {
                                                    zeVar.V = fj6.M0(2131745718, null);
                                                    if (dxbVar != null) {
                                                        qwb qwbVar = dxbVar.location;
                                                        if (qwbVar instanceof rwb) {
                                                            str = null;
                                                            zeVar.X = nm.X2(fj6.a0("ReportUnrelatedGroupText", null, 2131745717, ((rwb) qwbVar).address));
                                                        }
                                                    }
                                                    str = null;
                                                    zeVar.X = fj6.M0(2131745716, null);
                                                }
                                                M0 = fj6.M0(2131745759, str);
                                                r9 = str;
                                                r14 = str;
                                            }
                                            final oi2[] oi2VarArr = r9;
                                            final long j3 = j2;
                                            alertDialog$Builder.j(M0, new re() { // from class: ti
                                                @Override // re
                                                public final void u(ze zeVar2, int i5) {
                                                    oi2 oi2Var2;
                                                    k2d k2dVar2 = k2d.this;
                                                    j5 j5Var = accountInstance;
                                                    if (k2dVar2 != null) {
                                                        mk7.w1(j5Var.a).u(k2dVar2.id);
                                                    }
                                                    oi2[] oi2VarArr2 = oi2VarArr;
                                                    long j4 = j3;
                                                    bxb bxbVar2 = bxbVar;
                                                    if (oi2VarArr2 == null || ((oi2Var2 = oi2VarArr2[0]) != null && oi2Var2.b())) {
                                                        mk7.w1(j5Var.a).E4(j4, k2dVar2, bxbVar2, encryptedChat, bxbVar2 != null && z);
                                                    }
                                                    vm7 vm7Var2 = vm7Var;
                                                    if (oi2VarArr2 != null && !oi2VarArr2[1].b()) {
                                                        vm7Var2.a(0);
                                                        return;
                                                    }
                                                    if (bxbVar2 == null) {
                                                        mk7.w1(j5Var.a).V(0, j4, false);
                                                    } else if (qe2.r0(bxbVar2)) {
                                                        mk7.w1(j5Var.a).V(0, j4, false);
                                                    } else {
                                                        int i6 = j5Var.a;
                                                        mk7.w1(i6).e0(-j4, mk7.w1(i6).b2(Long.valueOf(t9f.h(i6).e())));
                                                    }
                                                    vm7Var2.a(1);
                                                }
                                            });
                                            alertDialog$Builder.g(fj6.M0(2131752532, r14), r14);
                                            eVar.showDialog(zeVar);
                                            textView = (TextView) zeVar.d(-1);
                                            if (textView == null) {
                                                ane.X(textView, yle.k7, r14);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        j2 = j;
                                    }
                                    z2 = true;
                                    ze zeVar2 = alertDialog$Builder.a;
                                    if (k2dVar == null) {
                                    }
                                    final oi2[] oi2VarArr2 = r9;
                                    final long j32 = j2;
                                    alertDialog$Builder.j(M0, new re() { // from class: ti
                                        @Override // re
                                        public final void u(ze zeVar22, int i5) {
                                            oi2 oi2Var2;
                                            k2d k2dVar2 = k2d.this;
                                            j5 j5Var = accountInstance;
                                            if (k2dVar2 != null) {
                                                mk7.w1(j5Var.a).u(k2dVar2.id);
                                            }
                                            oi2[] oi2VarArr22 = oi2VarArr2;
                                            long j4 = j32;
                                            bxb bxbVar2 = bxbVar;
                                            if (oi2VarArr22 == null || ((oi2Var2 = oi2VarArr22[0]) != null && oi2Var2.b())) {
                                                mk7.w1(j5Var.a).E4(j4, k2dVar2, bxbVar2, encryptedChat, bxbVar2 != null && z);
                                            }
                                            vm7 vm7Var2 = vm7Var;
                                            if (oi2VarArr22 != null && !oi2VarArr22[1].b()) {
                                                vm7Var2.a(0);
                                                return;
                                            }
                                            if (bxbVar2 == null) {
                                                mk7.w1(j5Var.a).V(0, j4, false);
                                            } else if (qe2.r0(bxbVar2)) {
                                                mk7.w1(j5Var.a).V(0, j4, false);
                                            } else {
                                                int i6 = j5Var.a;
                                                mk7.w1(i6).e0(-j4, mk7.w1(i6).b2(Long.valueOf(t9f.h(i6).e())));
                                            }
                                            vm7Var2.a(1);
                                        }
                                    });
                                    alertDialog$Builder.g(fj6.M0(2131752532, r14), r14);
                                    eVar.showDialog(zeVar2);
                                    textView = (TextView) zeVar2.d(-1);
                                    if (textView == null) {
                                    }
                                }

                                public static boolean h(Context context, int i, long j, boolean z) {
                                    bxb O0;
                                    if (!gj3.y(j) || (O0 = mk7.w1(i).O0(Long.valueOf(-j))) == null || !O0.slowmode_enabled || qe2.N(O0)) {
                                        return false;
                                    }
                                    if (!z) {
                                        dxb P0 = mk7.w1(i).P0(O0.id);
                                        if (P0 == null) {
                                            P0 = cn7.c0(i).J0(O0.id, qe2.T(O0), new CountDownLatch(1), false, false, 0);
                                        }
                                        if (P0 != null && P0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                            z = true;
                                        }
                                    }
                                    if (!z) {
                                        return false;
                                    }
                                    K(context, O0.title, fj6.M0(2131744796, null)).o();
                                    return true;
                                }

                                public static void h0(yv1 yv1Var, dc7 dc7Var, long j, ule uleVar, hn1 hn1Var) {
                                    if (yv1Var.getParentActivity() == null || dc7Var == null) {
                                        return;
                                    }
                                    j5 accountInstance = yv1Var.getAccountInstance();
                                    k2d b2 = j > 0 ? mk7.w1(accountInstance.a).b2(Long.valueOf(j)) : null;
                                    bxb O0 = j < 0 ? mk7.w1(accountInstance.a).O0(Long.valueOf(-j)) : null;
                                    if (b2 == null && O0 == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, yv1Var.getParentActivity());
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.Q0 = false;
                                    zeVar.R = new n1(hn1Var, (byte) 3);
                                    zeVar.V = fj6.M0(2131753646, null);
                                    byte b = 1;
                                    if (b2 != null) {
                                        zeVar.X = nm.X2(fj6.a0("BlockUserReplyAlert", null, 2131753640, faf.k(b2, true)));
                                    } else {
                                        zeVar.X = nm.X2(fj6.a0("BlockUserReplyAlert", null, 2131753640, O0.title));
                                    }
                                    LinearLayout linearLayout = new LinearLayout(yv1Var.getParentActivity());
                                    linearLayout.setOrientation(1);
                                    oi2[] oi2VarArr = {new oi2(1, uleVar, yv1Var.getParentActivity())};
                                    oi2VarArr[0].setBackgroundDrawable(yle.L0(false));
                                    oi2VarArr[0].setTag(0);
                                    oi2VarArr[0].e(fj6.M0(2131751425, null), "", true, false, false);
                                    oi2VarArr[0].setPadding(fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                                    linearLayout.addView(oi2VarArr[0], euh.o(-1, -2));
                                    oi2VarArr[0].setOnClickListener(new si(oi2VarArr, b));
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(fj6.M0(2131753649, null), new ui(b2, accountInstance, yv1Var, O0, dc7Var, oi2VarArr, uleVar));
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    yv1Var.showDialog(zeVar);
                                    TextView textView = (TextView) zeVar.d(-1);
                                    if (textView != null) {
                                        ane.X(textView, yle.k7, null);
                                    }
                                }

                                public static ze i(Activity activity, mk mkVar) {
                                    if (t9f.c() < 2) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    ze zeVar = alertDialog$Builder.a;
                                    ce ceVar = zeVar.M0;
                                    ze[] zeVarArr = new ze[1];
                                    LinearLayout m = sh4.m(activity, 1);
                                    int i = 0;
                                    while (true) {
                                        byte b = 4;
                                        if (i >= 4) {
                                            zeVar.V = fj6.M0(2131745194, null);
                                            alertDialog$Builder.n(m);
                                            alertDialog$Builder.j(fj6.M0(2131752532, null), null);
                                            zeVarArr[0] = zeVar;
                                            return zeVar;
                                        }
                                        if (t9f.h(i).f() != null) {
                                            k5 k5Var = new k5(activity, false);
                                            k5Var.f = i;
                                            k2d f = t9f.h(i).f();
                                            sd0 sd0Var = k5Var.e;
                                            sd0Var.p(f);
                                            k5Var.a.l(jx2.m(0, f.first_name, f.last_name), false);
                                            cg0 cg0Var = k5Var.c;
                                            cg0Var.getImageReceiver().d = i;
                                            cg0Var.g(f, sd0Var);
                                            k5Var.d.setVisibility(4);
                                            k5Var.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                                            k5Var.setBackgroundDrawable(yle.L0(false));
                                            m.addView(k5Var, euh.o(-1, 50));
                                            k5Var.setOnClickListener(new b0(zeVarArr, ceVar, mkVar, b));
                                        }
                                        i++;
                                    }
                                }

                                public static void i0(Context context, int i, long j) {
                                    dz0 h = y69.h(1, null, context, false);
                                    LinearLayout j2 = y69.j(context, 1);
                                    j2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(8.0f));
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    frameLayout.setClipChildren(false);
                                    frameLayout.setClipToPadding(false);
                                    j2.addView(frameLayout, euh.t(-1, 92, 17, 0, 0, 0, 0));
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    ImageView imageView = new ImageView(context);
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    imageView.setImageResource(R.drawable.story_link);
                                    imageView.setScaleX(2.0f);
                                    imageView.setScaleY(2.0f);
                                    frameLayout2.addView(imageView, euh.e(-1, -1, 17));
                                    int M = nm.M(80.0f);
                                    int i2 = yle.xi;
                                    ShapeDrawable I = yle.I(M, yle.v0(null, i2, false));
                                    wme M2 = ane.M(i2);
                                    frameLayout2.setBackground(I);
                                    ane.j(frameLayout2, I, M2, null, null);
                                    frameLayout.addView(frameLayout2, euh.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                    TextView textView = new TextView(context);
                                    int i3 = yle.A6;
                                    sh4.w(textView, i3, null, 1, 20.0f);
                                    textView.setText(fj6.M0(2131752567, null));
                                    textView.setGravity(17);
                                    TextView l = y69.l(j2, textView, euh.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                    ane.X(l, i3, null);
                                    l.setTextSize(1, 14.0f);
                                    y69.q(null, null, 2131752568, new Object[]{gj3.k(i, j)}, l);
                                    l.setGravity(17);
                                    j2.addView(l, euh.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                    w61 w61Var = new w61(null, context, true);
                                    w61Var.i(fj6.M0(2131752569, null), false, true);
                                    j2.addView(w61Var, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                    h.Q = j2;
                                    w61Var.setOnClickListener(new wi(i, w61Var, h, j));
                                    h.D();
                                    h.show();
                                }

                                public static ze j(Context context, ule uleVar) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                                    String M0 = fj6.M0(2131754196, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.X = M0;
                                    int i = yle.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, yle.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.j(fj6.M0(2131746832, null), new mi(context, (byte) 1));
                                    alertDialog$Builder.g(fj6.M0(2131751695, null), null);
                                    return zeVar;
                                }

                                public static void j0(String str, e eVar) {
                                    if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    int intValue = Utilities.A(str).intValue();
                                    String G = intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0]);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = fj6.M0(R.string.AppName, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = fj6.a0("FloodWaitTime", null, 2131750604, G);
                                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                    eVar.showDialog(zeVar, true, null);
                                }

                                public static void k(Context context, ule uleVar, ok okVar) {
                                    int v0;
                                    int v02;
                                    int v03;
                                    int v04;
                                    int v05;
                                    if (context == null) {
                                        return;
                                    }
                                    boolean z = false;
                                    int i = yle.d5;
                                    if (uleVar != null) {
                                        v0 = uleVar.f(i);
                                        v02 = uleVar.f(yle.b5);
                                        uleVar.f(yle.sj);
                                        uleVar.f(yle.wj);
                                        uleVar.f(yle.y8);
                                        uleVar.f(yle.A8);
                                        uleVar.f(yle.c6);
                                        v03 = uleVar.f(yle.Bi);
                                        v04 = uleVar.f(yle.xi);
                                        v05 = uleVar.f(yle.zi);
                                    } else {
                                        v0 = yle.v0(null, i, false);
                                        v02 = yle.v0(null, yle.b5, false);
                                        yle.v0(null, yle.sj, false);
                                        yle.v0(null, yle.wj, false);
                                        yle.v0(null, yle.y8, false);
                                        yle.v0(null, yle.A8, false);
                                        yle.v0(null, yle.c6, false);
                                        v03 = yle.v0(null, yle.Bi, false);
                                        v04 = yle.v0(null, yle.xi, false);
                                        v05 = yle.v0(null, yle.zi, false);
                                    }
                                    int i2 = v04;
                                    int i3 = v05;
                                    int i4 = v02;
                                    int i5 = v03;
                                    j75 j75Var = new j75(context, uleVar);
                                    ((dz0) j75Var.b).x0 = false;
                                    int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                    ak akVar = new ak(context, uleVar, iArr);
                                    akVar.setMinValue(0);
                                    akVar.setMaxValue(16);
                                    akVar.setTextColor(v0);
                                    akVar.setValue(0);
                                    byte b = 0;
                                    akVar.setFormatter(new hi(iArr, b));
                                    bk bkVar = new bk(context, akVar, b);
                                    boolean z2 = true;
                                    bkVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    bkVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(fj6.M0(2131753831, null));
                                    textView.setTextColor(v0);
                                    eu2.t(textView, 1, 20.0f);
                                    frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new q8((byte) 9));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    bkVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    ck ckVar = new ck(context, z2, z2, z, (byte) 0);
                                    linearLayout.addView(akVar, euh.l(1.0f, 0, ex7.s4));
                                    ckVar.setPadding(0, 0, 0, 0);
                                    ckVar.setGravity(17);
                                    ckVar.setTextColor(i5);
                                    ckVar.setTextSize(nm.M(14.0f));
                                    ckVar.setTypeface(nm.o());
                                    int M = nm.M(8.0f);
                                    ckVar.setBackgroundDrawable(yle.h0(M, M, M, M, i2, i3, i3));
                                    bkVar.addView(ckVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
                                    ckVar.setText(fj6.M0(2131751357, null));
                                    akVar.setOnValueChangedListener(new l0(ckVar, (byte) 17));
                                    ckVar.setOnClickListener(new th((Object) iArr, (Object) akVar, (Object) okVar, (Object) j75Var, (byte) 1));
                                    dz0 dz0Var = (dz0) j75Var.b;
                                    dz0Var.Q = bkVar;
                                    dz0Var.show();
                                    dz0Var.p0(i4);
                                    dz0Var.E(i4);
                                }

                                public static void k0(Context context, ule uleVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                    TLObject f2 = mk7.w1(i).f2(j);
                                    LinearLayout j2 = y69.j(context, 1);
                                    j2.addView(new v3b(context, starGift, f2), euh.t(-1, -2, 48, 0, -4, 0, 0));
                                    TextView textView = new TextView(context);
                                    ane.X(textView, yle.d5, uleVar);
                                    textView.setTextSize(1, 16.0f);
                                    y69.q(null, null, 2131749265, new Object[]{gj3.G(null, null, f2)}, textView);
                                    j2.addView(textView, euh.t(-1, -2, 48, 24, 0, 24, 4));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                                    alertDialog$Builder.n(j2);
                                    alertDialog$Builder.j(fj6.M0(2131749266, null), new cg(runnable, (byte) 1));
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    alertDialog$Builder.o();
                                }

                                public static j75 l(Context context, String str, String str2, osb osbVar, ubf ubfVar, Runnable runnable, boolean z, boolean z2, ule uleVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    j75 j75Var = new j75(context, uleVar);
                                    byte b = 0;
                                    ((dz0) j75Var.b).x0 = false;
                                    c08 c08Var = new c08(context, uleVar);
                                    c08Var.setTextOffset(nm.M(10.0f));
                                    c08Var.setItemCount(5);
                                    c08 c08Var2 = new c08(context, uleVar);
                                    c08Var2.setItemCount(5);
                                    c08Var2.setTextOffset(-nm.M(10.0f));
                                    c08 c08Var3 = new c08(context, uleVar);
                                    c08Var3.setItemCount(5);
                                    c08Var3.setTextOffset(-nm.M(24.0f));
                                    tj tjVar = new tj(context, c08Var, c08Var2, c08Var3, (byte) 0);
                                    tjVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    tjVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    sh4.w(textView, yle.d5, uleVar, 1, 20.0f);
                                    frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new q8((byte) 1));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setGravity(17);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    tjVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    int i = calendar.get(1) - 149;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(5);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(1);
                                    int i5 = i4 + 1;
                                    wf wfVar = new wf(c08Var3, i5, c08Var, c08Var2, i4, i3, i2);
                                    System.currentTimeMillis();
                                    yb ybVar = new yb(context, (byte) 6);
                                    linearLayout.addView(c08Var, euh.l(0.25f, 0, ex7.s4));
                                    c08Var.setMinValue(1);
                                    c08Var.setMaxValue(31);
                                    c08Var.setWrapSelectorWheel(false);
                                    c08Var.setFormatter(new pb3((byte) 17));
                                    l0 l0Var = new l0(wfVar, (byte) 11);
                                    c08Var.setOnScrollListener(l0Var);
                                    c08Var2.setMinValue(0);
                                    c08Var2.setMaxValue(11);
                                    c08Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(c08Var2, euh.l(0.5f, 0, ex7.s4));
                                    c08Var2.setFormatter(new pb3((byte) 18));
                                    c08Var2.setOnScrollListener(l0Var);
                                    c08Var3.setMinValue(i);
                                    c08Var3.setMaxValue(i5);
                                    c08Var3.setWrapSelectorWheel(false);
                                    c08Var3.setFormatter(new xf(i5, b));
                                    linearLayout.addView(c08Var3, euh.l(0.25f, 0, ex7.s4));
                                    c08Var3.setOnScrollListener(l0Var);
                                    if (osbVar != null) {
                                        c08Var.setValue(osbVar.day);
                                        c08Var2.setValue(osbVar.month - 1);
                                        if ((osbVar.flags & 1) != 0) {
                                            c08Var3.setValue(osbVar.year);
                                        } else {
                                            c08Var3.setValue(i5);
                                        }
                                    } else {
                                        c08Var.setValue(calendar.get(5));
                                        c08Var2.setValue(calendar.get(2));
                                        c08Var3.setValue(i5);
                                    }
                                    wfVar.run();
                                    if (runnable != null) {
                                        FrameLayout frameLayout2 = new FrameLayout(context);
                                        od6 od6Var = new od6(context, null);
                                        od6Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                                        od6Var.setTextSize(1, 13.0f);
                                        ane.X(od6Var, yle.k5, uleVar);
                                        ane.G(od6Var, yle.Rc, uleVar);
                                        od6Var.setGravity(17);
                                        frameLayout2.addView(od6Var, euh.e(-2, -2, 17));
                                        tjVar.addView(frameLayout2, euh.o(-1, -2));
                                        int i6 = t9f.w0;
                                        xe xeVar = new xe(i6, (Object) od6Var, (byte) 1);
                                        xeVar.run();
                                        ex7.f(i6).h(frameLayout2, ex7.m0, new ng2(xeVar, (byte) 2));
                                        jx2.r(i6).D(false);
                                    }
                                    if (z) {
                                        w61 w61Var = new w61(uleVar, context, false);
                                        w61Var.i(fj6.M0(2131751593, null), false, true);
                                        w61Var.setOnClickListener(new yf(c08Var3, i5, wfVar, b));
                                        tjVar.addView(w61Var, euh.t(-1, 48, 83, 16, 15, 16, 4));
                                    }
                                    ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                    ybVar.setGravity(17);
                                    ane.X(ybVar, yle.Bi, uleVar);
                                    ybVar.setTextSize(1, 14.0f);
                                    ybVar.setTypeface(nm.o());
                                    ybVar.setText(str2);
                                    int M = nm.M(24.0f);
                                    int i7 = yle.xi;
                                    int u0 = yle.u0(i7, uleVar);
                                    int i8 = yle.zi;
                                    int u02 = yle.u0(i8, uleVar);
                                    qw9 h0 = yle.h0(M, M, M, M, u0, u02, u02);
                                    wme M2 = ane.M(i7);
                                    wme M3 = ane.M(i8);
                                    ybVar.setBackground(h0);
                                    ane.j(ybVar, h0, M2, M3, uleVar);
                                    u0i.b(ybVar, 0.02f, 1.2f);
                                    tjVar.addView(ybVar, euh.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                    ybVar.setOnClickListener(new zf(c08Var, c08Var2, c08Var3, i5, j75Var, ubfVar));
                                    if (z2) {
                                        w61 w61Var2 = new w61(uleVar, context, false);
                                        w61Var2.i(fj6.M0(2131753669, null), false, true);
                                        w61Var2.f();
                                        w61Var2.setOnClickListener(new s(j75Var, ubfVar, (byte) 13));
                                        tjVar.addView(w61Var2, euh.t(-1, 48, 83, 16, 4, 16, 16));
                                    }
                                    ((dz0) j75Var.b).Q = tjVar;
                                    return j75Var;
                                }

                                public static void l0(Context context, ule uleVar, String str, boolean z, final nbf nbfVar) {
                                    if (nm.G1(context)) {
                                        final byte b = 1;
                                        final ze[] zeVarArr = new ze[1];
                                        final byte b2 = 0;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                                        String M0 = fj6.M0(2131747311, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(str);
                                        textView.setTextSize(1, 14.0f);
                                        int i = yle.d5;
                                        ane.X(textView, i, uleVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(nm.M(14.0f), nm.M(12.0f), nm.M(14.0f), nm.M(12.0f));
                                        ShapeDrawable Z = yle.Z(nm.M(22.0f), yle.q1(0.06f, yle.u0(i, uleVar)));
                                        wme K = ane.K(0.06f, i);
                                        textView.setBackground(Z);
                                        ane.j(textView, Z, K, null, uleVar);
                                        final oi2 oi2Var = new oi2(1, uleVar, context);
                                        oi2Var.setMultiline(true);
                                        oi2Var.getTextView().getLayoutParams().width = -1;
                                        oi2Var.getTextView().setSingleLine(false);
                                        oi2Var.getTextView().setMaxLines(3);
                                        oi2Var.getTextView().setTextSize(1, 16.0f);
                                        oi2Var.e(fj6.M0(z ? 2131752820 : 2131752819, null), "", false, false, false);
                                        oi2Var.setOnClickListener(new aj(oi2Var, b2));
                                        LinearLayout linearLayout = new LinearLayout(context);
                                        linearLayout.setOrientation(1);
                                        linearLayout.addView(textView, euh.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        linearLayout.addView(oi2Var, euh.t(-1, -2, 3, 8, 6, 8, 4));
                                        alertDialog$Builder.n(linearLayout);
                                        zeVar.a = Math.min(nm.M(320.0f), (nm.q.x * 85) / 100);
                                        alertDialog$Builder.j(fj6.M0(2131747349, null), new re() { // from class: bj
                                            @Override // re
                                            public final void u(ze zeVar2, int i2) {
                                                byte b3 = b2;
                                                ze[] zeVarArr2 = zeVarArr;
                                                oi2 oi2Var2 = oi2Var;
                                                nbf nbfVar2 = nbfVar;
                                                switch (b3) {
                                                    case 0:
                                                        nbfVar2.a(Boolean.TRUE, Boolean.valueOf(oi2Var2.b()));
                                                        ze zeVar3 = zeVarArr2[0];
                                                        if (zeVar3 != null) {
                                                            zeVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        nbfVar2.a(Boolean.FALSE, Boolean.valueOf(oi2Var2.b()));
                                                        ze zeVar4 = zeVarArr2[0];
                                                        if (zeVar4 != null) {
                                                            zeVar4.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), new re() { // from class: bj
                                            @Override // re
                                            public final void u(ze zeVar2, int i2) {
                                                byte b3 = b;
                                                ze[] zeVarArr2 = zeVarArr;
                                                oi2 oi2Var2 = oi2Var;
                                                nbf nbfVar2 = nbfVar;
                                                switch (b3) {
                                                    case 0:
                                                        nbfVar2.a(Boolean.TRUE, Boolean.valueOf(oi2Var2.b()));
                                                        ze zeVar3 = zeVarArr2[0];
                                                        if (zeVar3 != null) {
                                                            zeVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        nbfVar2.a(Boolean.FALSE, Boolean.valueOf(oi2Var2.b()));
                                                        ze zeVar4 = zeVarArr2[0];
                                                        if (zeVar4 != null) {
                                                            zeVar4.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        zeVarArr[0] = alertDialog$Builder.o();
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r5v17 */
                                /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.String, re, ule] */
                                /* JADX WARN: Type inference failed for: r5v21 */
                                public static void m(e eVar, k2d k2dVar, Runnable runnable, Runnable runnable2) {
                                    ?? r5;
                                    Context context = eVar.getContext();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    ik ikVar = new ik(context, null, (byte) 0);
                                    ex7.i(ikVar);
                                    ane.X(ikVar, yle.d5, null);
                                    ane.G(ikVar, yle.Rc, null);
                                    ikVar.setTextSize(1, 16.0f);
                                    ikVar.setGravity((fj6.a0 ? 5 : 3) | 48);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.K = (byte) 6;
                                    alertDialog$Builder.n(frameLayout);
                                    sd0 sd0Var = new sd0((ule) null);
                                    sd0Var.s(nm.M(18.0f));
                                    cg0 cg0Var = new cg0(context);
                                    cg0Var.setRoundRadius(nm.M(20.0f));
                                    frameLayout.addView(cg0Var, euh.d(40, 40.0f, (fj6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    bwa bwaVar = new bwa(context);
                                    ane.W(bwaVar, yle.y8, null);
                                    bwaVar.setTextSize(20);
                                    bwaVar.setTypeface(nm.o());
                                    bwaVar.setGravity((fj6.a0 ? 5 : 3) | 16);
                                    bwaVar.setEllipsizeByGradient(true);
                                    bwaVar.l(k2dVar.first_name, false);
                                    if (k2dVar.scam) {
                                        bwaVar.i(yle.d1);
                                    } else if (k2dVar.fake) {
                                        bwaVar.i(yle.e1);
                                    } else if (k2dVar.verified) {
                                        Drawable e = h50.e(context, R.drawable.verified_area);
                                        int i = yle.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        ane.x(bwaVar, e, i, null, mode);
                                        Drawable e2 = h50.e(context, R.drawable.verified_check);
                                        ane.x(bwaVar, e2, yle.u9, null, mode);
                                        bwaVar.i(new wo2(e, e2));
                                    }
                                    TextView textView = new TextView(context);
                                    ane.X(textView, yle.g5, null);
                                    nu8.x(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((fj6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new bg(k2dVar, eVar, alertDialog$Builder, (byte) 0));
                                    SpannableString valueOf = SpannableString.valueOf(fj6.M0(2131747936, null).concat("  "));
                                    to2 to2Var = new to2(R.drawable.attach_arrow_right, 0);
                                    to2Var.n = 1;
                                    to2Var.c(nm.M(10.0f));
                                    valueOf.setSpan(to2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = fj6.a0;
                                    frameLayout.addView(bwaVar, euh.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                    boolean z2 = fj6.a0;
                                    frameLayout.addView(textView, euh.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(ikVar, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    if (faf.B(k2dVar)) {
                                        sd0Var.p = 0.8f;
                                        sd0Var.f(12);
                                        r5 = 0;
                                        cg0Var.m(null, null, sd0Var, k2dVar);
                                    } else {
                                        r5 = 0;
                                        sd0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        sd0Var.p(k2dVar);
                                        cg0Var.g(k2dVar, sd0Var);
                                    }
                                    byte b = 0;
                                    alertDialog$Builder.j(fj6.M0(2131744335, r5), new cg(runnable, b));
                                    alertDialog$Builder.g(fj6.M0(2131752532, r5), r5);
                                    eVar.showDialog(zeVar, false, new dg(runnable2, b));
                                    ikVar.setText(nm.S2(fj6.M0(2131752839, r5), -1, 0, new eg(zeVar, context, b), r5));
                                }

                                public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, e21 e21Var, d5d d5dVar, ule uleVar) {
                                    if (nm.G1(context)) {
                                        String scheme = str == null ? null : Uri.parse(str).getScheme();
                                        if (f21.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                            f21.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), e21Var, null, false, true, false, false);
                                            return;
                                        }
                                        String d = f21.d(str, z);
                                        lg2 lg2Var = new lg2(context, str, j, z2, e21Var);
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                                        String M0 = fj6.M0(2131747311, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(d);
                                        textView.setTextSize(1, 14.0f);
                                        int i = yle.d5;
                                        ane.X(textView, i, uleVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(nm.M(14.0f), nm.M(12.0f), nm.M(14.0f), nm.M(12.0f));
                                        ShapeDrawable Z = yle.Z(nm.M(22.0f), yle.q1(0.06f, yle.u0(i, uleVar)));
                                        wme K = ane.K(0.06f, i);
                                        textView.setBackground(Z);
                                        ane.j(textView, Z, K, null, uleVar);
                                        LinearLayout j2 = y69.j(context, 1);
                                        j2.addView(textView, euh.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        int i2 = mzf.f;
                                        if (d5dVar != null && (d5dVar.site_name != null || d5dVar.title != null || d5dVar.description != null || d5dVar.photo != null || d5dVar.document != null)) {
                                            mzf mzfVar = new mzf(context, uleVar);
                                            mzfVar.setWebPage(d5dVar);
                                            j2.addView(mzfVar, euh.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                        }
                                        alertDialog$Builder.n(j2);
                                        zeVar.a = Math.min(nm.M(320.0f), (nm.q.x * 85) / 100);
                                        alertDialog$Builder.j(fj6.M0(2131747349, null), new l0(lg2Var, (byte) 18));
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                        alertDialog$Builder.o();
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:20:0x0101  */
                                /* JADX WARN: Removed duplicated region for block: B:23:0x0150  */
                                /* JADX WARN: Removed duplicated region for block: B:26:0x015b  */
                                /* JADX WARN: Removed duplicated region for block: B:29:0x0161  */
                                /* JADX WARN: Removed duplicated region for block: B:32:0x017c  */
                                /* JADX WARN: Removed duplicated region for block: B:35:0x0183  */
                                /* JADX WARN: Removed duplicated region for block: B:38:0x0189  */
                                /* JADX WARN: Removed duplicated region for block: B:41:0x01a2  */
                                /* JADX WARN: Removed duplicated region for block: B:44:0x01ce  */
                                /* JADX WARN: Removed duplicated region for block: B:47:0x020d  */
                                /* JADX WARN: Removed duplicated region for block: B:50:0x021a  */
                                /* JADX WARN: Removed duplicated region for block: B:54:0x0257  */
                                /* JADX WARN: Removed duplicated region for block: B:57:0x0266  */
                                /* JADX WARN: Removed duplicated region for block: B:58:0x0220  */
                                /* JADX WARN: Removed duplicated region for block: B:59:0x0212  */
                                /* JADX WARN: Removed duplicated region for block: B:60:0x01a4  */
                                /* JADX WARN: Removed duplicated region for block: B:61:0x0185  */
                                /* JADX WARN: Removed duplicated region for block: B:62:0x017e  */
                                /* JADX WARN: Removed duplicated region for block: B:63:0x0163  */
                                /* JADX WARN: Removed duplicated region for block: B:64:0x015d  */
                                /* JADX WARN: Removed duplicated region for block: B:65:0x0152  */
                                /* JADX WARN: Removed duplicated region for block: B:66:0x0103  */
                                /* JADX WARN: Type inference failed for: r8v7 */
                                /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String, re, ule] */
                                /* JADX WARN: Type inference failed for: r8v9 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void n(e eVar, AtomicBoolean atomicBoolean, k2d k2dVar, Runnable runnable) {
                                    oi2[] oi2VarArr;
                                    oi2 oi2Var;
                                    ?? r8;
                                    if (eVar == null) {
                                        return;
                                    }
                                    Context context = eVar.getContext();
                                    oi2[] oi2VarArr2 = new oi2[1];
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    ik ikVar = new ik(context, null, (byte) 1);
                                    ex7.i(ikVar);
                                    ane.X(ikVar, yle.d5, null);
                                    ane.G(ikVar, yle.Rc, null);
                                    ikVar.setTextSize(1, 16.0f);
                                    byte b = 3;
                                    ikVar.setGravity((fj6.a0 ? 5 : 3) | 48);
                                    fj fjVar = new fj(context, oi2VarArr2, b);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.K = (byte) 6;
                                    alertDialog$Builder.n(fjVar);
                                    sd0 sd0Var = new sd0((ule) null);
                                    sd0Var.s(nm.M(18.0f));
                                    cg0 cg0Var = new cg0(context);
                                    cg0Var.setRoundRadius(nm.M(20.0f));
                                    fjVar.addView(cg0Var, euh.d(40, 40.0f, (fj6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    bwa bwaVar = new bwa(context);
                                    ane.W(bwaVar, yle.y8, null);
                                    bwaVar.setTextSize(20);
                                    bwaVar.setTypeface(nm.o());
                                    bwaVar.setGravity((fj6.a0 ? 5 : 3) | 16);
                                    bwaVar.setEllipsizeByGradient(true);
                                    bwaVar.l(k2dVar.first_name, false);
                                    if (k2dVar.scam) {
                                        bwaVar.i(yle.d1);
                                    } else if (k2dVar.fake) {
                                        bwaVar.i(yle.e1);
                                    } else if (k2dVar.verified) {
                                        Drawable e = h50.e(context, R.drawable.verified_area);
                                        int i = yle.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        ane.x(bwaVar, e, i, null, mode);
                                        Drawable e2 = h50.e(context, R.drawable.verified_check);
                                        oi2VarArr = oi2VarArr2;
                                        ane.x(bwaVar, e2, yle.u9, null, mode);
                                        bwaVar.i(new wo2(e, e2));
                                        TextView textView = new TextView(context);
                                        ane.X(textView, yle.g5, null);
                                        byte b2 = 1;
                                        nu8.x(textView, 1, 14.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((!fj6.a0 ? 5 : 3) | 16);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setOnClickListener(new bg(k2dVar, eVar, alertDialog$Builder, b2));
                                        SpannableString valueOf = SpannableString.valueOf(fj6.M0(2131747936, null).concat("  "));
                                        to2 to2Var = new to2(R.drawable.attach_arrow_right, 0);
                                        to2Var.n = 1;
                                        to2Var.c(nm.M(10.0f));
                                        valueOf.setSpan(to2Var, valueOf.length() - 1, valueOf.length(), 33);
                                        textView.setText(valueOf);
                                        boolean z = fj6.a0;
                                        fjVar.addView(bwaVar, euh.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                        boolean z2 = fj6.a0;
                                        fjVar.addView(textView, euh.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                        fjVar.addView(ikVar, euh.d(-2, -2.0f, (!fj6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                        atomicBoolean.set(true);
                                        oi2Var = new oi2(1, eVar.getResourceProvider(), context);
                                        oi2VarArr[0] = oi2Var;
                                        if (!oi2Var.L) {
                                            lg1 lg1Var = oi2Var.c;
                                            lg1Var.setLines(3);
                                            lg1Var.setMaxLines(3);
                                            lg1Var.setSingleLine(false);
                                        }
                                        oi2VarArr[0].setBackgroundDrawable(yle.L0(false));
                                        oi2VarArr[0].e(nm.X2(fj6.a0(null, null, 2131747312, faf.r(k2dVar))), "", true, false, false);
                                        oi2VarArr[0].setPadding(!fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, !fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                                        oi2VarArr[0].c(true, false);
                                        fjVar.addView(oi2VarArr[0], euh.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        oi2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 10));
                                        if (faf.B(k2dVar)) {
                                            r8 = 0;
                                            sd0Var.p = 1.0f;
                                            eVar.getCurrentAccount();
                                            sd0Var.p(k2dVar);
                                            cg0Var.g(k2dVar, sd0Var);
                                        } else {
                                            sd0Var.p = 0.8f;
                                            sd0Var.f(12);
                                            r8 = 0;
                                            cg0Var.m(null, null, sd0Var, k2dVar);
                                        }
                                        alertDialog$Builder.j(fj6.M0(2131744335, r8), new cg(runnable, (byte) 2));
                                        alertDialog$Builder.g(fj6.M0(2131752532, r8), r8);
                                        eVar.showDialog(zeVar);
                                        ikVar.setText(nm.S2(fj6.M0(2131752839, r8), -1, 0, new eg(zeVar, context, (byte) 1), r8));
                                    }
                                    oi2VarArr = oi2VarArr2;
                                    TextView textView2 = new TextView(context);
                                    ane.X(textView2, yle.g5, null);
                                    byte b22 = 1;
                                    nu8.x(textView2, 1, 14.0f, 1, 1);
                                    textView2.setSingleLine(true);
                                    textView2.setGravity((!fj6.a0 ? 5 : 3) | 16);
                                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                                    textView2.setOnClickListener(new bg(k2dVar, eVar, alertDialog$Builder, b22));
                                    SpannableString valueOf2 = SpannableString.valueOf(fj6.M0(2131747936, null).concat("  "));
                                    to2 to2Var2 = new to2(R.drawable.attach_arrow_right, 0);
                                    to2Var2.n = 1;
                                    to2Var2.c(nm.M(10.0f));
                                    valueOf2.setSpan(to2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                    textView2.setText(valueOf2);
                                    boolean z3 = fj6.a0;
                                    fjVar.addView(bwaVar, euh.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                    boolean z22 = fj6.a0;
                                    fjVar.addView(textView2, euh.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                    fjVar.addView(ikVar, euh.d(-2, -2.0f, (!fj6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    oi2Var = new oi2(1, eVar.getResourceProvider(), context);
                                    oi2VarArr[0] = oi2Var;
                                    if (!oi2Var.L) {
                                    }
                                    oi2VarArr[0].setBackgroundDrawable(yle.L0(false));
                                    oi2VarArr[0].e(nm.X2(fj6.a0(null, null, 2131747312, faf.r(k2dVar))), "", true, false, false);
                                    oi2VarArr[0].setPadding(!fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, !fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                                    oi2VarArr[0].c(true, false);
                                    fjVar.addView(oi2VarArr[0], euh.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    oi2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 10));
                                    if (faf.B(k2dVar)) {
                                    }
                                    alertDialog$Builder.j(fj6.M0(2131744335, r8), new cg(runnable, (byte) 2));
                                    alertDialog$Builder.g(fj6.M0(2131752532, r8), r8);
                                    eVar.showDialog(zeVar);
                                    ikVar.setText(nm.S2(fj6.M0(2131752839, r8), -1, 0, new eg(zeVar, context, (byte) 1), r8));
                                }

                                public static void n0(e eVar, String str, boolean z, boolean z2) {
                                    o0(eVar, str, z, true, z2, false, null, null, null);
                                }

                                public static j75 o(Activity activity, vm7 vm7Var, ule uleVar) {
                                    if (activity == null) {
                                        return null;
                                    }
                                    j75 j75Var = new j75(activity, uleVar);
                                    ((dz0) j75Var.b).x0 = false;
                                    c08 c08Var = new c08(activity, uleVar);
                                    c08Var.setTextOffset(nm.M(10.0f));
                                    c08Var.setItemCount(5);
                                    c08 c08Var2 = new c08(activity, uleVar);
                                    c08Var2.setItemCount(5);
                                    c08Var2.setTextOffset(-nm.M(10.0f));
                                    c08 c08Var3 = new c08(activity, uleVar);
                                    c08Var3.setItemCount(5);
                                    c08Var3.setTextOffset(-nm.M(24.0f));
                                    tj tjVar = new tj(activity, c08Var, c08Var2, c08Var3, (byte) 1);
                                    tjVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(activity);
                                    tjVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(activity);
                                    textView.setText(fj6.M0(2131752055, null));
                                    sh4.w(textView, yle.d5, uleVar, 1, 20.0f);
                                    frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new q8((byte) 10));
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    tjVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    System.currentTimeMillis();
                                    yb ybVar = new yb(activity, (byte) 11);
                                    linearLayout.addView(c08Var, euh.l(0.25f, 0, ex7.s4));
                                    c08Var.setMinValue(1);
                                    c08Var.setMaxValue(31);
                                    c08Var.setWrapSelectorWheel(false);
                                    c08Var.setFormatter(new sh((byte) 12));
                                    ih ihVar = new ih(c08Var, c08Var2, c08Var3, (byte) 2);
                                    c08Var.setOnValueChangedListener(ihVar);
                                    c08Var2.setMinValue(0);
                                    c08Var2.setMaxValue(11);
                                    c08Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(c08Var2, euh.l(0.5f, 0, ex7.s4));
                                    c08Var2.setFormatter(new sh((byte) 13));
                                    c08Var2.setOnValueChangedListener(ihVar);
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(1375315200000L);
                                    int i = calendar.get(1);
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(1);
                                    c08Var3.setMinValue(i);
                                    c08Var3.setMaxValue(i2);
                                    c08Var3.setWrapSelectorWheel(false);
                                    c08Var3.setFormatter(new sh((byte) 14));
                                    linearLayout.addView(c08Var3, euh.l(0.25f, 0, ex7.s4));
                                    c08Var3.setOnValueChangedListener(ihVar);
                                    c08Var.setValue(31);
                                    c08Var2.setValue(12);
                                    c08Var3.setValue(i2);
                                    b(c08Var, c08Var2, c08Var3);
                                    ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                    ybVar.setGravity(17);
                                    ane.X(ybVar, yle.Bi, uleVar);
                                    ybVar.setTextSize(1, 14.0f);
                                    ybVar.setTypeface(nm.o());
                                    ybVar.setText(fj6.M0(2131748707, null));
                                    int M = nm.M(8.0f);
                                    int i3 = yle.xi;
                                    int u0 = yle.u0(i3, uleVar);
                                    int i4 = yle.zi;
                                    int u02 = yle.u0(i4, uleVar);
                                    qw9 h0 = yle.h0(M, M, M, M, u0, u02, u02);
                                    wme M2 = ane.M(i3);
                                    wme M3 = ane.M(i4);
                                    ybVar.setBackground(h0);
                                    ane.j(ybVar, h0, M2, M3, uleVar);
                                    tjVar.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
                                    ybVar.setOnClickListener(new oh(c08Var, c08Var2, c08Var3, calendar, vm7Var, j75Var, (byte) 2));
                                    ((dz0) j75Var.b).Q = tjVar;
                                    return j75Var;
                                }

                                public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, e21 e21Var, d5d d5dVar, ule uleVar) {
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof yv1 ? ((yv1) eVar).E8 : 0L, e21Var, d5dVar, uleVar);
                                }

                                public static void p(e eVar, k2d k2dVar, boolean z) {
                                    String M0;
                                    String a0;
                                    if (eVar.getParentActivity() == null || k2dVar == null || faf.z(k2dVar) || t9f.h(eVar.getCurrentAccount()).e() == k2dVar.id) {
                                        return;
                                    }
                                    eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                    byte b = 0;
                                    if (z) {
                                        M0 = fj6.M0(2131743024, null);
                                        a0 = fj6.a0("VideoCallAlert", null, 2131743025, faf.r(k2dVar));
                                    } else {
                                        M0 = fj6.M0(2131752574, null);
                                        a0 = fj6.a0("CallAlert", null, 2131752575, faf.r(k2dVar));
                                    }
                                    yb ybVar = new yb(parentActivity, (byte) 3);
                                    ex7.i(ybVar);
                                    ane.X(ybVar, yle.d5, null);
                                    ybVar.setTextSize(1, 16.0f);
                                    ybVar.setGravity((fj6.a0 ? 5 : 3) | 48);
                                    ybVar.setText(nm.X2(a0));
                                    sd0 sd0Var = new sd0((ule) null);
                                    sd0Var.s(nm.M(12.0f));
                                    sd0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    sd0Var.p(k2dVar);
                                    cg0 cg0Var = new cg0(parentActivity);
                                    cg0Var.setRoundRadius(nm.M(20.0f));
                                    cg0Var.g(k2dVar, sd0Var);
                                    frameLayout.addView(cg0Var, euh.d(40, 40.0f, (fj6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    TextView textView = new TextView(parentActivity);
                                    sh4.w(textView, yle.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((fj6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(M0);
                                    boolean z2 = fj6.a0;
                                    frameLayout.addView(textView, euh.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(ybVar, euh.d(-2, -2.0f, (fj6.a0 ? (byte) 5 : (byte) 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                    alertDialog$Builder.n(frameLayout);
                                    alertDialog$Builder.j(fj6.M0(2131752577, null), new ii(eVar, k2dVar, z, b));
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    eVar.showDialog(alertDialog$Builder.a);
                                }

                                public static void p0(Activity activity, int i, Runnable runnable, boolean z, ule uleVar) {
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    int i2 = mk7.w1(i).l3;
                                    if ((i2 & 1) != 0) {
                                        h50.t(null, 2131748292, arrayList, 0, arrayList2);
                                    }
                                    if ((i2 & 2) != 0) {
                                        h50.t(null, 2131748294, arrayList, 1, arrayList2);
                                    }
                                    if ((i2 & 4) != 0) {
                                        h50.t(null, 2131748290, arrayList, 3, arrayList2);
                                    }
                                    arrayList.add(fj6.M0(2131748293, null));
                                    byte b = 2;
                                    arrayList2.add(2);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, activity);
                                    alertDialog$Builder.a.V = fj6.M0(2131748291, null);
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                        qc9 qc9Var = new qc9(activity, uleVar);
                                        qc9Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                                        qc9Var.setTag(Integer.valueOf(i3));
                                        a(qc9Var, yle.a7, yle.y5, null);
                                        qc9Var.b((CharSequence) arrayList.get(i3), apa.j0 == ((Integer) arrayList2.get(i3)).intValue());
                                        int i4 = yle.c6;
                                        qw9 d0 = yle.d0(yle.v0(null, i4, false), 2, -1);
                                        wme M = ane.M(i4);
                                        qc9Var.setBackground(d0);
                                        ane.j(qc9Var, d0, null, M, null);
                                        linearLayout.addView(qc9Var);
                                        qc9Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, b));
                                    }
                                    if (!z) {
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    }
                                    ze o = alertDialog$Builder.o();
                                    if (z) {
                                        o.setCanceledOnTouchOutside(false);
                                    }
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:39:0x017d, code lost:
                                
                                    if (qe2.p0(r34) == false) goto L60;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:40:0x0195, code lost:
                                
                                    r8 = new oi2(1, r37, r6);
                                    r11[0] = r8;
                                    r8.setBackgroundDrawable(yle.L0(false));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:41:0x01a5, code lost:
                                
                                    if (r34 == null) goto L63;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:42:0x01a7, code lost:
                                
                                    r11[0].e(fj6.M0(2131751447, null), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:43:0x01da, code lost:
                                
                                    r2 = r11[0];
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:44:0x01e0, code lost:
                                
                                    if (fj6.a0 == false) goto L67;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:45:0x01e2, code lost:
                                
                                    r4 = nm.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:47:0x01ed, code lost:
                                
                                    if (fj6.a0 == false) goto L72;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:48:0x01ef, code lost:
                                
                                    r5 = nm.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:50:0x01fa, code lost:
                                
                                    r2.setPadding(r4, 0, r5, 0);
                                    r14.addView(r11[0], euh.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    r11[0].c(false, false);
                                    r11[0].setOnClickListener(new kf(r1, 3));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:64:0x01f5, code lost:
                                
                                    r5 = nm.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:65:0x01e7, code lost:
                                
                                    r4 = nm.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:66:0x01bc, code lost:
                                
                                    r11[0].e(fj6.a0("DeleteMessagesOptionAlso", null, 2131751448, faf.k(r33, true)), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:74:0x0193, code lost:
                                
                                    if (qe2.p0(r34) == false) goto L60;
                                 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void q(e eVar, int i, k2d k2dVar, bxb bxbVar, boolean z, tm7 tm7Var, ule uleVar) {
                                    boolean z2;
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    if (k2dVar == null && bxbVar == null) {
                                        return;
                                    }
                                    int currentAccount = eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, parentActivity);
                                    long e = t9f.h(currentAccount).e();
                                    oi2[] oi2VarArr = new oi2[1];
                                    byte b = 2;
                                    yb ybVar = new yb(parentActivity, b);
                                    ex7.i(ybVar);
                                    ane.X(ybVar, yle.d5, null);
                                    ybVar.setTextSize(1, 16.0f);
                                    ybVar.setGravity((fj6.a0 ? 5 : 3) | 48);
                                    fj fjVar = new fj(parentActivity, oi2VarArr, b);
                                    alertDialog$Builder.n(fjVar);
                                    TextView textView = new TextView(parentActivity);
                                    sh4.w(textView, yle.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((fj6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    fjVar.addView(textView, euh.d(-1, -2.0f, (fj6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                    fjVar.addView(ybVar, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                    if (i == -1) {
                                        textView.setText(fj6.a0("ClearHistory", null, 2131752012, new Object[0]));
                                        if (k2dVar != null) {
                                            ybVar.setText(nm.X2(fj6.a0("AreYouSureClearHistoryWithUser", null, 2131754060, faf.r(k2dVar))));
                                        } else if (z) {
                                            if (qe2.V(bxbVar)) {
                                                ybVar.setText(nm.X2(fj6.a0("AreYouSureClearHistoryWithChannel", null, 2131754063, bxbVar.title)));
                                                z2 = false;
                                            } else {
                                                ybVar.setText(nm.X2(fj6.a0("AreYouSureClearHistoryWithChat", null, 2131754062, bxbVar.title)));
                                            }
                                        } else if (bxbVar.megagroup) {
                                            ybVar.setText(fj6.M0(2131754065, null));
                                        } else {
                                            ybVar.setText(fj6.M0(2131754067, null));
                                        }
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                        textView.setText(fj6.G(i, "DeleteDays", new Object[0]));
                                        ybVar.setText(fj6.M0(2131751458, null));
                                    }
                                    boolean[] zArr = new boolean[1];
                                    zArr[z2 ? 1 : 0] = z2;
                                    if (bxbVar != null && z && qe2.t0(bxbVar)) {
                                        zArr[z2 ? 1 : 0] = true;
                                    }
                                    if (k2dVar != null) {
                                        long j = k2dVar.id;
                                        if (j != e) {
                                            if (j != 489000) {
                                            }
                                        }
                                    }
                                    if (bxbVar != null) {
                                        if (z) {
                                            if (!qe2.t0(bxbVar)) {
                                                if (!qe2.V(bxbVar)) {
                                                }
                                            }
                                        }
                                    }
                                    CharSequence M0 = fj6.M0(2131751521, null);
                                    if (bxbVar != null && z && qe2.t0(bxbVar) && !qe2.V(bxbVar)) {
                                        M0 = fj6.M0(2131752014, null);
                                    }
                                    alertDialog$Builder.j(M0, new n(tm7Var, zArr, (byte) 7));
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    ze zeVar = alertDialog$Builder.a;
                                    eVar.showDialog(zeVar);
                                    TextView textView2 = (TextView) zeVar.d(-1);
                                    if (textView2 != null) {
                                        ane.X(textView2, yle.k7, null);
                                    }
                                }

                                public static void q0(int i, ule uleVar, e eVar) {
                                    if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, eVar.getParentActivity());
                                    String M0 = fj6.M0(2131743331, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    if (i == 1) {
                                        zeVar.X = fj6.M0(2131751010, null);
                                    } else if (i == 2) {
                                        zeVar.X = fj6.M0(2131751022, null);
                                    } else if (i == 3) {
                                        zeVar.X = fj6.M0(2131751016, null);
                                    } else if (i == 4) {
                                        zeVar.X = fj6.M0(2131751009, null);
                                    } else if (i == 5) {
                                        zeVar.X = fj6.M0(2131751021, null);
                                    } else if (i == 6) {
                                        zeVar.X = fj6.M0(2131751015, null);
                                    } else if (i == 7) {
                                        zeVar.X = fj6.M0(2131751013, null);
                                    } else if (i == 8) {
                                        zeVar.X = fj6.M0(2131751014, null);
                                    } else if (i == 9) {
                                        zeVar.X = fj6.M0(2131751005, null);
                                    } else if (i == 10) {
                                        zeVar.X = fj6.M0(2131751017, null);
                                    } else if (i == 11) {
                                        zeVar.X = fj6.M0(2131751006, null);
                                    } else if (i == 12) {
                                        zeVar.X = fj6.M0(2131751018, null);
                                    } else if (i == 13) {
                                        zeVar.X = fj6.M0(2131751003, null);
                                    } else if (i == 14) {
                                        zeVar.X = fj6.M0(2131751004, null);
                                    } else if (i == 15) {
                                        zeVar.X = fj6.M0(2131751011, null);
                                    } else if (i == 16) {
                                        zeVar.X = fj6.M0(2131751012, null);
                                    } else if (i == 17) {
                                        zeVar.X = fj6.M0(2131751023, null);
                                    } else if (i == 18) {
                                        zeVar.X = fj6.M0(2131751024, null);
                                    } else if (i == 19) {
                                        zeVar.X = fj6.M0(2131751019, null);
                                    } else if (i == 20) {
                                        zeVar.X = fj6.M0(2131751020, null);
                                    } else if (i == 21) {
                                        zeVar.X = fj6.M0(2131751007, null);
                                    } else if (i == 22) {
                                        zeVar.X = fj6.M0(2131751008, null);
                                    }
                                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                    eVar.showDialog(zeVar, true, null);
                                }

                                public static void r(e eVar, boolean z, bxb bxbVar, k2d k2dVar, boolean z2, boolean z3, boolean z4, boolean z5, tm7 tm7Var) {
                                    s(eVar, z, false, bxbVar, k2dVar, z2, z3, z4, z5, tm7Var, eVar != null ? eVar.getResourceProvider() : null);
                                }

                                public static ze r0(e eVar, String str, String str2, ule uleVar) {
                                    if (eVar == null) {
                                        eVar = LaunchActivity.T();
                                    }
                                    if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                        return null;
                                    }
                                    ze zeVar = L(eVar.getParentActivity(), str, str2, null, null, uleVar).a;
                                    eVar.showDialog(zeVar);
                                    return zeVar;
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
                                public static void s(final e eVar, final boolean z, final boolean z2, final bxb bxbVar, final k2d k2dVar, final boolean z3, final boolean z4, boolean z5, final boolean z6, final tm7 tm7Var, final ule uleVar) {
                                    long j;
                                    boolean z7;
                                    sd0 sd0Var;
                                    bxb bxbVar2;
                                    oi2[] oi2VarArr;
                                    yb ybVar;
                                    ArrayList arrayList;
                                    ze zeVar;
                                    sd0 sd0Var2;
                                    float f;
                                    float f2;
                                    boolean z8;
                                    sd0 sd0Var3;
                                    boolean z9;
                                    boolean z10;
                                    String str;
                                    CharSequence M0;
                                    TextView textView;
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    if (bxbVar == null && k2dVar == null) {
                                        return;
                                    }
                                    final int currentAccount = eVar.getCurrentAccount();
                                    final Activity parentActivity = eVar.getParentActivity();
                                    byte b = 0;
                                    final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, parentActivity);
                                    long e = t9f.h(currentAccount).e();
                                    oi2[] oi2VarArr2 = new oi2[1];
                                    yb ybVar2 = new yb(parentActivity, (byte) 1);
                                    ex7.i(ybVar2);
                                    ane.X(ybVar2, yle.d5, null);
                                    ybVar2.setTextSize(1, 16.0f);
                                    ybVar2.setGravity((fj6.a0 ? 5 : 3) | 48);
                                    if (!z6 && qe2.T(bxbVar) && qe2.t0(bxbVar)) {
                                        j = e;
                                        z7 = true;
                                    } else {
                                        j = e;
                                        z7 = false;
                                    }
                                    fj fjVar = new fj(parentActivity, oi2VarArr2, b);
                                    ze zeVar2 = alertDialog$Builder.a;
                                    zeVar2.K = (byte) 6;
                                    alertDialog$Builder.n(fjVar);
                                    sd0 sd0Var4 = new sd0((ule) null);
                                    sd0Var4.s(nm.M(18.0f));
                                    cg0 cg0Var = new cg0(parentActivity);
                                    cg0Var.setRoundRadius(nm.M(15.0f));
                                    fjVar.addView(cg0Var, euh.d(30, 30.0f, (fj6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    vo voVar = new vo(parentActivity, false, false, false);
                                    ane.U(voVar, yle.y8, null);
                                    voVar.setTextSize(nm.M(20.0f));
                                    voVar.setTypeface(nm.o());
                                    voVar.setGravity((fj6.a0 ? 5 : 3) | 16);
                                    voVar.setEllipsizeByGradient(true);
                                    final boolean z11 = z7;
                                    if (z) {
                                        if (z7) {
                                            voVar.setText(fj6.M0(2131752011, null));
                                        } else {
                                            voVar.setText(fj6.M0(2131752012, null));
                                        }
                                    } else if (bxbVar == null) {
                                        voVar.setText(fj6.M0(2131751476, null));
                                    } else if (qe2.Y(bxbVar)) {
                                        voVar.setText(fj6.M0(2131751857, null));
                                    } else if (!qe2.T(bxbVar)) {
                                        voVar.setText(fj6.M0(2131748627, null));
                                    } else if (bxbVar.monoforum) {
                                        voVar.setText(fj6.M0(2131748631, null));
                                    } else if (bxbVar.megagroup) {
                                        voVar.setText(fj6.M0(2131748627, null));
                                    } else {
                                        voVar.setText(fj6.M0(2131748640, null));
                                    }
                                    boolean z12 = fj6.a0;
                                    fjVar.addView(voVar, euh.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                    fjVar.addView(ybVar2, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                    if (qe2.p0(bxbVar)) {
                                        sd0Var = sd0Var4;
                                        bxbVar2 = eVar.getMessagesController().y1(bxbVar.id);
                                    } else {
                                        sd0Var = sd0Var4;
                                        bxbVar2 = null;
                                    }
                                    boolean z13 = !z3 && k2dVar != null && (k2dVar != null && !k2dVar.bot && (k2dVar.id > j ? 1 : (k2dVar.id == j ? 0 : -1)) != 0 && mk7.w1(currentAccount).a3) && (k2dVar != null ? mk7.w1(currentAccount).Z2 : mk7.w1(currentAccount).Y2) == Integer.MAX_VALUE;
                                    final boolean[] zArr = new boolean[1];
                                    if (k2dVar != null) {
                                        oi2VarArr = oi2VarArr2;
                                        ybVar = ybVar2;
                                        arrayList = (ArrayList) mk7.w1(currentAccount).X.f(k2dVar.id);
                                    } else {
                                        oi2VarArr = oi2VarArr2;
                                        ybVar = ybVar2;
                                        arrayList = null;
                                    }
                                    boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((dc7) arrayList.get(0)).k == null || (!(((dc7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((dc7) arrayList.get(0)).k.action instanceof zec))) ? false : true;
                                    if (k2dVar != null) {
                                        f = 10.0f;
                                        if (k2dVar.bot) {
                                            sd0Var2 = sd0Var;
                                            f2 = 8.0f;
                                            if (k2dVar.id != 489000) {
                                                oi2 oi2Var = new oi2(1, uleVar, parentActivity);
                                                oi2VarArr[0] = oi2Var;
                                                oi2Var.setBackground(yle.L0(false));
                                                oi2VarArr[0].e(fj6.M0(2131753648, null), "", false, false, false);
                                                zeVar = zeVar2;
                                                oi2VarArr[0].setPadding(fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), nm.M(10.0f), fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), nm.M(10.0f));
                                                oi2 oi2Var2 = oi2VarArr[0];
                                                zArr[0] = true;
                                                oi2Var2.c(true, false);
                                                oi2VarArr[0].setMultiline(true);
                                                fjVar.addView(oi2VarArr[0], euh.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                                oi2VarArr[0].setOnClickListener(new kf(zArr, (byte) 2));
                                                sd0Var3 = sd0Var2;
                                                z9 = false;
                                                if (k2dVar == null) {
                                                    sd0 sd0Var5 = sd0Var3;
                                                    if (faf.B(k2dVar)) {
                                                        sd0Var5.p = 0.6f;
                                                        sd0Var5.f(12);
                                                        cg0Var.m(null, null, sd0Var5, k2dVar);
                                                    } else if (k2dVar.id == j) {
                                                        sd0Var5.p = 0.6f;
                                                        sd0Var5.f(1);
                                                        cg0Var.m(null, null, sd0Var5, k2dVar);
                                                    } else {
                                                        sd0Var5.p = 1.0f;
                                                        eVar.getCurrentAccount();
                                                        sd0Var5.p(k2dVar);
                                                        cg0Var.g(k2dVar, sd0Var5);
                                                    }
                                                } else {
                                                    sd0 sd0Var6 = sd0Var3;
                                                    eVar.getCurrentAccount();
                                                    sd0Var6.o(bxbVar2 != null ? bxbVar2 : bxbVar);
                                                    cg0Var.g(bxbVar2 != null ? bxbVar2 : bxbVar, sd0Var6);
                                                }
                                                if (z2) {
                                                    yb ybVar3 = ybVar;
                                                    if (!z) {
                                                        str = null;
                                                        if (k2dVar != null) {
                                                            if (z3) {
                                                                ybVar3.setText(nm.X2(fj6.a0(null, null, 2131754040, faf.r(k2dVar))));
                                                            } else if (k2dVar.id == j) {
                                                                ybVar3.setText(nm.X2(fj6.M0(2131754043, null)));
                                                                str = null;
                                                            } else if (!k2dVar.bot || k2dVar.support) {
                                                                str = null;
                                                                ybVar3.setText(nm.X2(fj6.a0(null, null, 2131754039, faf.r(k2dVar))));
                                                            } else {
                                                                str = null;
                                                                ybVar3.setText(nm.X2(fj6.a0(null, null, 2131754041, faf.r(k2dVar))));
                                                            }
                                                        } else if (qe2.T(bxbVar)) {
                                                            String a0 = bxbVar2 != null ? fj6.a0(null, null, 2131747947, bxbVar2.title) : bxbVar.title;
                                                            if (bxbVar.megagroup) {
                                                                ybVar3.setText(nm.X2(fj6.a0(null, null, 2131748249, a0)));
                                                            } else {
                                                                ybVar3.setText(nm.X2(fj6.a0(null, null, 2131752320, a0)));
                                                            }
                                                        } else {
                                                            ybVar3.setText(nm.X2(fj6.a0(null, null, 2131754057, bxbVar.title)));
                                                        }
                                                    } else if (k2dVar == null) {
                                                        String a02 = bxbVar2 != null ? fj6.a0(null, null, 2131747947, bxbVar2.title) : bxbVar.title;
                                                        if (!qe2.T(bxbVar) || (bxbVar.megagroup && !qe2.t0(bxbVar))) {
                                                            str = null;
                                                            ybVar3.setText(nm.X2(fj6.a0(null, null, 2131754062, a02)));
                                                        } else if (bxbVar.megagroup) {
                                                            str = null;
                                                            ybVar3.setText(fj6.M0(2131754065, null));
                                                        } else {
                                                            str = null;
                                                            ybVar3.setText(fj6.M0(2131754067, null));
                                                        }
                                                    } else if (z3) {
                                                        str = null;
                                                        ybVar3.setText(nm.X2(fj6.a0(null, null, 2131754061, faf.r(k2dVar))));
                                                    } else {
                                                        str = null;
                                                        if (k2dVar.id == j) {
                                                            ybVar3.setText(nm.X2(fj6.M0(2131754064, null)));
                                                        } else {
                                                            ybVar3.setText(nm.X2(fj6.a0(null, null, 2131754060, faf.r(k2dVar))));
                                                        }
                                                    }
                                                } else if (faf.D(k2dVar)) {
                                                    str = null;
                                                    ybVar.setText(nm.X2(fj6.M0(2131751504, null)));
                                                } else {
                                                    yb ybVar4 = ybVar;
                                                    str = null;
                                                    if (bxbVar == null || !qe2.V(bxbVar)) {
                                                        ybVar4.setText(nm.X2(fj6.M0(2131751508, null)));
                                                        str = null;
                                                    } else {
                                                        ybVar4.setText(nm.X2(fj6.M0(2131751507, null)));
                                                    }
                                                }
                                                if (!z2) {
                                                    M0 = fj6.M0(2131751513, str);
                                                } else if (z) {
                                                    M0 = z11 ? fj6.M0(2131752011, str) : fj6.M0(2131752013, str);
                                                } else if (z9 && zArr[0]) {
                                                    M0 = fj6.M0(qe2.V(bxbVar) ? 2131752355 : 2131751453, str);
                                                } else {
                                                    M0 = qe2.T(bxbVar) ? bxbVar.monoforum ? fj6.M0(2131748631, str) : bxbVar.megagroup ? fj6.M0(2131748626, str) : fj6.M0(2131748638, str) : fj6.M0(2131751476, str);
                                                }
                                                ze zeVar3 = zeVar;
                                                alertDialog$Builder.j(M0, new re() { // from class: ei
                                                    @Override // re
                                                    public final void u(ze zeVar4, int i) {
                                                        boolean z15 = z11;
                                                        boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final tm7 tm7Var2 = tm7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final k2d k2dVar2 = k2dVar;
                                                            boolean D = faf.D(k2dVar2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final bxb bxbVar3 = bxbVar;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final ule uleVar2 = uleVar;
                                                            if (D) {
                                                                qk.s(eVar2, z18, true, bxbVar3, k2dVar2, false, z19, zArr2[0], z20, tm7Var2, uleVar2);
                                                                return;
                                                            }
                                                            if (k2dVar2 != null && zArr2[0]) {
                                                                cn7 c0 = cn7.c0(eVar2.getCurrentAccount());
                                                                c0.a.b(new bm7(c0, k2dVar2.id, new vm7() { // from class: cj
                                                                    @Override // vm7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        tm7 tm7Var3 = tm7Var2;
                                                                        if (i2 < 50) {
                                                                            tm7Var3.n(zArr3[0]);
                                                                        } else {
                                                                            qk.s(e.this, z18, true, bxbVar3, k2dVar2, false, z19, zArr3[0], z20, tm7Var3, uleVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (qe2.T(bxbVar3) && bxbVar3.creator && !zArr2[0]) {
                                                                e21 h = alertDialog$Builder.a.h(-1, true, true);
                                                                h.d();
                                                                p1e p1eVar = new p1e();
                                                                p1eVar.peer = mk7.o1(bxbVar3);
                                                                int i2 = currentAccount;
                                                                ConnectionsManager.getInstance(i2).sendRequestTyped(p1eVar, new lc((byte) 0), new dj(h, tm7Var2, z16, zArr2, eVar2, bxbVar3, parentActivity, i2, uleVar2));
                                                                return;
                                                            }
                                                            tm7Var2 = tm7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        tm7Var2.n(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                                eVar.showDialog(zeVar3);
                                                textView = (TextView) zeVar3.d(-1);
                                                if (textView == null) {
                                                    ane.X(textView, yle.k7, null);
                                                    return;
                                                }
                                                return;
                                            }
                                            zeVar = zeVar2;
                                            if (!z2 || (((!z3 || z) && !z13) || faf.z(k2dVar) || z14)) {
                                                z8 = (z4 || z || bxbVar == null || !bxbVar.creator) ? false : true;
                                                if (!z8) {
                                                    sd0Var3 = sd0Var2;
                                                    z9 = z8;
                                                    if (k2dVar == null) {
                                                    }
                                                    if (z2) {
                                                    }
                                                    if (!z2) {
                                                    }
                                                    ze zeVar32 = zeVar;
                                                    alertDialog$Builder.j(M0, new re() { // from class: ei
                                                        @Override // re
                                                        public final void u(ze zeVar4, int i) {
                                                            boolean z15 = z11;
                                                            boolean z16 = z2;
                                                            final boolean[] zArr2 = zArr;
                                                            final tm7 tm7Var2 = tm7Var;
                                                            boolean z17 = true;
                                                            if (!z15 && !z16 && !z3) {
                                                                final k2d k2dVar2 = k2dVar;
                                                                boolean D = faf.D(k2dVar2);
                                                                final e eVar2 = eVar;
                                                                final boolean z18 = z;
                                                                final bxb bxbVar3 = bxbVar;
                                                                final boolean z19 = z4;
                                                                final boolean z20 = z6;
                                                                final ule uleVar2 = uleVar;
                                                                if (D) {
                                                                    qk.s(eVar2, z18, true, bxbVar3, k2dVar2, false, z19, zArr2[0], z20, tm7Var2, uleVar2);
                                                                    return;
                                                                }
                                                                if (k2dVar2 != null && zArr2[0]) {
                                                                    cn7 c0 = cn7.c0(eVar2.getCurrentAccount());
                                                                    c0.a.b(new bm7(c0, k2dVar2.id, new vm7() { // from class: cj
                                                                        @Override // vm7
                                                                        public final void a(int i2) {
                                                                            boolean[] zArr3 = zArr2;
                                                                            tm7 tm7Var3 = tm7Var2;
                                                                            if (i2 < 50) {
                                                                                tm7Var3.n(zArr3[0]);
                                                                            } else {
                                                                                qk.s(e.this, z18, true, bxbVar3, k2dVar2, false, z19, zArr3[0], z20, tm7Var3, uleVar2);
                                                                            }
                                                                        }
                                                                    }, (byte) 0));
                                                                    return;
                                                                }
                                                                if (qe2.T(bxbVar3) && bxbVar3.creator && !zArr2[0]) {
                                                                    e21 h = alertDialog$Builder.a.h(-1, true, true);
                                                                    h.d();
                                                                    p1e p1eVar = new p1e();
                                                                    p1eVar.peer = mk7.o1(bxbVar3);
                                                                    int i2 = currentAccount;
                                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(p1eVar, new lc((byte) 0), new dj(h, tm7Var2, z16, zArr2, eVar2, bxbVar3, parentActivity, i2, uleVar2));
                                                                    return;
                                                                }
                                                                tm7Var2 = tm7Var2;
                                                            }
                                                            if (!z16 && !zArr2[0]) {
                                                                z17 = false;
                                                            }
                                                            tm7Var2.n(z17);
                                                        }
                                                    });
                                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                                    eVar.showDialog(zeVar32);
                                                    textView = (TextView) zeVar32.d(-1);
                                                    if (textView == null) {
                                                    }
                                                }
                                            } else {
                                                z8 = false;
                                            }
                                            oi2 oi2Var3 = new oi2(1, uleVar, parentActivity);
                                            oi2VarArr[0] = oi2Var3;
                                            oi2Var3.setBackground(yle.L0(false));
                                            if (!z8) {
                                                if (!qe2.T(bxbVar) || bxbVar.megagroup) {
                                                    oi2VarArr[0].e(fj6.M0(2131751459, null), "", false, false, false);
                                                } else {
                                                    oi2VarArr[0].e(fj6.M0(2131751480, null), "", false, false, false);
                                                }
                                                z10 = true;
                                            } else if (z) {
                                                z10 = true;
                                                oi2VarArr[0].e(fj6.a0(null, null, 2131752003, faf.k(k2dVar, true)), "", false, false, false);
                                            } else {
                                                z10 = true;
                                                oi2VarArr[0].e(fj6.a0(null, null, 2131751448, faf.k(k2dVar, true)), "", false, false, false);
                                            }
                                            oi2VarArr[0].setMultiline(z10);
                                            sd0Var3 = sd0Var2;
                                            oi2VarArr[0].setPadding(!fj6.a0 ? nm.M(16.0f) : nm.M(f2), nm.M(f), !fj6.a0 ? nm.M(f2) : nm.M(16.0f), nm.M(f));
                                            fjVar.addView(oi2VarArr[0], euh.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            di diVar = new di(z8, bxbVar, alertDialog$Builder, zArr);
                                            oi2VarArr[0].setOnClickListener(new s(zArr, diVar, (byte) 15));
                                            if (z5) {
                                                oi2 oi2Var4 = oi2VarArr[0];
                                                zArr[0] = true;
                                                oi2Var4.c(true, false);
                                                diVar.run();
                                            }
                                            z9 = z8;
                                            if (k2dVar == null) {
                                            }
                                            if (z2) {
                                            }
                                            if (!z2) {
                                            }
                                            ze zeVar322 = zeVar;
                                            alertDialog$Builder.j(M0, new re() { // from class: ei
                                                @Override // re
                                                public final void u(ze zeVar4, int i) {
                                                    boolean z15 = z11;
                                                    boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final tm7 tm7Var2 = tm7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final k2d k2dVar2 = k2dVar;
                                                        boolean D = faf.D(k2dVar2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final bxb bxbVar3 = bxbVar;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final ule uleVar2 = uleVar;
                                                        if (D) {
                                                            qk.s(eVar2, z18, true, bxbVar3, k2dVar2, false, z19, zArr2[0], z20, tm7Var2, uleVar2);
                                                            return;
                                                        }
                                                        if (k2dVar2 != null && zArr2[0]) {
                                                            cn7 c0 = cn7.c0(eVar2.getCurrentAccount());
                                                            c0.a.b(new bm7(c0, k2dVar2.id, new vm7() { // from class: cj
                                                                @Override // vm7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    tm7 tm7Var3 = tm7Var2;
                                                                    if (i2 < 50) {
                                                                        tm7Var3.n(zArr3[0]);
                                                                    } else {
                                                                        qk.s(e.this, z18, true, bxbVar3, k2dVar2, false, z19, zArr3[0], z20, tm7Var3, uleVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (qe2.T(bxbVar3) && bxbVar3.creator && !zArr2[0]) {
                                                            e21 h = alertDialog$Builder.a.h(-1, true, true);
                                                            h.d();
                                                            p1e p1eVar = new p1e();
                                                            p1eVar.peer = mk7.o1(bxbVar3);
                                                            int i2 = currentAccount;
                                                            ConnectionsManager.getInstance(i2).sendRequestTyped(p1eVar, new lc((byte) 0), new dj(h, tm7Var2, z16, zArr2, eVar2, bxbVar3, parentActivity, i2, uleVar2));
                                                            return;
                                                        }
                                                        tm7Var2 = tm7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    tm7Var2.n(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                            eVar.showDialog(zeVar322);
                                            textView = (TextView) zeVar322.d(-1);
                                            if (textView == null) {
                                            }
                                        } else {
                                            zeVar = zeVar2;
                                            sd0Var2 = sd0Var;
                                        }
                                    } else {
                                        zeVar = zeVar2;
                                        sd0Var2 = sd0Var;
                                        f = 10.0f;
                                    }
                                    f2 = 8.0f;
                                    if (z2) {
                                    }
                                    if (z4) {
                                    }
                                    if (!z8) {
                                    }
                                    oi2 oi2Var32 = new oi2(1, uleVar, parentActivity);
                                    oi2VarArr[0] = oi2Var32;
                                    oi2Var32.setBackground(yle.L0(false));
                                    if (!z8) {
                                    }
                                    oi2VarArr[0].setMultiline(z10);
                                    sd0Var3 = sd0Var2;
                                    oi2VarArr[0].setPadding(!fj6.a0 ? nm.M(16.0f) : nm.M(f2), nm.M(f), !fj6.a0 ? nm.M(f2) : nm.M(16.0f), nm.M(f));
                                    fjVar.addView(oi2VarArr[0], euh.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    di diVar2 = new di(z8, bxbVar, alertDialog$Builder, zArr);
                                    oi2VarArr[0].setOnClickListener(new s(zArr, diVar2, (byte) 15));
                                    if (z5) {
                                    }
                                    z9 = z8;
                                    if (k2dVar == null) {
                                    }
                                    if (z2) {
                                    }
                                    if (!z2) {
                                    }
                                    ze zeVar3222 = zeVar;
                                    alertDialog$Builder.j(M0, new re() { // from class: ei
                                        @Override // re
                                        public final void u(ze zeVar4, int i) {
                                            boolean z15 = z11;
                                            boolean z16 = z2;
                                            final boolean[] zArr2 = zArr;
                                            final tm7 tm7Var2 = tm7Var;
                                            boolean z17 = true;
                                            if (!z15 && !z16 && !z3) {
                                                final k2d k2dVar2 = k2dVar;
                                                boolean D = faf.D(k2dVar2);
                                                final e eVar2 = eVar;
                                                final boolean z18 = z;
                                                final bxb bxbVar3 = bxbVar;
                                                final boolean z19 = z4;
                                                final boolean z20 = z6;
                                                final ule uleVar2 = uleVar;
                                                if (D) {
                                                    qk.s(eVar2, z18, true, bxbVar3, k2dVar2, false, z19, zArr2[0], z20, tm7Var2, uleVar2);
                                                    return;
                                                }
                                                if (k2dVar2 != null && zArr2[0]) {
                                                    cn7 c0 = cn7.c0(eVar2.getCurrentAccount());
                                                    c0.a.b(new bm7(c0, k2dVar2.id, new vm7() { // from class: cj
                                                        @Override // vm7
                                                        public final void a(int i2) {
                                                            boolean[] zArr3 = zArr2;
                                                            tm7 tm7Var3 = tm7Var2;
                                                            if (i2 < 50) {
                                                                tm7Var3.n(zArr3[0]);
                                                            } else {
                                                                qk.s(e.this, z18, true, bxbVar3, k2dVar2, false, z19, zArr3[0], z20, tm7Var3, uleVar2);
                                                            }
                                                        }
                                                    }, (byte) 0));
                                                    return;
                                                }
                                                if (qe2.T(bxbVar3) && bxbVar3.creator && !zArr2[0]) {
                                                    e21 h = alertDialog$Builder.a.h(-1, true, true);
                                                    h.d();
                                                    p1e p1eVar = new p1e();
                                                    p1eVar.peer = mk7.o1(bxbVar3);
                                                    int i2 = currentAccount;
                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(p1eVar, new lc((byte) 0), new dj(h, tm7Var2, z16, zArr2, eVar2, bxbVar3, parentActivity, i2, uleVar2));
                                                    return;
                                                }
                                                tm7Var2 = tm7Var2;
                                            }
                                            if (!z16 && !zArr2[0]) {
                                                z17 = false;
                                            }
                                            tm7Var2.n(z17);
                                        }
                                    });
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    eVar.showDialog(zeVar3222);
                                    textView = (TextView) zeVar3222.d(-1);
                                    if (textView == null) {
                                    }
                                }

                                public static ze s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                    TextView textView;
                                    ze M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                    eVar.showDialog(M);
                                    if (z && (textView = (TextView) M.d(-1)) != null) {
                                        ane.X(textView, yle.k7, null);
                                    }
                                    return M;
                                }

                                public static ze t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, ule uleVar) {
                                    int i2;
                                    SharedPreferences sharedPreferences = mk7.w1(t9f.w0).c4;
                                    final String p = dz7.p(j, j2, false);
                                    if (j != 0) {
                                        StringBuilder sb = new StringBuilder("color_");
                                        sb.append(p);
                                        i2 = sharedPreferences.contains(sb.toString()) ? zt6.h("color_", p, sharedPreferences, -16776961) : gj3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                    } else {
                                        i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                    }
                                    LinearLayout m = sh4.m(activity, 1);
                                    String[] strArr = {fj6.M0(2131751935, null), fj6.M0(2131751940, null), fj6.M0(2131751929, null), fj6.M0(2131751941, null), fj6.M0(2131751942, null), fj6.M0(2131751943, null), fj6.M0(2131751931, null), fj6.M0(2131751936, null), fj6.M0(2131751930, null)};
                                    final int[] iArr = {i2};
                                    for (int i3 = 0; i3 < 9; i3++) {
                                        qc9 qc9Var = new qc9(activity, uleVar);
                                        qc9Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                                        qc9Var.setTag(Integer.valueOf(i3));
                                        int i4 = vie.e[i3];
                                        qc9Var.a(i4, i4);
                                        qc9Var.b(strArr[i3], i2 == vie.f[i3]);
                                        m.addView(qc9Var);
                                        qc9Var.setOnClickListener(new eh(m, iArr));
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, activity);
                                    String M0 = fj6.M0(2131748625, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    alertDialog$Builder.n(m);
                                    alertDialog$Builder.j(fj6.M0(2131745073, null), new re() { // from class: fh
                                        @Override // re
                                        public final void u(ze zeVar2, int i5) {
                                            SharedPreferences.Editor edit = mk7.w1(t9f.w0).c4.edit();
                                            long j3 = j;
                                            int[] iArr2 = iArr;
                                            if (j3 != 0) {
                                                edit.putInt(h50.i("color_", p), iArr2[0]);
                                                dz7.n(t9f.w0).f(j3, j2);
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
                                                dz7.n(t9f.w0).g(i6);
                                            }
                                            edit.commit();
                                            runnable.run();
                                        }
                                    });
                                    alertDialog$Builder.h(fj6.M0(2131748624, null), new ch(j, i, (Object) runnable, (byte) 1));
                                    if (j != 0) {
                                        alertDialog$Builder.g(fj6.M0(2131751523, null), new n(p, runnable, (byte) 2));
                                    }
                                    return zeVar;
                                }

                                public static void t0(String str, e eVar) {
                                    if (str == null) {
                                        return;
                                    }
                                    Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                                }

                                public static void u(e eVar, String str, String str2, String str3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = fj6.M0(2131751711, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = fj6.a0("ContactNotRegistered", null, 2131751712, jx2.m(0, str, str2));
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(fj6.M0(2131748816, null), new ng((byte) 0, str3, eVar));
                                    eVar.showDialog(zeVar);
                                }

                                public static ze u0(Context context, String str, boolean z) {
                                    if (context == null || str == null) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    String M0 = fj6.M0(R.string.AppName, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = str;
                                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                    if (z) {
                                        alertDialog$Builder.g(fj6.M0(2131743236, null), new mi(context, (byte) 0));
                                    }
                                    return alertDialog$Builder.o();
                                }

                                public static AlertDialog$Builder v(Activity activity, final vm7 vm7Var) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    int i = yle.F5;
                                    final byte b = 0;
                                    alertDialog$Builder.l(R.raw.permission_request_contacts, 72, yle.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.a.X = nm.X2(fj6.M0(2131751697, null));
                                    alertDialog$Builder.j(fj6.M0(2131751696, null), new re() { // from class: pi
                                        @Override // re
                                        public final void u(ze zeVar, int i2) {
                                            byte b2 = b;
                                            vm7 vm7Var2 = vm7Var;
                                            switch (b2) {
                                                case 0:
                                                    vm7Var2.a(1);
                                                    break;
                                                default:
                                                    vm7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    final byte b2 = 1;
                                    alertDialog$Builder.g(fj6.M0(2131751695, null), new re() { // from class: pi
                                        @Override // re
                                        public final void u(ze zeVar, int i2) {
                                            byte b22 = b2;
                                            vm7 vm7Var2 = vm7Var;
                                            switch (b22) {
                                                case 0:
                                                    vm7Var2.a(1);
                                                    break;
                                                default:
                                                    vm7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    return alertDialog$Builder;
                                }

                                public static void v0(c08 c08Var, c08 c08Var2, c08 c08Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.set(2, c08Var2.getValue());
                                    calendar.set(1, c08Var3.getValue());
                                    c08Var.setMinValue(1);
                                    c08Var.setMaxValue(calendar.getActualMaximum(5));
                                }

                                public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, tg tgVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    final c08 c08Var = new c08(context, null);
                                    final c08 c08Var2 = new c08(context, null);
                                    final c08 c08Var3 = new c08(context, null);
                                    linearLayout.addView(c08Var2, euh.l(0.3f, 0, -2));
                                    final byte b = 0;
                                    c08Var2.setOnScrollListener(new zz7() { // from class: hh
                                        @Override // zz7
                                        public final void c(int i7) {
                                            byte b2 = b;
                                            c08 c08Var4 = c08Var3;
                                            c08 c08Var5 = c08Var;
                                            c08 c08Var6 = c08Var2;
                                            boolean z2 = z;
                                            switch (b2) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        qk.d(c08Var6, c08Var5, c08Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        qk.d(c08Var6, c08Var5, c08Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        qk.d(c08Var6, c08Var5, c08Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    c08Var.setMinValue(0);
                                    c08Var.setMaxValue(11);
                                    linearLayout.addView(c08Var, euh.l(0.3f, 0, -2));
                                    c08Var.setFormatter(new pb3((byte) 23));
                                    c08Var.setOnValueChangedListener(new ih(c08Var2, c08Var, c08Var3, (byte) 0));
                                    final byte b2 = 1;
                                    c08Var.setOnScrollListener(new zz7() { // from class: hh
                                        @Override // zz7
                                        public final void c(int i7) {
                                            byte b22 = b2;
                                            c08 c08Var4 = c08Var3;
                                            c08 c08Var5 = c08Var;
                                            c08 c08Var6 = c08Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        qk.d(c08Var6, c08Var5, c08Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        qk.d(c08Var6, c08Var5, c08Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        qk.d(c08Var6, c08Var5, c08Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i7 = calendar.get(1);
                                    c08Var3.setMinValue(i + i7);
                                    c08Var3.setMaxValue(i2 + i7);
                                    c08Var3.setValue(i7 + i3);
                                    linearLayout.addView(c08Var3, euh.l(0.4f, 0, -2));
                                    c08Var3.setOnValueChangedListener(new ih(c08Var2, c08Var, c08Var3, (byte) 1));
                                    final byte b3 = 2;
                                    c08Var3.setOnScrollListener(new zz7() { // from class: hh
                                        @Override // zz7
                                        public final void c(int i72) {
                                            byte b22 = b3;
                                            c08 c08Var4 = c08Var3;
                                            c08 c08Var5 = c08Var;
                                            c08 c08Var6 = c08Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i72 == 0) {
                                                        qk.d(c08Var6, c08Var5, c08Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i72 == 0) {
                                                        qk.d(c08Var6, c08Var5, c08Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i72 == 0) {
                                                        qk.d(c08Var6, c08Var5, c08Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    v0(c08Var2, c08Var, c08Var3);
                                    if (z) {
                                        d(c08Var2, c08Var, c08Var3);
                                    }
                                    if (i4 != -1) {
                                        c08Var2.setValue(i4);
                                        c08Var.setValue(i5);
                                        c08Var3.setValue(i6);
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    alertDialog$Builder.a.V = str;
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(fj6.M0(2131745073, null), new kh(z, c08Var2, c08Var, c08Var3, tgVar));
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    return alertDialog$Builder;
                                }

                                public static void x(Context context, String str, String str2, long j, ok okVar) {
                                    if (context == null) {
                                        return;
                                    }
                                    int v0 = yle.v0(null, yle.d5, false);
                                    int v02 = yle.v0(null, yle.b5, false);
                                    yle.v0(null, yle.sj, false);
                                    yle.v0(null, yle.wj, false);
                                    yle.v0(null, yle.y8, false);
                                    yle.v0(null, yle.A8, false);
                                    yle.v0(null, yle.c6, false);
                                    int v03 = yle.v0(null, yle.Bi, false);
                                    int v04 = yle.v0(null, yle.xi, false);
                                    int v05 = yle.v0(null, yle.zi, false);
                                    j75 j75Var = new j75(context, (ule) null);
                                    ((dz0) j75Var.b).x0 = false;
                                    c08 c08Var = new c08(context, null);
                                    c08Var.setTextColor(v0);
                                    c08Var.setTextOffset(nm.M(10.0f));
                                    c08Var.setItemCount(5);
                                    qj qjVar = new qj(context, null);
                                    qjVar.setItemCount(5);
                                    qjVar.setTextColor(v0);
                                    qjVar.setTextOffset(-nm.M(10.0f));
                                    sj sjVar = new sj(context, null);
                                    sjVar.setItemCount(5);
                                    sjVar.setTextColor(v0);
                                    sjVar.setTextOffset(-nm.M(34.0f));
                                    c08 c08Var2 = c08Var;
                                    lj ljVar = new lj(context, c08Var2, qjVar, sjVar, (byte) 2);
                                    ljVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    ljVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextColor(v0);
                                    textView.setTextSize(1, 20.0f);
                                    textView.setTypeface(nm.o());
                                    frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new q8((byte) 4));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    ljVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    yb ybVar = new yb(context, (byte) 5);
                                    linearLayout.addView(c08Var2, euh.l(0.5f, 0, ex7.s4));
                                    c08Var2.setMinValue(0);
                                    c08Var2.setMaxValue(365);
                                    c08Var2.setWrapSelectorWheel(false);
                                    c08Var2.setFormatter(new pb3((byte) 26));
                                    ag agVar = new ag((Object) c08Var2, (Object) qjVar, (Object) sjVar, (byte) 1);
                                    c08Var2.setOnValueChangedListener(agVar);
                                    qjVar.setMinValue(0);
                                    qjVar.setMaxValue(23);
                                    linearLayout.addView(qjVar, euh.l(0.2f, 0, ex7.s4));
                                    qjVar.setFormatter(new pb3((byte) 27));
                                    qjVar.setOnValueChangedListener(agVar);
                                    sjVar.setMinValue(0);
                                    sjVar.setMaxValue(59);
                                    sjVar.setValue(0);
                                    sjVar.setFormatter(new pb3((byte) 28));
                                    linearLayout.addView(sjVar, euh.l(0.3f, 0, ex7.s4));
                                    sjVar.setOnValueChangedListener(agVar);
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
                                            sjVar.setValue(calendar.get(12));
                                            qjVar.setValue(calendar.get(11));
                                            c08Var2 = c08Var2;
                                            c08Var2.setValue(timeInMillis);
                                        } else {
                                            c08Var2 = c08Var2;
                                        }
                                    }
                                    g(null, null, 0L, 0L, 0, c08Var2, qjVar, sjVar);
                                    ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                    ybVar.setGravity(17);
                                    ybVar.setTextColor(v03);
                                    ybVar.setTextSize(1, 14.0f);
                                    ybVar.setTypeface(nm.o());
                                    int M = nm.M(8.0f);
                                    ybVar.setBackgroundDrawable(yle.h0(M, M, M, M, v04, v05, v05));
                                    ybVar.setText(str2);
                                    ljVar.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
                                    ybVar.setOnClickListener(new oh(c08Var2, qjVar, sjVar, calendar, okVar, j75Var, (byte) 0));
                                    dz0 dz0Var = (dz0) j75Var.b;
                                    dz0Var.Q = ljVar;
                                    dz0Var.show();
                                    dz0Var.p0(v02);
                                    dz0Var.E(v02);
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:415:0x0205, code lost:
                                
                                    if (java.lang.Math.abs(r11 - r0.k.date) > 86400) goto L92;
                                 */
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:154:0x06b2  */
                                /* JADX WARN: Removed duplicated region for block: B:157:0x06fe  */
                                /* JADX WARN: Removed duplicated region for block: B:160:0x07d6  */
                                /* JADX WARN: Removed duplicated region for block: B:171:0x087b  */
                                /* JADX WARN: Removed duplicated region for block: B:175:0x0947  */
                                /* JADX WARN: Removed duplicated region for block: B:178:0x0955  */
                                /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:181:0x08b7  */
                                /* JADX WARN: Removed duplicated region for block: B:194:0x0816  */
                                /* JADX WARN: Removed duplicated region for block: B:222:0x0716  */
                                /* JADX WARN: Removed duplicated region for block: B:258:0x06d9  */
                                /* JADX WARN: Type inference failed for: r8v31 */
                                /* JADX WARN: Type inference failed for: r8v32, types: [java.lang.String, re, ule] */
                                /* JADX WARN: Type inference failed for: r8v34 */
                                /* JADX WARN: Type inference failed for: r8v57 */
                                /* JADX WARN: Type inference failed for: r8v58 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void y(final e eVar, final k2d k2dVar, final bxb bxbVar, final TLRPC.EncryptedChat encryptedChat, final dxb dxbVar, final long j, final dc7 dc7Var, final SparseArray[] sparseArrayArr, final xb7 xb7Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final hn1 hn1Var, final ule uleVar) {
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
                                    byte b;
                                    ze zeVar;
                                    int i6;
                                    boolean z9;
                                    boolean z10;
                                    boolean z11;
                                    oi2 oi2Var;
                                    String str;
                                    int i7;
                                    int i8;
                                    aec aecVar;
                                    final boolean z12;
                                    ze zeVar2;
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
                                    aec aecVar2;
                                    int i11;
                                    int i12;
                                    final int i13;
                                    TLRPC.Message message;
                                    int i14;
                                    dc7 dc7Var2 = dc7Var;
                                    boolean z15 = i2 == 1;
                                    boolean z16 = i2 == 3;
                                    if (eVar == null) {
                                        return;
                                    }
                                    if ((k2dVar == null && bxbVar == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                        return;
                                    }
                                    final int currentAccount = eVar.getCurrentAccount();
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, uleVar, parentActivity);
                                    float f = hn1Var != null ? 0.5f : 0.6f;
                                    ze zeVar3 = alertDialog$Builder2.a;
                                    zeVar3.R0 = f;
                                    int size = xb7Var != null ? xb7Var.d.size() : dc7Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                    if (encryptedChat != null) {
                                        z = z16;
                                        j2 = gj3.E(encryptedChat.id);
                                    } else {
                                        z = z16;
                                        j2 = k2dVar != null ? k2dVar.id : -bxbVar.id;
                                    }
                                    if (z15) {
                                        if (dc7Var2 == null || (message = dc7Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                            if (xb7Var != null) {
                                                ArrayList arrayList = xb7Var.d;
                                                if (!arrayList.isEmpty() && arrayList.get(0) != null && ((dc7) arrayList.get(0)).k != null && ((dc7) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                    int i15 = ((dc7) arrayList.get(0)).k.date;
                                                    i13 = ((dc7) arrayList.get(0)).k.schedule_repeat_period;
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
                                            String a0 = fj6.a0(null, null, 2131748123, Integer.valueOf(i13));
                                            if (i13 == 31536000) {
                                                a0 = fj6.M0(2131748119, null);
                                            } else if (i13 >= 2592000) {
                                                a0 = fj6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                            } else if (i13 >= 604800) {
                                                a0 = fj6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                            } else if (i13 >= 86400) {
                                                a0 = fj6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                            }
                                            String str4 = a0;
                                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, uleVar, parentActivity);
                                            String M0 = fj6.M0(2131748117, null);
                                            ze zeVar4 = alertDialog$Builder3.a;
                                            zeVar4.V = M0;
                                            zeVar4.X = fj6.M0(2131748118, null);
                                            final int i16 = i12;
                                            alertDialog$Builder3.g(str4, new re() { // from class: hf
                                                @Override // re
                                                public final void u(ze zeVar5, int i17) {
                                                    xb7 xb7Var2 = xb7.this;
                                                    int i18 = currentAccount;
                                                    e eVar2 = eVar;
                                                    int i19 = i16;
                                                    int i20 = i13;
                                                    if (xb7Var2 != null) {
                                                        ArrayList arrayList2 = xb7Var2.d;
                                                        if (!arrayList2.isEmpty()) {
                                                            oha.B(i18).t((dc7) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                            return;
                                                        }
                                                    }
                                                    oha.B(i18).t(dc7Var, eVar2, i19 + i20, i20);
                                                }
                                            });
                                            final long j3 = j2;
                                            final boolean z17 = z;
                                            alertDialog$Builder3.h(fj6.M0(2131748130, null), new re() { // from class: mf
                                                @Override // re
                                                public final void u(ze zeVar5, int i17) {
                                                    SparseArray[] sparseArrayArr2;
                                                    ArrayList arrayList2;
                                                    int i18;
                                                    long j4;
                                                    ArrayList arrayList3;
                                                    ukc ukcVar;
                                                    int i19;
                                                    long j5;
                                                    ArrayList arrayList4;
                                                    boolean z18 = z17;
                                                    int i20 = currentAccount;
                                                    long e = z18 ? t9f.h(i20).e() : j3;
                                                    dc7 dc7Var3 = dc7Var;
                                                    TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                    long j6 = j;
                                                    int i21 = i;
                                                    int i22 = i2;
                                                    ArrayList arrayList5 = null;
                                                    if (dc7Var3 != null) {
                                                        ArrayList arrayList6 = new ArrayList();
                                                        xb7 xb7Var2 = xb7Var;
                                                        if (xb7Var2 != null) {
                                                            ArrayList arrayList7 = xb7Var2.d;
                                                            int i23 = 0;
                                                            while (i23 < arrayList7.size()) {
                                                                dc7 dc7Var4 = (dc7) arrayList7.get(i23);
                                                                arrayList6.add(Integer.valueOf(dc7Var4.j1()));
                                                                if (encryptedChat2 != null) {
                                                                    arrayList4 = arrayList6;
                                                                    if (dc7Var4.k.random_id == 0 || dc7Var4.D == 10) {
                                                                        i19 = i20;
                                                                        j5 = e;
                                                                    } else {
                                                                        if (arrayList5 == null) {
                                                                            arrayList5 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList8 = arrayList5;
                                                                        i19 = i20;
                                                                        j5 = e;
                                                                        arrayList8.add(Long.valueOf(dc7Var4.k.random_id));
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
                                                            arrayList6.add(Integer.valueOf(dc7Var3.j1()));
                                                            if (encryptedChat2 != null && dc7Var3.k.random_id != 0 && dc7Var3.D != 10) {
                                                                ArrayList arrayList9 = new ArrayList();
                                                                arrayList9.add(Long.valueOf(dc7Var3.k.random_id));
                                                                arrayList3 = arrayList9;
                                                                mk7.w1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (ukcVar = dc7Var3.k.peer_id) != null && ukcVar.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                            }
                                                        }
                                                        arrayList3 = arrayList5;
                                                        mk7.w1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (ukcVar = dc7Var3.k.peer_id) != null && ukcVar.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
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
                                                                    dc7 dc7Var5 = (dc7) sparseArrayArr2[i24].valueAt(i26);
                                                                    long j8 = dc7Var5.k.random_id;
                                                                    if (j8 != 0 && dc7Var5.D != 10) {
                                                                        arrayList11.add(Long.valueOf(j8));
                                                                    }
                                                                }
                                                                arrayList2 = arrayList11;
                                                            } else {
                                                                arrayList2 = null;
                                                            }
                                                            mk7.w1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                            sparseArrayArr2[i24].clear();
                                                            i24--;
                                                        }
                                                    }
                                                    runnable.run();
                                                }
                                            });
                                            alertDialog$Builder3.j(fj6.M0(2131752532, null), null);
                                            alertDialog$Builder3.c(-2);
                                            alertDialog$Builder3.c(-3);
                                            final byte b2 = 2;
                                            zeVar4.R = new DialogInterface.OnDismissListener() { // from class: jf
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b3 = b2;
                                                    hn1 hn1Var2 = hn1Var;
                                                    switch (b3) {
                                                        case 0:
                                                            hn1Var2.run();
                                                            break;
                                                        case 1:
                                                            if (hn1Var2 != null) {
                                                                hn1Var2.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (hn1Var2 != null) {
                                                                hn1Var2.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            alertDialog$Builder3.o();
                                            return;
                                        }
                                        dc7Var2 = dc7Var;
                                    }
                                    final hn1 hn1Var2 = hn1Var;
                                    final int i17 = currentAccount;
                                    int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                    mk7.w1(i17).r4.h.g(TimeUnit.SECONDS);
                                    if (dc7Var2 != null) {
                                        z3 = !dc7Var2.h3() || Math.abs(currentTime - dc7Var2.k.date) > 86400;
                                        if (dc7Var2.d4()) {
                                            TLRPC.Message message2 = dc7Var2.k;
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
                                                    dc7 dc7Var3 = (dc7) sparseArrayArr[i3].valueAt(i19);
                                                    if (dc7Var3.h3()) {
                                                        i4 = i19;
                                                    } else {
                                                        i4 = i19;
                                                    }
                                                    z18 = true;
                                                    if (dc7Var3.d4()) {
                                                        TLRPC.Message message3 = dc7Var3.k;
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
                                    if (xb7Var != null) {
                                        ArrayList arrayList2 = xb7Var.d;
                                        z6 = z4;
                                        z5 = z3;
                                        int i20 = 0;
                                        while (i20 < arrayList2.size()) {
                                            dc7 dc7Var4 = (dc7) arrayList2.get(i20);
                                            if (dc7Var4.d4()) {
                                                TLRPC.Message message4 = dc7Var4.k;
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
                                    boolean z20 = k2dVar != null && mk7.w1(i17).a3;
                                    int i21 = k2dVar != null ? mk7.w1(i17).Z2 : mk7.w1(i17).Y2;
                                    if (encryptedChat == null && k2dVar != null && z20) {
                                        z7 = z20;
                                        if (i21 == Integer.MAX_VALUE) {
                                            z8 = true;
                                            if (bxbVar != null || !bxbVar.megagroup || z15 || z) {
                                                i5 = i17;
                                                if (!z15 || z || qe2.T(bxbVar) || encryptedChat != null) {
                                                    b = 1;
                                                    zeVar = zeVar3;
                                                    i6 = 0;
                                                    z9 = false;
                                                } else {
                                                    if ((k2dVar == null || k2dVar.id == t9f.h(i5).e() || (k2dVar.bot && !k2dVar.support)) && bxbVar == null) {
                                                        i6 = 0;
                                                        z11 = false;
                                                    } else if (dc7Var2 != null) {
                                                        i6 = (dc7Var2.A4() || !((aecVar = dc7Var2.k.action) == null || (aecVar instanceof bfc) || (aecVar instanceof ggc) || (aecVar instanceof hgc) || (aecVar instanceof dfc) || (aecVar instanceof ogc)) || (!(dc7Var2.b4() || z7 || qe2.N(bxbVar)) || currentTime - dc7Var2.k.date > i21)) ? 0 : 1;
                                                        z11 = !dc7Var2.b4();
                                                    } else {
                                                        int i22 = 1;
                                                        z11 = false;
                                                        int i23 = 0;
                                                        while (i22 >= 0) {
                                                            int i24 = 0;
                                                            while (true) {
                                                                i8 = i22;
                                                                if (i24 < sparseArrayArr[i22].size()) {
                                                                    dc7 dc7Var5 = (dc7) sparseArrayArr[i8].valueAt(i24);
                                                                    int i25 = i24;
                                                                    aec aecVar3 = dc7Var5.k.action;
                                                                    boolean z21 = z11;
                                                                    if ((aecVar3 == null || (aecVar3 instanceof bfc) || (aecVar3 instanceof ggc) || (aecVar3 instanceof hgc) || (aecVar3 instanceof dfc)) && ((dc7Var5.b4() || z7 || (bxbVar != null && qe2.w(2, bxbVar))) && currentTime - dc7Var5.k.date <= i21)) {
                                                                        i23++;
                                                                        if (!z21 && !dc7Var5.b4()) {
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
                                                    if (i6 <= 0 || !z5 || (k2dVar != null && faf.z(k2dVar))) {
                                                        b = 1;
                                                        zeVar = zeVar3;
                                                        z9 = z11;
                                                    } else {
                                                        FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                        oi2 oi2Var2 = new oi2(1, uleVar, parentActivity);
                                                        oi2Var2.setBackgroundDrawable(yle.L0(false));
                                                        if (z8) {
                                                            oi2Var = oi2Var2;
                                                            oi2Var.e(fj6.a0("DeleteMessagesOptionAlso", null, 2131751448, faf.k(k2dVar, true)), "", false, false, false);
                                                        } else {
                                                            oi2Var = oi2Var2;
                                                            if (bxbVar == null) {
                                                                str = null;
                                                                i7 = 2131751449;
                                                            } else if (z11 || i6 == size) {
                                                                oi2Var.e(fj6.M0(2131751463, null), "", false, false, false);
                                                            } else {
                                                                i7 = 2131751449;
                                                                str = null;
                                                            }
                                                            oi2Var.e(fj6.M0(i7, str), "", false, false, false);
                                                        }
                                                        oi2 oi2Var3 = oi2Var;
                                                        oi2Var3.setPadding(fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                                                        frameLayout.addView(oi2Var3, euh.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                        b = 1;
                                                        oi2Var3.setOnClickListener(new kf(zArr, b));
                                                        alertDialog$Builder2.n(frameLayout);
                                                        zeVar3.K = (byte) 9;
                                                        zeVar = zeVar3;
                                                        z10 = true;
                                                        z9 = z11;
                                                    }
                                                }
                                                z10 = false;
                                            } else {
                                                ArrayList arrayList3 = new ArrayList();
                                                if (dc7Var2 != null) {
                                                    aec aecVar4 = dc7Var2.k.action;
                                                    if (aecVar4 == null || (aecVar4 instanceof bfc) || (aecVar4 instanceof oec) || (aecVar4 instanceof sec) || (aecVar4 instanceof jec)) {
                                                        if (xb7Var != null) {
                                                            arrayList3.addAll(xb7Var.d);
                                                        } else {
                                                            arrayList3.add(dc7Var2);
                                                        }
                                                    }
                                                    i9 = (!dc7Var2.A4() && dc7.E0(dc7Var2.k) == j && ((aecVar2 = dc7Var2.k.action) == null || (aecVar2 instanceof bfc)) && dc7Var2.b4() && currentTime - dc7Var2.k.date <= i21) ? 1 : 0;
                                                } else {
                                                    int i26 = 1;
                                                    int i27 = 0;
                                                    while (i26 >= 0) {
                                                        int i28 = i27;
                                                        int i29 = 0;
                                                        while (i29 < sparseArrayArr[i26].size()) {
                                                            dc7 dc7Var6 = (dc7) sparseArrayArr[i26].valueAt(i29);
                                                            int i30 = i29;
                                                            if (i26 == 1 && dc7Var6.b4()) {
                                                                TLRPC.Message message5 = dc7Var6.k;
                                                                i10 = i26;
                                                                if (message5.action == null && currentTime - message5.date <= i21) {
                                                                    i28++;
                                                                }
                                                            } else {
                                                                i10 = i26;
                                                            }
                                                            arrayList3.add(dc7Var6);
                                                            i29 = i30 + 1;
                                                            i26 = i10;
                                                        }
                                                        i26--;
                                                        i27 = i28;
                                                    }
                                                    i9 = i27;
                                                }
                                                int i31 = i9;
                                                byte b3 = 0;
                                                ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new nf(b3)).mapToLong(new pf(b3)).distinct().mapToObj(new LongFunction() { // from class: qf
                                                    @Override // java.util.function.LongFunction
                                                    public final Object apply(long j4) {
                                                        int i32 = i17;
                                                        return j4 > 0 ? mk7.w1(i32).b2(Long.valueOf(j4)) : mk7.w1(i32).O0(Long.valueOf(-j4));
                                                    }
                                                }).filter(new nf((byte) 1)).filter(new rf((byte) 0, t9f.h(i17).e())).collect(Collectors.toCollection(new ln1((byte) 0)));
                                                if (!arrayList4.isEmpty()) {
                                                    if (channelParticipantArr != null) {
                                                        yh3 yh3Var = new yh3(eVar, bxbVar, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                        if (hn1Var2 != null) {
                                                            final byte b4 = 0;
                                                            yh3Var.J0 = new DialogInterface.OnDismissListener() { // from class: jf
                                                                @Override // android.content.DialogInterface.OnDismissListener
                                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                                    byte b32 = b4;
                                                                    hn1 hn1Var22 = hn1Var2;
                                                                    switch (b32) {
                                                                        case 0:
                                                                            hn1Var22.run();
                                                                            break;
                                                                        case 1:
                                                                            if (hn1Var22 != null) {
                                                                                hn1Var22.run();
                                                                                break;
                                                                            }
                                                                            break;
                                                                        default:
                                                                            if (hn1Var22 != null) {
                                                                                hn1Var22.run();
                                                                                break;
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                        }
                                                        yh3Var.show();
                                                        return;
                                                    }
                                                    final ze[] zeVarArr = {new ze(3, null, parentActivity)};
                                                    final int size2 = arrayList4.size();
                                                    final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                    int[] iArr = new int[size2];
                                                    int[] iArr2 = new int[1];
                                                    final int i32 = 0;
                                                    while (i32 < size2) {
                                                        ttd ttdVar = new ttd();
                                                        ttdVar.channel = mk7.k1(bxbVar);
                                                        ttdVar.participant = mk7.r1((TLObject) arrayList4.get(i32));
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                        ArrayList arrayList5 = arrayList4;
                                                        final int[] iArr3 = iArr2;
                                                        final int[] iArr4 = iArr;
                                                        final hn1 hn1Var3 = hn1Var2;
                                                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: sf
                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                                final int[] iArr5 = iArr3;
                                                                final int[] iArr6 = iArr4;
                                                                final int i33 = i32;
                                                                final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                                final int i34 = size2;
                                                                final ze[] zeVarArr2 = zeVarArr;
                                                                final e eVar2 = eVar;
                                                                final k2d k2dVar2 = k2dVar;
                                                                final bxb bxbVar2 = bxbVar;
                                                                final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                                final dxb dxbVar2 = dxbVar;
                                                                final long j4 = j;
                                                                final dc7 dc7Var7 = dc7Var;
                                                                final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                                final xb7 xb7Var2 = xb7Var;
                                                                final int i35 = i;
                                                                final int i36 = i2;
                                                                final Runnable runnable2 = runnable;
                                                                final hn1 hn1Var4 = hn1Var3;
                                                                final ule uleVar2 = uleVar;
                                                                nm.h3(new Runnable() { // from class: og
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        ze[] zeVarArr3 = zeVarArr2;
                                                                        int[] iArr7 = iArr5;
                                                                        iArr7[0] = iArr7[0] + 1;
                                                                        int[] iArr8 = iArr6;
                                                                        int i37 = i33;
                                                                        iArr8[i37] = 0;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.ChannelParticipant[] channelParticipantArr4 = channelParticipantArr3;
                                                                        if (tLObject2 != null) {
                                                                            channelParticipantArr4[i37] = ((e9d) tLObject2).participant;
                                                                        }
                                                                        if (iArr7[0] == i34) {
                                                                            try {
                                                                                zeVarArr3[0].dismiss();
                                                                            } catch (Throwable unused) {
                                                                            }
                                                                            zeVarArr3[0] = null;
                                                                            qk.y(eVar2, k2dVar2, bxbVar2, encryptedChat2, dxbVar2, j4, dc7Var7, sparseArrayArr2, xb7Var2, i35, i36, channelParticipantArr4, runnable2, hn1Var4, uleVar2);
                                                                        }
                                                                    }
                                                                });
                                                            }
                                                        };
                                                        int i33 = i32;
                                                        iArr4[i33] = connectionsManager.sendRequest(ttdVar, requestDelegate);
                                                        hn1Var2 = hn1Var;
                                                        size2 = size2;
                                                        iArr = iArr4;
                                                        iArr2 = iArr3;
                                                        i32 = i33 + 1;
                                                        i17 = i17;
                                                        arrayList4 = arrayList5;
                                                    }
                                                    nm.i3(new xe7((Object) zeVarArr, (Object) iArr, i17, (Object) hn1Var, (Object) eVar, (byte) 1), 1000L);
                                                    return;
                                                }
                                                i5 = i17;
                                                if (i31 <= 0 || !z5) {
                                                    z14 = false;
                                                } else {
                                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                    oi2 oi2Var4 = new oi2(1, uleVar, parentActivity);
                                                    oi2Var4.setBackgroundDrawable(yle.L0(false));
                                                    oi2Var4.e(fj6.M0(2131751449, null), "", false, false, false);
                                                    byte b5 = 0;
                                                    oi2Var4.setPadding(fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                                                    frameLayout2.addView(oi2Var4, euh.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    oi2Var4.setOnClickListener(new kf(zArr, b5));
                                                    alertDialog$Builder2.n(frameLayout2);
                                                    zeVar3.K = (byte) 9;
                                                    z14 = true;
                                                }
                                                zeVar = zeVar3;
                                                z10 = z14;
                                                i6 = i31;
                                                b = 1;
                                                z9 = false;
                                            }
                                            ze zeVar5 = zeVar;
                                            int i34 = i6;
                                            final long j4 = j2;
                                            int i35 = size;
                                            boolean z22 = z2;
                                            final int i36 = i5;
                                            final int i37 = b;
                                            z12 = z;
                                            re reVar = new re() { // from class: lf
                                                /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                                /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                                /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                                /* JADX WARN: Type inference failed for: r3v13 */
                                                /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                                /* JADX WARN: Type inference failed for: r3v15 */
                                                @Override // re
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                */
                                                public final void u(ze zeVar6, int i38) {
                                                    SparseArray[] sparseArrayArr2;
                                                    ArrayList arrayList6;
                                                    int i39;
                                                    long j5;
                                                    char c;
                                                    ArrayList arrayList7;
                                                    ?? r3;
                                                    ArrayList arrayList8;
                                                    long j6;
                                                    int i40;
                                                    int size3;
                                                    int i41;
                                                    long j7;
                                                    ukc ukcVar;
                                                    long j8;
                                                    boolean z23 = z12;
                                                    int i42 = i36;
                                                    long e = z23 ? t9f.h(i42).e() : j4;
                                                    dc7 dc7Var7 = dc7Var;
                                                    TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                    long j9 = j;
                                                    int i43 = i;
                                                    boolean[] zArr2 = zArr;
                                                    int i44 = i2;
                                                    ArrayList arrayList9 = null;
                                                    if (dc7Var7 != null) {
                                                        ArrayList arrayList10 = new ArrayList();
                                                        ArrayList arrayList11 = new ArrayList();
                                                        xb7 xb7Var2 = xb7Var;
                                                        if (xb7Var2 != null) {
                                                            ArrayList arrayList12 = xb7Var2.d;
                                                            c = 0;
                                                            int i45 = 0;
                                                            while (i45 < arrayList12.size()) {
                                                                dc7 dc7Var8 = (dc7) arrayList12.get(i45);
                                                                int i46 = i42;
                                                                if (dc7.q3(dc7Var8.k)) {
                                                                    arrayList10.add(dc7Var8);
                                                                } else {
                                                                    arrayList11.add(Integer.valueOf(dc7Var8.j1()));
                                                                    if (encryptedChat2 != null) {
                                                                        j8 = e;
                                                                        if (dc7Var8.k.random_id != 0 && dc7Var8.D != 10) {
                                                                            if (arrayList9 == null) {
                                                                                arrayList9 = new ArrayList();
                                                                            }
                                                                            ArrayList arrayList13 = arrayList9;
                                                                            arrayList13.add(Long.valueOf(dc7Var8.k.random_id));
                                                                            arrayList9 = arrayList13;
                                                                        }
                                                                        i45++;
                                                                        e = j8;
                                                                        i42 = i46;
                                                                    }
                                                                }
                                                                j8 = e;
                                                                i45++;
                                                                e = j8;
                                                                i42 = i46;
                                                            }
                                                            i39 = i42;
                                                            j5 = e;
                                                        } else {
                                                            i39 = i42;
                                                            j5 = e;
                                                            c = 0;
                                                            if (dc7.q3(dc7Var7.k)) {
                                                                arrayList10.add(dc7Var7);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(dc7Var7.j1()));
                                                                if (encryptedChat2 != null && dc7Var7.k.random_id != 0 && dc7Var7.D != 10) {
                                                                    ArrayList arrayList14 = new ArrayList();
                                                                    arrayList14.add(Long.valueOf(dc7Var7.k.random_id));
                                                                    arrayList7 = arrayList14;
                                                                    long j10 = (j9 == 0 && (ukcVar = dc7Var7.k.peer_id) != null && ukcVar.chat_id == (-j9)) ? j9 : j5;
                                                                    if (arrayList11.isEmpty()) {
                                                                        r3 = c;
                                                                        arrayList8 = arrayList10;
                                                                        j6 = j10;
                                                                        i40 = 1;
                                                                        mk7.w1(i39).X(arrayList11, arrayList7, encryptedChat2, j6, i43, zArr2[c], i44);
                                                                    } else {
                                                                        r3 = c;
                                                                        arrayList8 = arrayList10;
                                                                        j6 = j10;
                                                                        i40 = 1;
                                                                    }
                                                                    size3 = arrayList8.size();
                                                                    i41 = r3;
                                                                    while (i41 < size3) {
                                                                        Object obj = arrayList8.get(i41);
                                                                        i41++;
                                                                        dc7 dc7Var9 = (dc7) obj;
                                                                        mk7 w1 = mk7.w1(i39);
                                                                        ArrayList arrayList15 = new ArrayList();
                                                                        arrayList15.add(Integer.valueOf(dc7Var9.j1()));
                                                                        if (j6 == 0 || !gj3.y(j6)) {
                                                                            j7 = 0;
                                                                        } else {
                                                                            bxb O0 = w1.O0(Long.valueOf(-j6));
                                                                            j7 = qe2.T(O0) ? O0.id : 0L;
                                                                        }
                                                                        w1.w3(arrayList15, j6);
                                                                        cn7 messagesStorage = w1.getMessagesStorage();
                                                                        int T0 = dc7Var9.T0();
                                                                        messagesStorage.getClass();
                                                                        sp6 sp6Var = new sp6(i40);
                                                                        ArrayList arrayList16 = new ArrayList(i40);
                                                                        arrayList16.add(Integer.valueOf(T0));
                                                                        sp6Var.k(j6, arrayList16);
                                                                        messagesStorage.L(new lh7((Object) messagesStorage, (Object) sp6Var, (boolean) r3, (byte) 2));
                                                                        w1.getMessagesStorage().U0(j6, arrayList15, true, true, dc7.r5(dc7Var9.k) ? 9 : r3, i43);
                                                                        w1.getMessagesStorage().Y1(j6, j7, arrayList15, null);
                                                                        ex7 notificationCenter = w1.getNotificationCenter();
                                                                        Long valueOf = Long.valueOf(j7);
                                                                        Integer valueOf2 = Integer.valueOf((int) r3);
                                                                        Object[] objArr = new Object[6];
                                                                        objArr[r3] = arrayList15;
                                                                        objArr[i40] = valueOf;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        objArr[2] = bool;
                                                                        objArr[3] = bool;
                                                                        objArr[4] = bool;
                                                                        objArr[5] = valueOf2;
                                                                        notificationCenter.k(ex7.v, objArr);
                                                                        if (!dc7.r5(dc7Var9.k) || dc7Var9.p5()) {
                                                                            rwd rwdVar = new rwd();
                                                                            rwdVar.peer = w1.n1(dc7.E0(dc7Var9.k));
                                                                            TLRPC.Message message6 = dc7Var9.k;
                                                                            rwdVar.receiver_id = w1.s1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                            rwdVar.id = dc7Var9.T0();
                                                                            w1.getConnectionsManager().sendRequestTyped(rwdVar, new lr0(r3));
                                                                        } else {
                                                                            swd swdVar = new swd();
                                                                            swdVar.peer = w1.n1(dc7.E0(dc7Var9.k));
                                                                            swdVar.id = dc7Var9.T0();
                                                                            w1.getConnectionsManager().sendRequestTyped(swdVar, new lr0(r3));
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
                                                        i41 = r3;
                                                        while (i41 < size3) {
                                                        }
                                                    } else {
                                                        long j11 = e;
                                                        int i47 = 0;
                                                        int i48 = 1;
                                                        while (i48 >= 0) {
                                                            ArrayList arrayList17 = new ArrayList();
                                                            int i49 = i47;
                                                            while (true) {
                                                                sparseArrayArr2 = sparseArrayArr;
                                                                if (i49 >= sparseArrayArr2[i48].size()) {
                                                                    break;
                                                                }
                                                                arrayList17.add(Integer.valueOf(sparseArrayArr2[i48].keyAt(i49)));
                                                                i49++;
                                                            }
                                                            if (encryptedChat2 != null) {
                                                                arrayList6 = new ArrayList();
                                                                int i50 = i47;
                                                                while (i50 < sparseArrayArr2[i48].size()) {
                                                                    dc7 dc7Var10 = (dc7) sparseArrayArr2[i48].valueAt(i50);
                                                                    int i51 = i47;
                                                                    long j12 = dc7Var10.k.random_id;
                                                                    if (j12 != 0 && dc7Var10.D != 10) {
                                                                        arrayList6.add(Long.valueOf(j12));
                                                                    }
                                                                    i50++;
                                                                    i47 = i51;
                                                                }
                                                            } else {
                                                                arrayList6 = null;
                                                            }
                                                            int i52 = i47;
                                                            mk7.w1(i42).X(arrayList17, arrayList6, encryptedChat2, (i48 != 1 || j9 == 0) ? j11 : j9, i43, zArr2[i52], i44);
                                                            sparseArrayArr2[i48].clear();
                                                            i48--;
                                                            i47 = i52;
                                                        }
                                                    }
                                                    runnable.run();
                                                }
                                            };
                                            if (z12) {
                                                zeVar2 = zeVar5;
                                                str2 = null;
                                                if (i35 == i37) {
                                                    zeVar2.V = fj6.M0(2131751419, null);
                                                } else {
                                                    Object[] objArr = new Object[i37];
                                                    objArr[0] = fj6.G(i35, "messages", new Object[0]);
                                                    zeVar2.V = fj6.a0(null, null, 2131751442, objArr);
                                                }
                                            } else if (i35 == i37) {
                                                str2 = null;
                                                zeVar2 = zeVar5;
                                                zeVar2.V = fj6.M0(2131743251, null);
                                            } else {
                                                zeVar2 = zeVar5;
                                                str2 = null;
                                                Object[] objArr2 = new Object[i37];
                                                objArr2[0] = fj6.G(i35, "messages", new Object[0]);
                                                zeVar2.V = fj6.a0(null, null, 2131743252, objArr2);
                                            }
                                            if (z12) {
                                                if (bxbVar == null || !z9) {
                                                    if (!z10 || z8 || i34 == i35) {
                                                        if (bxbVar == null || !bxbVar.megagroup || z15) {
                                                            if (i35 == i37) {
                                                                zeVar2.X = fj6.M0(2131754046, null);
                                                            } else {
                                                                zeVar2.X = fj6.M0(2131754054, null);
                                                            }
                                                        } else if (i35 == i37) {
                                                            zeVar2.X = fj6.M0((dc7Var == null || !dc7.q3(dc7Var.k)) ? 2131754045 : 2131754046, null);
                                                        } else {
                                                            zeVar2.X = fj6.M0(2131754053, null);
                                                        }
                                                    } else if (bxbVar != null) {
                                                        Object[] objArr3 = new Object[i37];
                                                        objArr3[0] = fj6.G(i34, "messages", new Object[0]);
                                                        zeVar2.X = fj6.a0("DeleteMessagesTextGroup", null, 2131751444, objArr3);
                                                    } else {
                                                        String G = fj6.G(i34, "messages", new Object[0]);
                                                        String k = faf.k(k2dVar, i37);
                                                        Object[] objArr4 = new Object[2];
                                                        objArr4[0] = G;
                                                        objArr4[i37] = k;
                                                        zeVar2.X = nm.X2(fj6.a0("DeleteMessagesText", null, 2131751445, objArr4));
                                                    }
                                                } else if (z10 && i34 != i35) {
                                                    Object[] objArr5 = new Object[i37];
                                                    objArr5[0] = fj6.G(i34, "messages", new Object[0]);
                                                    zeVar2.X = fj6.a0(null, null, 2131751443, objArr5);
                                                } else if (i35 == i37) {
                                                    zeVar2.X = fj6.M0(2131754046, null);
                                                } else {
                                                    zeVar2.X = fj6.M0(2131754054, null);
                                                }
                                            } else if (i35 == i37) {
                                                zeVar2.X = fj6.M0(2131754016, str2);
                                            } else {
                                                zeVar2.X = fj6.M0(2131754017, str2);
                                            }
                                            if (dc7Var == null) {
                                                z13 = (!dc7Var.I3() || dc7.z3(dc7Var.k)) ? false : i37;
                                                if (z13) {
                                                    long j5 = ((TLRPC.TL_messageMediaGiveaway) dc7Var.k.media).until_date * 1000;
                                                    str3 = fj6.D0().t0().format(new Date(j5));
                                                    z13 = System.currentTimeMillis() < j5 ? i37 : false;
                                                }
                                                str3 = null;
                                            } else if (i35 == i37) {
                                                boolean z23 = false;
                                                str3 = null;
                                                for (int i38 = i37; i38 >= 0; i38--) {
                                                    for (int i39 = 0; i39 < sparseArrayArr[i38].size(); i39++) {
                                                        dc7 dc7Var7 = (dc7) sparseArrayArr[i38].valueAt(i39);
                                                        boolean z24 = (!dc7Var7.I3() || dc7.z3(dc7Var7.k)) ? false : i37;
                                                        if (z24) {
                                                            long j6 = ((TLRPC.TL_messageMediaGiveaway) dc7Var7.k.media).until_date * 1000;
                                                            str3 = fj6.D0().t0().format(new Date(j6));
                                                            z23 = System.currentTimeMillis() < j6 ? i37 : false;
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
                                                    int g = (int) mk7.w1(i36).r4.h.g(timeUnit);
                                                    zeVar2.V = fj6.M0(2131743749, null);
                                                    Object[] objArr6 = new Object[i37];
                                                    objArr6[0] = Integer.valueOf(g);
                                                    zeVar2.X = nm.X2(fj6.a0(null, null, 2131743748, objArr6));
                                                    alertDialog$Builder4.j(fj6.M0(2131743751, null), reVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                } else if (!z13 || z12) {
                                                    alertDialog$Builder4.j(fj6.M0(z12 ? 2131745852 : 2131751521, null), reVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                } else {
                                                    zeVar2.V = fj6.M0(2131753434, null);
                                                    Object[] objArr7 = new Object[i37];
                                                    objArr7[0] = str3;
                                                    zeVar2.X = nm.X2(fj6.a0(null, null, 2131753435, objArr7));
                                                    alertDialog$Builder4.h(fj6.M0(2131751521, null), reVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                }
                                            } else {
                                                int g2 = (int) mk7.w1(i36).r4.h.g(timeUnit);
                                                r8 = 0;
                                                zeVar2.V = fj6.M0(2131743752, null);
                                                Object[] objArr8 = new Object[i37];
                                                objArr8[0] = Integer.valueOf(g2);
                                                zeVar2.X = nm.X2(fj6.a0(null, null, 2131743750, objArr8));
                                                AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                                alertDialog$Builder5.j(fj6.M0(2131743751, null), reVar);
                                                alertDialog$Builder = alertDialog$Builder5;
                                            }
                                            alertDialog$Builder.g(fj6.M0(2131752532, r8), r8);
                                            zeVar2.R = new DialogInterface.OnDismissListener() { // from class: jf
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b32 = i37;
                                                    hn1 hn1Var22 = hn1Var;
                                                    switch (b32) {
                                                        case 0:
                                                            hn1Var22.run();
                                                            break;
                                                        case 1:
                                                            if (hn1Var22 != null) {
                                                                hn1Var22.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (hn1Var22 != null) {
                                                                hn1Var22.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            eVar.showDialog(zeVar2);
                                            textView = (TextView) zeVar2.d(-1);
                                            if (textView != null) {
                                                ane.X(textView, yle.k7, r8);
                                            }
                                            textView2 = (TextView) zeVar2.d(-3);
                                            if (textView2 == null) {
                                                zeVar2.x0.setPadding(nm.M(12.0f), nm.M(0.0f), nm.M(8.0f), nm.M(12.0f));
                                                ((ViewGroup.MarginLayoutParams) zeVar2.x0.getLayoutParams()).topMargin = nm.M(-8.0f);
                                                ane.X(textView2, yle.k7, null);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        z7 = z20;
                                    }
                                    z8 = false;
                                    if (bxbVar != null) {
                                    }
                                    i5 = i17;
                                    if (z15) {
                                    }
                                    b = 1;
                                    zeVar = zeVar3;
                                    i6 = 0;
                                    z9 = false;
                                    z10 = false;
                                    ze zeVar52 = zeVar;
                                    int i342 = i6;
                                    final long j42 = j2;
                                    int i352 = size;
                                    boolean z222 = z2;
                                    final int i362 = i5;
                                    final byte i372 = b;
                                    z12 = z;
                                    re reVar2 = new re() { // from class: lf
                                        /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                        /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                        /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                        /* JADX WARN: Type inference failed for: r3v13 */
                                        /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                        /* JADX WARN: Type inference failed for: r3v15 */
                                        @Override // re
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final void u(ze zeVar6, int i382) {
                                            SparseArray[] sparseArrayArr2;
                                            ArrayList arrayList6;
                                            int i392;
                                            long j52;
                                            char c;
                                            ArrayList arrayList7;
                                            ?? r3;
                                            ArrayList arrayList8;
                                            long j62;
                                            int i40;
                                            int size3;
                                            int i41;
                                            long j7;
                                            ukc ukcVar;
                                            long j8;
                                            boolean z232 = z12;
                                            int i42 = i362;
                                            long e = z232 ? t9f.h(i42).e() : j42;
                                            dc7 dc7Var72 = dc7Var;
                                            TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                            long j9 = j;
                                            int i43 = i;
                                            boolean[] zArr2 = zArr;
                                            int i44 = i2;
                                            ArrayList arrayList9 = null;
                                            if (dc7Var72 != null) {
                                                ArrayList arrayList10 = new ArrayList();
                                                ArrayList arrayList11 = new ArrayList();
                                                xb7 xb7Var2 = xb7Var;
                                                if (xb7Var2 != null) {
                                                    ArrayList arrayList12 = xb7Var2.d;
                                                    c = 0;
                                                    int i45 = 0;
                                                    while (i45 < arrayList12.size()) {
                                                        dc7 dc7Var8 = (dc7) arrayList12.get(i45);
                                                        int i46 = i42;
                                                        if (dc7.q3(dc7Var8.k)) {
                                                            arrayList10.add(dc7Var8);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(dc7Var8.j1()));
                                                            if (encryptedChat2 != null) {
                                                                j8 = e;
                                                                if (dc7Var8.k.random_id != 0 && dc7Var8.D != 10) {
                                                                    if (arrayList9 == null) {
                                                                        arrayList9 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList13 = arrayList9;
                                                                    arrayList13.add(Long.valueOf(dc7Var8.k.random_id));
                                                                    arrayList9 = arrayList13;
                                                                }
                                                                i45++;
                                                                e = j8;
                                                                i42 = i46;
                                                            }
                                                        }
                                                        j8 = e;
                                                        i45++;
                                                        e = j8;
                                                        i42 = i46;
                                                    }
                                                    i392 = i42;
                                                    j52 = e;
                                                } else {
                                                    i392 = i42;
                                                    j52 = e;
                                                    c = 0;
                                                    if (dc7.q3(dc7Var72.k)) {
                                                        arrayList10.add(dc7Var72);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(dc7Var72.j1()));
                                                        if (encryptedChat2 != null && dc7Var72.k.random_id != 0 && dc7Var72.D != 10) {
                                                            ArrayList arrayList14 = new ArrayList();
                                                            arrayList14.add(Long.valueOf(dc7Var72.k.random_id));
                                                            arrayList7 = arrayList14;
                                                            long j10 = (j9 == 0 && (ukcVar = dc7Var72.k.peer_id) != null && ukcVar.chat_id == (-j9)) ? j9 : j52;
                                                            if (arrayList11.isEmpty()) {
                                                                r3 = c;
                                                                arrayList8 = arrayList10;
                                                                j62 = j10;
                                                                i40 = 1;
                                                                mk7.w1(i392).X(arrayList11, arrayList7, encryptedChat2, j62, i43, zArr2[c], i44);
                                                            } else {
                                                                r3 = c;
                                                                arrayList8 = arrayList10;
                                                                j62 = j10;
                                                                i40 = 1;
                                                            }
                                                            size3 = arrayList8.size();
                                                            i41 = r3;
                                                            while (i41 < size3) {
                                                                Object obj = arrayList8.get(i41);
                                                                i41++;
                                                                dc7 dc7Var9 = (dc7) obj;
                                                                mk7 w1 = mk7.w1(i392);
                                                                ArrayList arrayList15 = new ArrayList();
                                                                arrayList15.add(Integer.valueOf(dc7Var9.j1()));
                                                                if (j62 == 0 || !gj3.y(j62)) {
                                                                    j7 = 0;
                                                                } else {
                                                                    bxb O0 = w1.O0(Long.valueOf(-j62));
                                                                    j7 = qe2.T(O0) ? O0.id : 0L;
                                                                }
                                                                w1.w3(arrayList15, j62);
                                                                cn7 messagesStorage = w1.getMessagesStorage();
                                                                int T0 = dc7Var9.T0();
                                                                messagesStorage.getClass();
                                                                sp6 sp6Var = new sp6(i40);
                                                                ArrayList arrayList16 = new ArrayList(i40);
                                                                arrayList16.add(Integer.valueOf(T0));
                                                                sp6Var.k(j62, arrayList16);
                                                                messagesStorage.L(new lh7((Object) messagesStorage, (Object) sp6Var, (boolean) r3, (byte) 2));
                                                                w1.getMessagesStorage().U0(j62, arrayList15, true, true, dc7.r5(dc7Var9.k) ? 9 : r3, i43);
                                                                w1.getMessagesStorage().Y1(j62, j7, arrayList15, null);
                                                                ex7 notificationCenter = w1.getNotificationCenter();
                                                                Long valueOf = Long.valueOf(j7);
                                                                Integer valueOf2 = Integer.valueOf((int) r3);
                                                                Object[] objArr9 = new Object[6];
                                                                objArr9[r3] = arrayList15;
                                                                objArr9[i40] = valueOf;
                                                                Boolean bool = Boolean.FALSE;
                                                                objArr9[2] = bool;
                                                                objArr9[3] = bool;
                                                                objArr9[4] = bool;
                                                                objArr9[5] = valueOf2;
                                                                notificationCenter.k(ex7.v, objArr9);
                                                                if (!dc7.r5(dc7Var9.k) || dc7Var9.p5()) {
                                                                    rwd rwdVar = new rwd();
                                                                    rwdVar.peer = w1.n1(dc7.E0(dc7Var9.k));
                                                                    TLRPC.Message message6 = dc7Var9.k;
                                                                    rwdVar.receiver_id = w1.s1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                    rwdVar.id = dc7Var9.T0();
                                                                    w1.getConnectionsManager().sendRequestTyped(rwdVar, new lr0(r3));
                                                                } else {
                                                                    swd swdVar = new swd();
                                                                    swdVar.peer = w1.n1(dc7.E0(dc7Var9.k));
                                                                    swdVar.id = dc7Var9.T0();
                                                                    w1.getConnectionsManager().sendRequestTyped(swdVar, new lr0(r3));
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
                                                i41 = r3;
                                                while (i41 < size3) {
                                                }
                                            } else {
                                                long j11 = e;
                                                int i47 = 0;
                                                int i48 = 1;
                                                while (i48 >= 0) {
                                                    ArrayList arrayList17 = new ArrayList();
                                                    int i49 = i47;
                                                    while (true) {
                                                        sparseArrayArr2 = sparseArrayArr;
                                                        if (i49 >= sparseArrayArr2[i48].size()) {
                                                            break;
                                                        }
                                                        arrayList17.add(Integer.valueOf(sparseArrayArr2[i48].keyAt(i49)));
                                                        i49++;
                                                    }
                                                    if (encryptedChat2 != null) {
                                                        arrayList6 = new ArrayList();
                                                        int i50 = i47;
                                                        while (i50 < sparseArrayArr2[i48].size()) {
                                                            dc7 dc7Var10 = (dc7) sparseArrayArr2[i48].valueAt(i50);
                                                            int i51 = i47;
                                                            long j12 = dc7Var10.k.random_id;
                                                            if (j12 != 0 && dc7Var10.D != 10) {
                                                                arrayList6.add(Long.valueOf(j12));
                                                            }
                                                            i50++;
                                                            i47 = i51;
                                                        }
                                                    } else {
                                                        arrayList6 = null;
                                                    }
                                                    int i52 = i47;
                                                    mk7.w1(i42).X(arrayList17, arrayList6, encryptedChat2, (i48 != 1 || j9 == 0) ? j11 : j9, i43, zArr2[i52], i44);
                                                    sparseArrayArr2[i48].clear();
                                                    i48--;
                                                    i47 = i52;
                                                }
                                            }
                                            runnable.run();
                                        }
                                    };
                                    if (z12) {
                                    }
                                    if (z12) {
                                    }
                                    if (dc7Var == null) {
                                    }
                                    TimeUnit timeUnit2 = TimeUnit.HOURS;
                                    if (z6) {
                                    }
                                    alertDialog$Builder.g(fj6.M0(2131752532, r8), r8);
                                    zeVar2.R = new DialogInterface.OnDismissListener() { // from class: jf
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            byte b32 = i372;
                                            hn1 hn1Var22 = hn1Var;
                                            switch (b32) {
                                                case 0:
                                                    hn1Var22.run();
                                                    break;
                                                case 1:
                                                    if (hn1Var22 != null) {
                                                        hn1Var22.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (hn1Var22 != null) {
                                                        hn1Var22.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    eVar.showDialog(zeVar2);
                                    textView = (TextView) zeVar2.d(-1);
                                    if (textView != null) {
                                    }
                                    textView2 = (TextView) zeVar2.d(-3);
                                    if (textView2 == null) {
                                    }
                                }

                                public static ze z(LaunchActivity launchActivity) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                    String M0 = fj6.M0(2131748323, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = fj6.M0(2131748324, null);
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(fj6.M0(2131748326, null), new gf(launchActivity, (byte) 1));
                                    return zeVar;
                                }
                            }
