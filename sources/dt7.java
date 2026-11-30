// default package

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dt7 extends e implements p32, hq7 {
    public int E;
    public int F;
    public int G;
    public bt7 H;
    public boolean I;
    public final SparseArray J;
    public m82 K;
    public long L;
    public int M;
    public bt7 N;
    public s12 O;
    public Ringtone P;
    public long Q;
    public int R;
    public int S;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public ra9 d;
    public ox0 e;
    public final trb f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public dt7(Bundle bundle, trb trbVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.G = 100;
        this.J = new SparseArray();
        this.M = -1;
        this.Q = 0L;
        this.f = trbVar;
    }

    public static void e0(View view, int i, int i2) {
        if (view instanceof p23) {
            p23 p23Var = (p23) view;
            for (int i3 = 0; i3 < p23Var.getChildCount(); i3++) {
                View childAt = p23Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof jn2) {
                        jn2 jn2Var = (jn2) imageView.getDrawable();
                        Drawable drawable = jn2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = jn2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String f0(TLRPC.Document document, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        return (!TextUtils.isEmpty(str) || document == null) ? str : xd6.a0("SoundNameEmpty", null, 2131744998, xd6.u(document.date, true));
    }

    public final void b0(bt7 bt7Var) {
        int i = bt7Var.c;
        SparseArray sparseArray = this.J;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(bt7Var.c);
        } else if (!bt7Var.a) {
            return;
        } else {
            sparseArray.put(bt7Var.c, bt7Var);
        }
        g0();
        ox0 ox0Var = this.e;
        ox0Var.l(0, ((dt7) ox0Var.d).h);
    }

    public final void c0() {
        this.J.clear();
        ox0 ox0Var = this.e;
        ox0Var.l(0, ((dt7) ox0Var.d).h);
        g0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new at7(this, context));
        byte b = 5;
        if (this.L == 0) {
            int i = this.M;
            if (i == 1) {
                this.simpleActionBar.setTitle(xd6.M0(2131747587, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(xd6.M0(2131747588, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(xd6.M0(2131747589, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(xd6.M0(2131747585, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(xd6.M0(2131747586, null));
            }
        } else {
            this.K = new m82(context, null, false, this.f);
            if (this.L >= 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
                if (X1 != null) {
                    this.K.setUserAvatar(X1);
                    this.simpleActionBar.setTitle(wv2.m(0, X1.first_name, X1.last_name));
                }
            } else if (this.Q != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(-this.L, this.Q);
                up4.q(this.K.getAvatarImageView(), f, false, true, this.f);
                this.simpleActionBar.setTitle(f.title);
            } else {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L));
                this.K.setChatAvatar(M0);
                this.simpleActionBar.setTitle(M0.title);
            }
            this.simpleActionBar.setSubtitle(xd6.M0(2131747590, null));
            hl.C2(this.K.e);
            this.simpleActionBar.addView(this.K.e, rwe.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        jpa r = this.simpleActionBar.r();
        r.c(2, R.drawable.msg_forward, hl.M(54.0f), xd6.M0(2131745179, null));
        r.c(1, R.drawable.msg_delete, hl.M(54.0f), xd6.M0(2131751555, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ra9 ra9Var = new ra9(context, null);
        this.d = ra9Var;
        ra9Var.u1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, rwe.c(-1.0f, -1));
        ox0 ox0Var = new ox0(this, b);
        this.e = ox0Var;
        ox0Var.C(true);
        this.d.setAdapter(this.e);
        ((lc3) this.d.getItemAnimator()).m = false;
        ((lc3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new e76());
        this.d.setOnItemClickListener(new l0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new fp6(this, (byte) 21));
        getMediaDataController().A0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().A0.e.size(); i2++) {
            mq9 mq9Var = (mq9) getMediaDataController().A0.e.get(i2);
            bt7 bt7Var = new bt7();
            int i3 = this.G;
            this.G = i3 + 1;
            bt7Var.c = i3;
            bt7Var.a = true;
            bt7Var.d = mq9Var.c;
            TLRPC.Document document3 = mq9Var.a;
            String str = document3.file_name_fixed;
            bt7Var.f = str;
            bt7Var.e = document3;
            bt7Var.f = f0(document3, str);
            bt7Var.g = mq9Var.b;
            bt7 bt7Var2 = this.N;
            if (bt7Var2 != null && (document = bt7Var2.e) != null && (document2 = mq9Var.a) != null && document.id == document2.id) {
                this.N = null;
                this.H = bt7Var;
            }
            this.a.add(bt7Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        bt7 bt7Var3 = new bt7();
        int i4 = this.G;
        this.G = i4 + 1;
        bt7Var3.c = i4;
        bt7Var3.f = xd6.M0(2131747874, null);
        this.b.add(bt7Var3);
        bt7 bt7Var4 = new bt7();
        int i5 = this.G;
        this.G = i5 + 1;
        bt7Var4.c = i5;
        bt7Var4.f = xd6.M0(2131751556, null);
        bt7Var4.b = true;
        this.b.add(bt7Var4);
        bt7 bt7Var5 = this.N;
        if (bt7Var5 != null && bt7Var5.e == null && bt7Var5.g.equals("NoSound")) {
            this.N = null;
            this.H = bt7Var3;
        }
        bt7 bt7Var6 = this.N;
        if (bt7Var6 != null && bt7Var6.e == null && bt7Var6.g.equals("Default")) {
            this.N = null;
            this.H = bt7Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            bt7 bt7Var7 = new bt7();
            int i6 = this.G;
            this.G = i6 + 1;
            bt7Var7.c = i6;
            bt7Var7.f = string;
            bt7Var7.g = str2;
            bt7 bt7Var8 = this.N;
            if (bt7Var8 != null && bt7Var8.e == null && bt7Var8.g.equals(str2)) {
                this.N = null;
                this.H = bt7Var7;
            }
            this.b.add(bt7Var7);
        }
        if (getMediaDataController().A0.f && this.H == null) {
            this.H = bt7Var4;
            this.I = true;
        }
        h0();
        h0();
        return this.fragmentView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r11.exists() == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0(Context context, View view, int i) {
        dt7 dt7Var;
        Context context2;
        File file;
        if (i == this.s) {
            dt7Var = this;
            context2 = context;
            s12 s12Var = new s12(context2, dt7Var, false, false, true, this.f);
            dt7Var.O = s12Var;
            s12Var.H1 = true;
            s12Var.u3.setVisibility(8);
            s12Var.g3.setText(xd6.M0(2131752078, null));
            dt7Var.O.a1();
            dt7Var.O.show();
        } else {
            dt7Var = this;
            context2 = context;
        }
        if (view instanceof ct7) {
            ct7 ct7Var = (ct7) view;
            if (dt7Var.simpleActionBar.y() || ct7Var.e == null) {
                dt7Var.b0(ct7Var.e);
                return;
            }
            Ringtone ringtone = dt7Var.P;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                bt7 bt7Var = ct7Var.e;
                if (bt7Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    dt7Var.P = ringtone2;
                    ringtone2.play();
                } else {
                    String str = bt7Var.g;
                    if (str != null && !bt7Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(ct7Var.e.g));
                        ringtone3.setStreamType(4);
                        dt7Var.P = ringtone3;
                        ringtone3.play();
                    } else if (bt7Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(ct7Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            zc4 fileLoader = dt7Var.getFileLoader();
                            TLRPC.Document document = ct7Var.e.e;
                            fileLoader.getClass();
                            file = zc4.J(document);
                        }
                        if (file == null || !file.exists()) {
                            zc4 fileLoader2 = dt7Var.getFileLoader();
                            TLRPC.Document document2 = ct7Var.e.e;
                            fileLoader2.Y(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            dt7Var.P = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
            dt7Var.N = null;
            dt7Var.H = ct7Var.e;
            dt7Var.I = true;
            ox0 ox0Var = dt7Var.e;
            ox0Var.l(0, ((dt7) ox0Var.d).h);
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == lq7.h5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((bt7) arrayList.get(i3)).d), (bt7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().A0.e.size(); i4++) {
                mq9 mq9Var = (mq9) getMediaDataController().A0.e.get(i4);
                bt7 bt7Var = new bt7();
                bt7 bt7Var2 = (bt7) hashMap.get(Integer.valueOf(mq9Var.c));
                if (bt7Var2 != null) {
                    if (bt7Var2 == this.H) {
                        this.H = bt7Var;
                    }
                    bt7Var.c = bt7Var2.c;
                } else {
                    int i5 = this.G;
                    this.G = i5 + 1;
                    bt7Var.c = i5;
                }
                bt7Var.a = true;
                bt7Var.d = mq9Var.c;
                TLRPC.Document document3 = mq9Var.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    bt7Var.f = name;
                } else {
                    name = new File(mq9Var.b).getName();
                    bt7Var.f = name;
                }
                TLRPC.Document document4 = mq9Var.a;
                bt7Var.e = document4;
                bt7Var.f = f0(document4, name);
                bt7Var.g = mq9Var.b;
                bt7 bt7Var3 = this.N;
                if (bt7Var3 != null && (document = bt7Var3.e) != null && (document2 = mq9Var.a) != null && document.id == document2.id) {
                    this.N = null;
                    this.H = bt7Var;
                }
                arrayList.add(bt7Var);
            }
            h0();
            this.e.f();
            if (getMediaDataController().A0.f && this.H == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.N = null;
                    this.H = (bt7) arrayList2.get(0);
                }
            }
        }
    }

    public final void g0() {
        SparseArray sparseArray = this.J;
        int size = sparseArray.size();
        cpa cpaVar = this.simpleActionBar;
        if (size <= 0) {
            cpaVar.x();
        } else {
            cpaVar.H(sparseArray.size(), this.simpleActionBar.y());
            this.simpleActionBar.L();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final trb getResourceProvider() {
        return this.f;
    }

    public final void h0() {
        this.n = -1;
        this.r = -1;
        this.s = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.h = 1;
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            int i = this.h;
            this.n = i;
            int size = arrayList.size() + i;
            this.h = size;
            this.r = size;
        }
        int i2 = this.h;
        this.s = i2;
        this.h = i2 + 2;
        this.w = i2 + 1;
        ArrayList arrayList2 = this.b;
        if (!arrayList2.isEmpty()) {
            int i3 = this.h;
            int i4 = i3 + 1;
            this.h = i4;
            this.y = i3;
            this.E = i4;
            int size2 = arrayList2.size() + i4;
            this.h = size2;
            this.F = size2;
        }
        int i5 = this.h;
        this.h = i5 + 1;
        this.x = i5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // p32
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().o2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(lq7.h5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.O == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = lq7.h5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String T0 = hl.T0(intent.getData());
            if (T0 != null) {
                if (T0.startsWith("content://")) {
                    T0 = MediaController.q(-1L, intent.getData(), "mp3");
                }
                if (this.O.j2.P(new File(T0))) {
                    getMediaDataController().o2(T0);
                    getNotificationCenter().k(i3, new Object[0]);
                    z2 = z;
                }
            }
            z = false;
            z2 = z;
        } else if (intent.getClipData() != null) {
            ClipData clipData = intent.getClipData();
            boolean z3 = false;
            for (int i4 = 0; i4 < clipData.getItemCount(); i4++) {
                Uri uri = clipData.getItemAt(i4).getUri();
                String uri2 = uri.toString();
                if (uri2.startsWith("content://")) {
                    uri2 = MediaController.q(-1L, uri, "mp3");
                }
                if (this.O.j2.P(new File(uri2))) {
                    getMediaDataController().o2(uri2);
                    getNotificationCenter().k(i3, new Object[0]);
                    z3 = true;
                }
            }
            z2 = z3;
        }
        if (z2) {
            this.O.dismiss();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        String str;
        String str2;
        if (getArguments() != null) {
            this.L = getArguments().getLong("dialog_id", 0L);
            this.Q = getArguments().getLong("topic_id", 0L);
            this.M = getArguments().getInt(TeXSymbolParser.TYPE_ATTR, -1);
        }
        long j = this.L;
        if (j != 0) {
            String p = ls7.p(j, this.Q, false);
            str2 = b00.i("sound_document_id_", p);
            str = b00.i("sound_path_", p);
        } else {
            int i = this.M;
            if (i == 1) {
                str = "GlobalSoundPath";
                str2 = "GlobalSoundDocId";
            } else if (i == 0) {
                str = "GroupSoundPath";
                str2 = "GroupSoundDocId";
            } else if (i == 2) {
                str = "ChannelSoundPath";
                str2 = "ChannelSoundDocId";
            } else if (i == 3) {
                str = "StoriesSoundPath";
                str2 = "StoriesSoundDocId";
            } else {
                if (i != 4 && i != 5) {
                    oj4.i("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        bt7 bt7Var = new bt7();
        this.N = bt7Var;
        if (j2 != 0) {
            bt7Var.e = new TLRPC.TL_document();
            this.N.e.id = j2;
        } else {
            bt7Var.g = string;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        String str;
        String str2;
        String str3;
        TLRPC.Document document;
        super.onFragmentDestroy();
        if (this.H == null || !this.I) {
            return;
        }
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        if (this.L != 0) {
            str = "sound_" + ls7.p(this.L, this.Q, false);
            str2 = "sound_path_" + ls7.p(this.L, this.Q, false);
            str3 = "sound_document_id_" + ls7.p(this.L, this.Q, false);
            edit.putBoolean("sound_enabled_" + ls7.p(this.L, this.Q, false), true);
        } else {
            int i = this.M;
            if (i == 1) {
                str = "GlobalSound";
                str2 = "GlobalSoundPath";
                str3 = "GlobalSoundDocId";
            } else if (i == 0) {
                str = "GroupSound";
                str2 = "GroupSoundPath";
                str3 = "GroupSoundDocId";
            } else if (i == 2) {
                str = "ChannelSound";
                str2 = "ChannelSoundPath";
                str3 = "ChannelSoundDocId";
            } else if (i == 3) {
                str = "StoriesSound";
                str2 = "StoriesSoundPath";
                str3 = "StoriesSoundDocId";
            } else if (i != 5 && i != 4) {
                oj4.i("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        bt7 bt7Var = this.H;
        if (bt7Var.a && (document = bt7Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.H.f);
            edit.putString(str2, "NoSound");
        } else if (bt7Var.g != null) {
            edit.putString(str, bt7Var.f);
            edit.putString(str2, this.H.g);
            edit.remove(str3);
        } else if (bt7Var.b) {
            edit.putString(str, "Default");
            edit.putString(str2, "Default");
            edit.remove(str3);
        } else {
            edit.putString(str, "NoSound");
            edit.putString(str2, "NoSound");
            edit.remove(str3);
        }
        edit.apply();
        if (this.L != 0) {
            getNotificationsController().c0(this.L, this.Q, true);
        } else {
            getNotificationsController().b0(this.M);
            getNotificationCenter().k(lq7.f0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, lq7.h5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, lq7.h5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        trb trbVar = this.f;
        try {
            int v0 = xrb.v0(xrb.N6, trbVar);
            int v02 = xrb.v0(xrb.k7, trbVar);
            if (this.d != null) {
                if (v0 == this.R && v02 == this.S) {
                    return;
                }
                this.R = v0;
                this.S = v02;
                for (int i = 0; i < this.d.getChildCount(); i++) {
                    e0(this.d.getChildAt(i), v0, v02);
                }
                for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                    e0(this.d.Q(i2), v0, v02);
                }
                for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                    e0(this.d.X(i3), v0, v02);
                }
                for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                    e0(this.d.P(i4), v0, v02);
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // p32
    public final void y() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // p32
    public final void R() {
    }

    @Override // p32
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
