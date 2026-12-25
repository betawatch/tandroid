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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sb9 extends e implements r28 {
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
    public un9 b;
    public int b0;
    public qb9 c;
    public int c0;
    public AnimatorSet d;
    public int d0;
    public final z6c e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final long h;
    public final boolean n;
    public boolean r;
    public rb9 s;
    public cc2 w;
    public int x;
    public int y;

    public sb9(Bundle bundle, z6c z6cVar) {
        super(bundle);
        this.e = z6cVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.b7));
        hashSet.add(Integer.valueOf(d7c.a7));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = t48.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new pb9(this, p));
        z6c z6cVar = this.e;
        cc2 cc2Var = new cc2(context, null, false, z6cVar);
        this.w = cc2Var;
        cc2Var.setOccupyStatusBar(!cn.S1());
        if (j >= 0) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                this.w.setUserAvatar(b2);
                this.simpleActionBar.setTitle(h03.m(0, b2.first_name, b2.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(-j, j2);
            nx4.p(this.w.getAvatarImageView(), g, false, true, z6cVar);
            this.simpleActionBar.setTitle(g.title);
        } else {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
            this.w.setChatAvatar(O0);
            this.simpleActionBar.setTitle(O0.title);
        }
        v3b v3bVar = this.simpleActionBar;
        if (this.n) {
            v3bVar.setSubtitle(uo6.M0(2131747460, null));
            this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        } else {
            v3bVar.setSubtitle(uo6.M0(2131751607, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        un9 un9Var2 = this.b;
        qb9 qb9Var = new qb9(this, context);
        this.c = qb9Var;
        un9Var2.setAdapter(qb9Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new au((byte) 14));
        this.b.setOnItemClickListener(new kt((r28) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final z6c getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ie2 ie2Var = new ie2(this, (byte) 7);
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
        arrayList.add(new h8c(this.b, 0, new Class[]{uuc.class}, new String[]{"statusColor"}, (Drawable[]) null, ie2Var, d7c.s6));
        arrayList.add(new h8c(this.b, 0, new Class[]{uuc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ie2Var, d7c.h6));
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
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? uo6.M0(2131751522, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? uo6.M0(2131744807, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = cq7.w1(this.currentAccount).c4.edit();
        String p = t48.p(this.f, this.h, false);
        if (i == 12) {
            if (str != null) {
                edit.putString("sound_" + p, str);
                edit.putString("sound_path_" + p, uri.toString());
            } else {
                edit.putString("sound_" + p, "NoSound");
                edit.putString("sound_path_" + p, "NoSound");
            }
            getNotificationsController().f(this.f, this.h);
        } else if (i == 13) {
            if (str != null) {
                edit.putString("ringtone_" + p, str);
                edit.putString("ringtone_path_" + p, uri.toString());
            } else {
                edit.putString("ringtone_" + p, "NoSound");
                edit.putString("ringtone_path_" + p, "NoSound");
            }
        }
        edit.apply();
        qb9 qb9Var = this.c;
        if (qb9Var != null) {
            qb9Var.g(i == 13 ? this.V : this.K);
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
        if (im3.D(j)) {
            ArrayList arrayList = getMediaDataController().m1;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                TLRPC.Peer peer = ((TLRPC.TL_topPeer) arrayList.get(i2)).peer;
                if ((peer instanceof TLRPC.TL_peerUser) && peer.user_id == j) {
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
        if (im3.B(j)) {
            this.J = -1;
        } else {
            int i4 = this.d0;
            this.d0 = i4 + 1;
            this.J = i4;
            if (im3.D(j)) {
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.T = i5;
            }
        }
        int i6 = this.d0;
        this.K = i6;
        this.d0 = i6 + 2;
        this.L = i6 + 1;
        if (im3.y(j)) {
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
        if (im3.y(j)) {
            TLRPC.Chat O0 = cq7.w1(this.currentAccount).O0(Long.valueOf(-j));
            if (fh2.T(O0) && !O0.megagroup) {
                z = true;
                if (!im3.B(j) || z) {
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
                if (im3.D(j)) {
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
                boolean x = t48.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = cq7.w1(this.currentAccount).c4;
                    String p = t48.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int g = jz6.g("notify2_", p, sharedPreferences, 0);
                    if (g == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = t48.n(this.currentAccount).x(this.f, null, false, false);
                        }
                    } else if (g == 1) {
                        this.r = true;
                    } else if (g == 2) {
                        this.r = false;
                    } else {
                        this.r = false;
                    }
                } else {
                    this.r = !x;
                }
                v28.f(this.currentAccount).b(this, v28.h0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (im3.B(j)) {
        }
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        if (im3.D(j)) {
        }
        int i112 = this.d0;
        this.Y = i112;
        this.Z = i112 + 1;
        int i122 = i112 + 3;
        this.d0 = i122;
        this.a0 = i112 + 2;
        if (z2) {
        }
        boolean x2 = t48.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        v28.f(this.currentAccount).b(this, v28.h0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.f0) {
            String p = t48.p(this.f, this.h, false);
            cq7.w1(this.currentAccount).c4.edit().putBoolean("custom_" + p, true).apply();
        }
        v28.f(this.currentAccount).n(this, v28.h0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        cn.z3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - cn.M(42.0f)) / 2) + this.mSystemInsets.b, cn.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        cn.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, eff.e(42, 42, 53));
        }
        cn.z3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - cn.M(42.0f)) / 2) + this.mSystemInsets.b, cn.M(6.0f), 0);
    }

    public final void t0(String str) {
        this.f0 = true;
        cq7.w1(this.currentAccount).c4.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        rb9 rb9Var = this.s;
        if (rb9Var != null) {
            rb9Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, int i2, String str) {
        cq7.w1(this.currentAccount).c4.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        qb9 qb9Var = this.c;
        if (qb9Var != null) {
            qb9Var.g(this.M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0(Context context, String str, View view, int i) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (view.isEnabled()) {
            int i2 = this.b0;
            z6c z6cVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
                String M0 = uo6.M0(2131745663, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131745664, null);
                alertDialog$Builder.j(uo6.M0(2131745679, null), new nb9(this, str));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, null);
                    return;
                }
                return;
            }
            if (i == this.K) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new m58(bundle, z6cVar));
                return;
            }
            final byte b = 1;
            if (i == this.V) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = cq7.w1(this.currentAccount).c4;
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
                    rk4.g(e, true);
                    return;
                }
            }
            if (i == this.L) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: ob9
                    public final /* synthetic */ sb9 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr;
                        sb9 sb9Var = this.b;
                        switch (b2) {
                            case 0:
                                qb9 qb9Var = sb9Var.c;
                                if (qb9Var != null) {
                                    qb9Var.g(sb9Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                qb9 qb9Var2 = sb9Var.c;
                                if (qb9Var2 != null) {
                                    qb9Var2.g(sb9Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                qb9 qb9Var3 = sb9Var.c;
                                if (qb9Var3 != null) {
                                    qb9Var3.g(sb9Var.N);
                                    break;
                                }
                                break;
                            default:
                                qb9 qb9Var4 = sb9Var.c;
                                if (qb9Var4 != null) {
                                    qb9Var4.g(sb9Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = el.a;
                long j = this.f;
                showDialog(el.V(parentActivity, j, this.h, j != 0 ? jz6.m(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b2 = 3;
            if (i == this.I) {
                a4c a4cVar = (a4c) view;
                boolean z = !a4cVar.e.h;
                this.r = z;
                a4cVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    en9 en9Var = (en9) this.b.W(this.b.getChildAt(i3));
                    int i4 = en9Var.f;
                    View view2 = en9Var.a;
                    int b3 = en9Var.b();
                    if (b3 != this.I && b3 != this.b0) {
                        if (i4 == 0) {
                            ((tr5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((u5c) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((m4c) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((c4c) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((cj9) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b3 == this.J) {
                            ((a4c) view2).e(arrayList, this.r);
                        }
                    }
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
                this.d.addListener(new k49(this, b2));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.J) {
                a4c a4cVar2 = (a4c) view;
                Switch r3 = a4cVar2.e;
                cq7.w1(this.currentAccount).c4.edit().putBoolean(y50.i("content_preview_", str), !r3.h).apply();
                a4cVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.W) {
                showDialog(el.V(getParentActivity(), this.f, this.h, y50.i("calls_vibrate_", str), new Runnable(this) { // from class: ob9
                    public final /* synthetic */ sb9 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b;
                        sb9 sb9Var = this.b;
                        switch (b22) {
                            case 0:
                                qb9 qb9Var = sb9Var.c;
                                if (qb9Var != null) {
                                    qb9Var.g(sb9Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                qb9 qb9Var2 = sb9Var.c;
                                if (qb9Var2 != null) {
                                    qb9Var2.g(sb9Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                qb9 qb9Var3 = sb9Var.c;
                                if (qb9Var3 != null) {
                                    qb9Var3.g(sb9Var.N);
                                    break;
                                }
                                break;
                            default:
                                qb9 qb9Var4 = sb9Var.c;
                                if (qb9Var4 != null) {
                                    qb9Var4.g(sb9Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.N) {
                showDialog(el.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: ob9
                    public final /* synthetic */ sb9 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = r2;
                        sb9 sb9Var = this.b;
                        switch (b22) {
                            case 0:
                                qb9 qb9Var = sb9Var.c;
                                if (qb9Var != null) {
                                    qb9Var.g(sb9Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                qb9 qb9Var2 = sb9Var.c;
                                if (qb9Var2 != null) {
                                    qb9Var2.g(sb9Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                qb9 qb9Var3 = sb9Var.c;
                                if (qb9Var3 != null) {
                                    qb9Var3.g(sb9Var.N);
                                    break;
                                }
                                break;
                            default:
                                qb9 qb9Var4 = sb9Var.c;
                                if (qb9Var4 != null) {
                                    qb9Var4.g(sb9Var.Z);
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
                        showDialog(el.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: ob9
                            public final /* synthetic */ sb9 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                sb9 sb9Var = this.b;
                                switch (b22) {
                                    case 0:
                                        qb9 qb9Var = sb9Var.c;
                                        if (qb9Var != null) {
                                            qb9Var.g(sb9Var.L);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        qb9 qb9Var2 = sb9Var.c;
                                        if (qb9Var2 != null) {
                                            qb9Var2.g(sb9Var.W);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        qb9 qb9Var3 = sb9Var.c;
                                        if (qb9Var3 != null) {
                                            qb9Var3.g(sb9Var.N);
                                            break;
                                        }
                                        break;
                                    default:
                                        qb9 qb9Var4 = sb9Var.c;
                                        if (qb9Var4 != null) {
                                            qb9Var4.g(sb9Var.Z);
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
                    cq7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 1).apply();
                    ((cj9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((cj9) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.R) {
                    cq7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 2).apply();
                    ((cj9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((cj9) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.T) {
                    a4c a4cVar3 = (a4c) view;
                    boolean z2 = a4cVar3.e.h;
                    boolean z3 = !z2;
                    a4cVar3.setChecked(z3);
                    SharedPreferences.Editor edit = cq7.w1(this.currentAccount).c4.edit();
                    if (!this.e0 || z2) {
                        edit.putBoolean("stories_" + str, z3);
                    } else {
                        edit.remove("stories_" + str);
                    }
                    edit.apply();
                    getNotificationsController().c0(this.f, this.h, true);
                    return;
                }
                return;
            }
            if (getParentActivity() != null) {
                SharedPreferences sharedPreferences2 = cq7.w1(this.currentAccount).c4;
                int g = jz6.g("smart_max_count_", str, sharedPreferences2, 2);
                int g2 = jz6.g("smart_delay_", str, sharedPreferences2, v28.J2);
                r9 = g != 0 ? g : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                nb9 nb9Var = new nb9(this, str);
                Pattern pattern2 = el.a;
                if (parentActivity2 != null) {
                    int i5 = d7c.d5;
                    if (z6cVar != null) {
                        v0 = z6cVar.f(i5);
                        v02 = z6cVar.f(d7c.b5);
                        z6cVar.f(d7c.sj);
                        z6cVar.f(d7c.wj);
                        z6cVar.f(d7c.y8);
                        z6cVar.f(d7c.A8);
                        z6cVar.f(d7c.c6);
                        v03 = z6cVar.f(d7c.Bi);
                        v04 = z6cVar.f(d7c.xi);
                        v05 = z6cVar.f(d7c.zi);
                    } else {
                        v0 = d7c.v0(null, i5, false);
                        v02 = d7c.v0(null, d7c.b5, false);
                        d7c.v0(null, d7c.sj, false);
                        d7c.v0(null, d7c.wj, false);
                        d7c.v0(null, d7c.y8, false);
                        d7c.v0(null, d7c.A8, false);
                        d7c.v0(null, d7c.c6, false);
                        v03 = d7c.v0(null, d7c.Bi, false);
                        v04 = d7c.v0(null, d7c.xi, false);
                        v05 = d7c.v0(null, d7c.zi, false);
                    }
                    int i6 = v04;
                    int i7 = v05;
                    wvd wvdVar = new wvd(parentActivity2, z6cVar);
                    Object obj = wvdVar.b;
                    ((h01) obj).x0 = false;
                    ok okVar = new ok(parentActivity2, z6cVar);
                    okVar.setMinValue(0);
                    okVar.setMaxValue(10);
                    okVar.setTextColor(v0);
                    okVar.setValue(r9 - 1);
                    okVar.setWrapSelectorWheel(false);
                    okVar.setFormatter(new re3((byte) 29));
                    pk pkVar = new pk(parentActivity2, z6cVar);
                    pkVar.setMinValue(0);
                    pkVar.setMaxValue(10);
                    pkVar.setTextColor(v0);
                    pkVar.setValue((g2 / 60) - 1);
                    pkVar.setWrapSelectorWheel(false);
                    pkVar.setFormatter(new wh((byte) 0));
                    t58 t58Var = new t58(parentActivity2, z6cVar);
                    t58Var.setMinValue(0);
                    t58Var.setMaxValue(0);
                    t58Var.setTextColor(v0);
                    t58Var.setValue(0);
                    t58Var.setWrapSelectorWheel(false);
                    t58Var.setFormatter(new wh((byte) 1));
                    vj vjVar = new vj(parentActivity2, okVar, pkVar, t58Var, (byte) 5);
                    vjVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    vjVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(uo6.M0(2131747686, null));
                    textView2.setTextColor(v0);
                    yw2.t(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new s8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    vjVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    ac acVar = new ac(parentActivity2, (byte) 5);
                    linearLayout.addView(okVar, eff.l(0.4f, 0, v28.s4));
                    linearLayout.addView(t58Var, eff.p(0, -2, 0.2f, 16));
                    linearLayout.addView(pkVar, eff.l(0.4f, 0, v28.s4));
                    acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(v03);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(cn.o());
                    int M = cn.M(8.0f);
                    acVar.setBackgroundDrawable(d7c.h0(M, M, M, M, i6, i7, i7));
                    acVar.setText(uo6.M0(2131753820, null));
                    vjVar.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
                    wh whVar = new wh((byte) 19);
                    okVar.setOnValueChangedListener(whVar);
                    pkVar.setOnValueChangedListener(whVar);
                    acVar.setOnClickListener(new xh((Object) okVar, (Object) pkVar, (Object) nb9Var, (Object) wvdVar, (byte) 0));
                    h01 h01Var = (h01) obj;
                    h01Var.Q = vjVar;
                    h01Var.show();
                    h01Var.o0(v02);
                    h01Var.F(v02);
                }
            }
        }
    }
}
