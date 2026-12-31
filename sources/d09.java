// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d09 extends e implements ss7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public FrameLayout a;
    public int a0;
    public rb9 b;
    public int b0;
    public b09 c;
    public int c0;
    public AnimatorSet d;
    public int d0;
    public final wue e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final long h;
    public final boolean n;
    public boolean r;
    public c09 s;
    public o82 w;
    public int x;
    public int y;

    public d09(Bundle bundle, wue wueVar) {
        super(bundle);
        this.e = wueVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.b7));
        hashSet.add(Integer.valueOf(ave.a7));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String r = vu7.r(j, j2, false);
        byte b = 3;
        this.simpleActionBar.setActionBarMenuOnItemClick(new aa2(this, r, b));
        wue wueVar = this.e;
        o82 o82Var = new o82(context, null, false, wueVar);
        this.w = o82Var;
        o82Var.setOccupyStatusBar(!pm.S1());
        if (j >= 0) {
            s8d b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                this.w.setUserAvatar(b2);
                this.simpleActionBar.setTitle(uv2.m(0, b2.first_name, b2.last_name));
            }
        } else if (j2 != 0) {
            fyb g = getMessagesController().m4.g(-j, j2);
            xq4.p(this.w.getAvatarImageView(), g, false, true, wueVar);
            this.simpleActionBar.setTitle(g.title);
        } else {
            iqb O0 = getMessagesController().O0(Long.valueOf(-j));
            this.w.setChatAvatar(O0);
            this.simpleActionBar.setTitle(O0.title);
        }
        poa poaVar = this.simpleActionBar;
        if (this.n) {
            poaVar.setSubtitle(rf6.M0(2131747427, null));
            this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        } else {
            poaVar.setSubtitle(rf6.M0(2131751607, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        rb9 rb9Var2 = this.b;
        b09 b09Var = new b09(this, context);
        this.c = b09Var;
        rb9Var2.setAdapter(b09Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new nt((byte) 14));
        this.b.setOnItemClickListener(new ws((ss7) this, context, (Object) r, b));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wue getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ra2 ra2Var = new ra2(this, (byte) 7);
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vhf.class}, new String[]{"statusColor"}, (Drawable[]) null, ra2Var, ave.s6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vhf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ra2Var, ave.h6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        Ringtone ringtone;
        if (i2 != -1 || intent == null) {
            return;
        }
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
        String str = null;
        if (uri != null && (ringtone = RingtoneManager.getRingtone(a.b, uri)) != null) {
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? rf6.M0(2131751522, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? rf6.M0(2131744772, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
        String r = vu7.r(this.f, this.h, false);
        if (i == 12) {
            if (str != null) {
                edit.putString("sound_" + r, str);
                edit.putString("sound_path_" + r, uri.toString());
            } else {
                edit.putString("sound_" + r, "NoSound");
                edit.putString("sound_path_" + r, "NoSound");
            }
            getNotificationsController().f(this.f, this.h);
        } else if (i == 13) {
            if (str != null) {
                edit.putString("ringtone_" + r, str);
                edit.putString("ringtone_path_" + r, uri.toString());
            } else {
                edit.putString("ringtone_" + r, "NoSound");
                edit.putString("ringtone_path_" + r, "NoSound");
            }
        }
        edit.apply();
        b09 b09Var = this.c;
        if (b09Var != null) {
            b09Var.g(i == 13 ? this.V : this.K);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010e  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        int i;
        boolean z;
        long j = this.f;
        if (nth.D(j)) {
            ArrayList arrayList = getMediaDataController().m1;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                bnc bncVar = ((v1d) arrayList.get(i2)).peer;
                if ((bncVar instanceof wnc) && bncVar.user_id == j) {
                    this.e0 = i2 < 5;
                } else {
                    i2++;
                }
            }
        }
        this.d0 = 0;
        boolean z2 = this.n;
        if (z2) {
            this.y = 0;
            this.d0 = 2;
            this.H = 1;
            i = 2;
        } else {
            this.y = -1;
            this.H = -1;
            i = 0;
        }
        int i3 = i + 1;
        this.d0 = i3;
        this.x = i;
        long j2 = this.h;
        if (z2 || j2 != 0) {
            this.d0 = i + 2;
            this.I = i3;
        } else {
            this.I = -1;
        }
        this.T = -1;
        if (nth.B(j)) {
            this.J = -1;
        } else {
            int i4 = this.d0;
            this.d0 = i4 + 1;
            this.J = i4;
            if (nth.D(j)) {
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.T = i5;
            }
        }
        int i6 = this.d0;
        this.K = i6;
        this.d0 = i6 + 2;
        this.L = i6 + 1;
        if (nth.y(j)) {
            int i7 = this.d0;
            this.d0 = i7 + 1;
            this.M = i7;
        } else {
            this.M = -1;
        }
        int i8 = this.d0;
        this.N = i8;
        this.d0 = i8 + 2;
        this.O = i8 + 1;
        if (nth.y(j)) {
            iqb O0 = gg7.w1(this.currentAccount).O0(Long.valueOf(-j));
            if (gd2.T(O0) && !O0.megagroup) {
                z = true;
                if (!nth.B(j) || z) {
                    this.P = -1;
                    this.Q = -1;
                    this.R = -1;
                    this.S = -1;
                } else {
                    int i9 = this.d0;
                    this.P = i9;
                    this.Q = i9 + 1;
                    this.R = i9 + 2;
                    this.d0 = i9 + 4;
                    this.S = i9 + 3;
                }
                if (nth.D(j)) {
                    this.U = -1;
                    this.W = -1;
                    this.V = -1;
                    this.X = -1;
                } else {
                    int i10 = this.d0;
                    this.U = i10;
                    this.W = i10 + 1;
                    this.V = i10 + 2;
                    this.d0 = i10 + 4;
                    this.X = i10 + 3;
                }
                int i11 = this.d0;
                this.Y = i11;
                this.Z = i11 + 1;
                int i12 = i11 + 3;
                this.d0 = i12;
                this.a0 = i11 + 2;
                if (z2) {
                    this.b0 = i12;
                    this.d0 = i11 + 5;
                    this.c0 = i11 + 4;
                } else {
                    this.b0 = -1;
                    this.c0 = -1;
                }
                boolean A = vu7.o(this.currentAccount).A(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = gg7.w1(this.currentAccount).c4;
                    String r = vu7.r(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + r);
                    int i13 = zo6.i("notify2_", r, sharedPreferences, 0);
                    if (i13 == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = vu7.o(this.currentAccount).A(this.f, null, false, false);
                        }
                    } else if (i13 == 1) {
                        this.r = true;
                    } else if (i13 == 2) {
                        this.r = false;
                    } else {
                        this.r = false;
                    }
                } else {
                    this.r = !A;
                }
                ws7.f(this.currentAccount).b(this, ws7.h0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (nth.B(j)) {
        }
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        if (nth.D(j)) {
        }
        int i112 = this.d0;
        this.Y = i112;
        this.Z = i112 + 1;
        int i122 = i112 + 3;
        this.d0 = i122;
        this.a0 = i112 + 2;
        if (z2) {
        }
        boolean A2 = vu7.o(this.currentAccount).A(this.f, null, false, false);
        if (z2) {
        }
        ws7.f(this.currentAccount).b(this, ws7.h0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.f0) {
            String r = vu7.r(this.f, this.h, false);
            gg7.w1(this.currentAccount).c4.edit().putBoolean("custom_" + r, true).apply();
        }
        ws7.f(this.currentAccount).n(this, ws7.h0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        pm.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - pm.M(42.0f)) / 2) + this.mSystemInsets.b, pm.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        pm.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, g2i.e(42, 42, 53));
        }
        pm.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - pm.M(42.0f)) / 2) + this.mSystemInsets.b, pm.M(6.0f), 0);
    }

    public final void t0(String str) {
        this.f0 = true;
        gg7.w1(this.currentAccount).c4.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        c09 c09Var = this.s;
        if (c09Var != null) {
            c09Var.k();
        }
    }

    public final void u0(int i, int i2, String str) {
        gg7.w1(this.currentAccount).c4.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        b09 b09Var = this.c;
        if (b09Var != null) {
            b09Var.g(this.M);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v0(Context context, String str, View view, int i) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        byte b;
        if (view.isEnabled()) {
            int i2 = this.b0;
            wue wueVar = this.e;
            int i3 = 0;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                String M0 = rf6.M0(2131745630, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131745631, null);
                alertDialog$Builder.j(rf6.M0(2131745646, null), new zz8(this, str));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                    return;
                }
                return;
            }
            if (i == this.K) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new ov7(bundle, wueVar));
                return;
            }
            final byte b2 = 1;
            if (i == this.V) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = gg7.w1(this.currentAccount).c4;
                    Uri uri = Settings.System.DEFAULT_NOTIFICATION_URI;
                    String path = uri != null ? uri.getPath() : null;
                    String string = sharedPreferences.getString("ringtone_path_" + str, path);
                    if (string != null && !string.equals("NoSound")) {
                        parcelable = string.equals(path) ? uri : Uri.parse(string);
                    }
                    intent.putExtra("android.intent.extra.ringtone.EXISTING_URI", parcelable);
                    startActivityForResult(intent, 13);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            }
            if (i == this.L) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: a09
                    public final /* synthetic */ d09 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = objArr;
                        d09 d09Var = this.b;
                        switch (b3) {
                            case 0:
                                b09 b09Var = d09Var.c;
                                if (b09Var != null) {
                                    b09Var.g(d09Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                b09 b09Var2 = d09Var.c;
                                if (b09Var2 != null) {
                                    b09Var2.g(d09Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                b09 b09Var3 = d09Var.c;
                                if (b09Var3 != null) {
                                    b09Var3.g(d09Var.N);
                                    break;
                                }
                                break;
                            default:
                                b09 b09Var4 = d09Var.c;
                                if (b09Var4 != null) {
                                    b09Var4.g(d09Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = sk.a;
                long j = this.f;
                showDialog(sk.V(parentActivity, j, this.h, j != 0 ? zo6.n(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b3 = 3;
            if (i == this.I) {
                vre vreVar = (vre) view;
                boolean z = !vreVar.e.h;
                this.r = z;
                vreVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                while (true) {
                    b = 4;
                    if (i3 >= childCount) {
                        break;
                    }
                    bb9 bb9Var = (bb9) this.b.W(this.b.getChildAt(i3));
                    int i4 = bb9Var.f;
                    View view2 = bb9Var.a;
                    int b4 = bb9Var.b();
                    if (b4 != this.I && b4 != this.b0) {
                        if (i4 == 0) {
                            ((xi5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((pte) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((hse) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((xre) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((h79) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b4 == this.J) {
                            ((vre) view2).e(arrayList, this.r);
                        }
                    }
                    i3++;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                AnimatorSet animatorSet = this.d;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.d = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.d.addListener(new bt8(this, b));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.J) {
                vre vreVar2 = (vre) view;
                Switch r3 = vreVar2.e;
                gg7.w1(this.currentAccount).c4.edit().putBoolean(c50.i("content_preview_", str), !r3.h).apply();
                vreVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.W) {
                showDialog(sk.V(getParentActivity(), this.f, this.h, c50.i("calls_vibrate_", str), new Runnable(this) { // from class: a09
                    public final /* synthetic */ d09 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b2;
                        d09 d09Var = this.b;
                        switch (b32) {
                            case 0:
                                b09 b09Var = d09Var.c;
                                if (b09Var != null) {
                                    b09Var.g(d09Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                b09 b09Var2 = d09Var.c;
                                if (b09Var2 != null) {
                                    b09Var2.g(d09Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                b09 b09Var3 = d09Var.c;
                                if (b09Var3 != null) {
                                    b09Var3.g(d09Var.N);
                                    break;
                                }
                                break;
                            default:
                                b09 b09Var4 = d09Var.c;
                                if (b09Var4 != null) {
                                    b09Var4.g(d09Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.N) {
                showDialog(sk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: a09
                    public final /* synthetic */ d09 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = r2;
                        d09 d09Var = this.b;
                        switch (b32) {
                            case 0:
                                b09 b09Var = d09Var.c;
                                if (b09Var != null) {
                                    b09Var.g(d09Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                b09 b09Var2 = d09Var.c;
                                if (b09Var2 != null) {
                                    b09Var2.g(d09Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                b09 b09Var3 = d09Var.c;
                                if (b09Var3 != null) {
                                    b09Var3.g(d09Var.N);
                                    break;
                                }
                                break;
                            default:
                                b09 b09Var4 = d09Var.c;
                                if (b09Var4 != null) {
                                    b09Var4.g(d09Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i != this.M) {
                if (i == this.Z) {
                    if (getParentActivity() != null) {
                        showDialog(sk.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: a09
                            public final /* synthetic */ d09 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                d09 d09Var = this.b;
                                switch (b32) {
                                    case 0:
                                        b09 b09Var = d09Var.c;
                                        if (b09Var != null) {
                                            b09Var.g(d09Var.L);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        b09 b09Var2 = d09Var.c;
                                        if (b09Var2 != null) {
                                            b09Var2.g(d09Var.W);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        b09 b09Var3 = d09Var.c;
                                        if (b09Var3 != null) {
                                            b09Var3.g(d09Var.N);
                                            break;
                                        }
                                        break;
                                    default:
                                        b09 b09Var4 = d09Var.c;
                                        if (b09Var4 != null) {
                                            b09Var4.g(d09Var.Z);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, this.e));
                        return;
                    }
                    return;
                }
                if (i == this.Q) {
                    gg7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 1).apply();
                    ((h79) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((h79) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.R) {
                    gg7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 2).apply();
                    ((h79) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((h79) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.T) {
                    vre vreVar3 = (vre) view;
                    boolean z2 = vreVar3.e.h;
                    boolean z3 = !z2;
                    vreVar3.setChecked(z3);
                    SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
                    if (!this.e0 || z2) {
                        edit.putBoolean("stories_" + str, z3);
                    } else {
                        edit.remove("stories_" + str);
                    }
                    edit.apply();
                    getNotificationsController().g0(this.f, this.h, true);
                    return;
                }
                return;
            }
            if (getParentActivity() != null) {
                SharedPreferences sharedPreferences2 = gg7.w1(this.currentAccount).c4;
                int i5 = zo6.i("smart_max_count_", str, sharedPreferences2, 2);
                int i6 = zo6.i("smart_delay_", str, sharedPreferences2, ws7.J2);
                r9 = i5 != 0 ? i5 : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                zz8 zz8Var = new zz8(this, str);
                Pattern pattern2 = sk.a;
                if (parentActivity2 != null) {
                    int i7 = ave.d5;
                    if (wueVar != null) {
                        v0 = wueVar.f(i7);
                        v02 = wueVar.f(ave.b5);
                        wueVar.f(ave.sj);
                        wueVar.f(ave.wj);
                        wueVar.f(ave.y8);
                        wueVar.f(ave.A8);
                        wueVar.f(ave.c6);
                        v03 = wueVar.f(ave.Bi);
                        v04 = wueVar.f(ave.xi);
                        v05 = wueVar.f(ave.zi);
                    } else {
                        v0 = ave.v0(null, i7, false);
                        v02 = ave.v0(null, ave.b5, false);
                        ave.v0(null, ave.sj, false);
                        ave.v0(null, ave.wj, false);
                        ave.v0(null, ave.y8, false);
                        ave.v0(null, ave.A8, false);
                        ave.v0(null, ave.c6, false);
                        v03 = ave.v0(null, ave.Bi, false);
                        v04 = ave.v0(null, ave.xi, false);
                        v05 = ave.v0(null, ave.zi, false);
                    }
                    int i8 = v04;
                    int i9 = v05;
                    jt2 jt2Var = new jt2(parentActivity2, wueVar);
                    Object obj = jt2Var.b;
                    ((sy0) obj).x0 = false;
                    fk fkVar = new fk(parentActivity2, wueVar);
                    fkVar.setMinValue(0);
                    fkVar.setMaxValue(10);
                    fkVar.setTextColor(v0);
                    fkVar.setValue(r9 - 1);
                    fkVar.setWrapSelectorWheel(false);
                    fkVar.setFormatter(new aa3((byte) 29));
                    gk gkVar = new gk(parentActivity2, wueVar);
                    gkVar.setMinValue(0);
                    gkVar.setMaxValue(10);
                    gkVar.setTextColor(v0);
                    gkVar.setValue((i6 / 60) - 1);
                    gkVar.setWrapSelectorWheel(false);
                    gkVar.setFormatter(new uh((byte) 0));
                    vv7 vv7Var = new vv7(parentActivity2, wueVar);
                    vv7Var.setMinValue(0);
                    vv7Var.setMaxValue(0);
                    vv7Var.setTextColor(v0);
                    vv7Var.setValue(0);
                    vv7Var.setWrapSelectorWheel(false);
                    vv7Var.setFormatter(new uh((byte) 1));
                    nj njVar = new nj(parentActivity2, fkVar, gkVar, vv7Var, (byte) 5);
                    njVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    njVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(rf6.M0(2131747653, null));
                    textView2.setTextColor(v0);
                    os2.t(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new s8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    njVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    ac acVar = new ac(parentActivity2, (byte) 9);
                    linearLayout.addView(fkVar, g2i.l(0.4f, 0, ws7.s4));
                    linearLayout.addView(vv7Var, g2i.p(0, -2, 0.2f, 16));
                    linearLayout.addView(gkVar, g2i.l(0.4f, 0, ws7.s4));
                    acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(v03);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(pm.o());
                    int M = pm.M(8.0f);
                    acVar.setBackgroundDrawable(ave.h0(M, M, M, M, i8, i9, i9));
                    acVar.setText(rf6.M0(2131753820, null));
                    njVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
                    uh uhVar = new uh((byte) 19);
                    fkVar.setOnValueChangedListener(uhVar);
                    gkVar.setOnValueChangedListener(uhVar);
                    acVar.setOnClickListener(new vh((Object) fkVar, (Object) gkVar, (Object) zz8Var, (Object) jt2Var, (byte) 0));
                    sy0 sy0Var = (sy0) obj;
                    sy0Var.Q = njVar;
                    sy0Var.show();
                    sy0Var.o0(v02);
                    sy0Var.E(v02);
                }
            }
        }
    }
}
