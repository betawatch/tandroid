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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class iw7 extends e implements s42, nt7 {
    public int E;
    public int F;
    public int G;
    public gw7 H;
    public boolean I;
    public final SparseArray J;
    public t92 K;
    public long L;
    public int M;
    public gw7 N;
    public w22 O;
    public Ringtone P;
    public long Q;
    public int R;
    public int S;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public td9 d;
    public my0 e;
    public final hvb f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public iw7(Bundle bundle, hvb hvbVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.G = 100;
        this.J = new SparseArray();
        this.M = -1;
        this.Q = 0L;
        this.f = hvbVar;
    }

    public static void f0(View view, int i, int i2) {
        if (view instanceof c43) {
            c43 c43Var = (c43) view;
            for (int i3 = 0; i3 < c43Var.getChildCount(); i3++) {
                View childAt = c43Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof qo2) {
                        qo2 qo2Var = (qo2) imageView.getDrawable();
                        Drawable drawable = qo2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = qo2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String g0(TLRPC.Document document, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        return (!TextUtils.isEmpty(str) || document == null) ? str : ag6.a0("SoundNameEmpty", null, 2131744950, ag6.u(document.date, true));
    }

    public final void c0(gw7 gw7Var) {
        int i = gw7Var.c;
        SparseArray sparseArray = this.J;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(gw7Var.c);
        } else if (!gw7Var.a) {
            return;
        } else {
            sparseArray.put(gw7Var.c, gw7Var);
        }
        h0();
        my0 my0Var = this.e;
        my0Var.m(0, ((iw7) my0Var.d).h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fw7(this, context));
        byte b = 5;
        if (this.L == 0) {
            int i = this.M;
            if (i == 1) {
                this.simpleActionBar.setTitle(ag6.M0(2131747542, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(ag6.M0(2131747543, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(ag6.M0(2131747544, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(ag6.M0(2131747540, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(ag6.M0(2131747541, null));
            }
        } else {
            this.K = new t92(context, null, false, this.f);
            if (this.L >= 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
                if (X1 != null) {
                    this.K.setUserAvatar(X1);
                    this.simpleActionBar.setTitle(ix2.m(0, X1.first_name, X1.last_name));
                }
            } else if (this.Q != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(-this.L, this.Q);
                tr4.q(this.K.getAvatarImageView(), f, false, true, this.f);
                this.simpleActionBar.setTitle(f.title);
            } else {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L));
                this.K.setChatAvatar(M0);
                this.simpleActionBar.setTitle(M0.title);
            }
            this.simpleActionBar.setSubtitle(ag6.M0(2131747545, null));
            pl.D2(this.K.e);
            this.simpleActionBar.addView(this.K.e, j0f.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        tsa z = this.simpleActionBar.z();
        z.c(2, R.drawable.msg_forward, pl.M(54.0f), ag6.M0(2131745131, null));
        z.c(1, R.drawable.msg_delete, pl.M(54.0f), ag6.M0(2131751555, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        td9 td9Var = new td9(context, null);
        this.d = td9Var;
        td9Var.x1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, j0f.c(-1.0f, -1));
        my0 my0Var = new my0(this, b);
        this.e = my0Var;
        my0Var.C(true);
        this.d.setAdapter(this.e);
        ((yd3) this.d.getItemAnimator()).m = false;
        ((yd3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new g96());
        this.d.setOnItemClickListener(new l0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new mq6(this, (byte) 21));
        getMediaDataController().A0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().A0.e.size(); i2++) {
            mt9 mt9Var = (mt9) getMediaDataController().A0.e.get(i2);
            gw7 gw7Var = new gw7();
            int i3 = this.G;
            this.G = i3 + 1;
            gw7Var.c = i3;
            gw7Var.a = true;
            gw7Var.d = mt9Var.c;
            TLRPC.Document document3 = mt9Var.a;
            String str = document3.file_name_fixed;
            gw7Var.f = str;
            gw7Var.e = document3;
            gw7Var.f = g0(document3, str);
            gw7Var.g = mt9Var.b;
            gw7 gw7Var2 = this.N;
            if (gw7Var2 != null && (document = gw7Var2.e) != null && (document2 = mt9Var.a) != null && document.id == document2.id) {
                this.N = null;
                this.H = gw7Var;
            }
            this.a.add(gw7Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        gw7 gw7Var3 = new gw7();
        int i4 = this.G;
        this.G = i4 + 1;
        gw7Var3.c = i4;
        gw7Var3.f = ag6.M0(2131747829, null);
        this.b.add(gw7Var3);
        gw7 gw7Var4 = new gw7();
        int i5 = this.G;
        this.G = i5 + 1;
        gw7Var4.c = i5;
        gw7Var4.f = ag6.M0(2131751556, null);
        gw7Var4.b = true;
        this.b.add(gw7Var4);
        gw7 gw7Var5 = this.N;
        if (gw7Var5 != null && gw7Var5.e == null && gw7Var5.g.equals("NoSound")) {
            this.N = null;
            this.H = gw7Var3;
        }
        gw7 gw7Var6 = this.N;
        if (gw7Var6 != null && gw7Var6.e == null && gw7Var6.g.equals("Default")) {
            this.N = null;
            this.H = gw7Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            gw7 gw7Var7 = new gw7();
            int i6 = this.G;
            this.G = i6 + 1;
            gw7Var7.c = i6;
            gw7Var7.f = string;
            gw7Var7.g = str2;
            gw7 gw7Var8 = this.N;
            if (gw7Var8 != null && gw7Var8.e == null && gw7Var8.g.equals(str2)) {
                this.N = null;
                this.H = gw7Var7;
            }
            this.b.add(gw7Var7);
        }
        if (getMediaDataController().A0.f && this.H == null) {
            this.H = gw7Var4;
            this.I = true;
        }
        i0();
        i0();
        return this.fragmentView;
    }

    public final void d0() {
        this.J.clear();
        my0 my0Var = this.e;
        my0Var.m(0, ((iw7) my0Var.d).h);
        h0();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == rt7.j5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((gw7) arrayList.get(i3)).d), (gw7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().A0.e.size(); i4++) {
                mt9 mt9Var = (mt9) getMediaDataController().A0.e.get(i4);
                gw7 gw7Var = new gw7();
                gw7 gw7Var2 = (gw7) hashMap.get(Integer.valueOf(mt9Var.c));
                if (gw7Var2 != null) {
                    if (gw7Var2 == this.H) {
                        this.H = gw7Var;
                    }
                    gw7Var.c = gw7Var2.c;
                } else {
                    int i5 = this.G;
                    this.G = i5 + 1;
                    gw7Var.c = i5;
                }
                gw7Var.a = true;
                gw7Var.d = mt9Var.c;
                TLRPC.Document document3 = mt9Var.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    gw7Var.f = name;
                } else {
                    name = new File(mt9Var.b).getName();
                    gw7Var.f = name;
                }
                TLRPC.Document document4 = mt9Var.a;
                gw7Var.e = document4;
                gw7Var.f = g0(document4, name);
                gw7Var.g = mt9Var.b;
                gw7 gw7Var3 = this.N;
                if (gw7Var3 != null && (document = gw7Var3.e) != null && (document2 = mt9Var.a) != null && document.id == document2.id) {
                    this.N = null;
                    this.H = gw7Var;
                }
                arrayList.add(gw7Var);
            }
            i0();
            this.e.f();
            if (getMediaDataController().A0.f && this.H == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.N = null;
                    this.H = (gw7) arrayList2.get(0);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r11.exists() == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0(Context context, View view, int i) {
        iw7 iw7Var;
        Context context2;
        File file;
        if (i == this.s) {
            iw7Var = this;
            context2 = context;
            w22 w22Var = new w22(context2, iw7Var, false, false, true, this.f);
            iw7Var.O = w22Var;
            w22Var.O0 = true;
            w22Var.B2.setVisibility(8);
            w22Var.v2.setText(ag6.M0(2131752078, null));
            iw7Var.O.v0();
            iw7Var.O.show();
        } else {
            iw7Var = this;
            context2 = context;
        }
        if (view instanceof hw7) {
            hw7 hw7Var = (hw7) view;
            if (iw7Var.simpleActionBar.M() || hw7Var.e == null) {
                iw7Var.c0(hw7Var.e);
                return;
            }
            Ringtone ringtone = iw7Var.P;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                gw7 gw7Var = hw7Var.e;
                if (gw7Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    iw7Var.P = ringtone2;
                    ringtone2.play();
                } else {
                    String str = gw7Var.g;
                    if (str != null && !gw7Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(hw7Var.e.g));
                        ringtone3.setStreamType(4);
                        iw7Var.P = ringtone3;
                        ringtone3.play();
                    } else if (gw7Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(hw7Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            ze4 fileLoader = iw7Var.getFileLoader();
                            TLRPC.Document document = hw7Var.e.e;
                            fileLoader.getClass();
                            file = ze4.K(document);
                        }
                        if (file == null || !file.exists()) {
                            ze4 fileLoader2 = iw7Var.getFileLoader();
                            TLRPC.Document document2 = hw7Var.e.e;
                            fileLoader2.Z(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            iw7Var.P = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
            iw7Var.N = null;
            iw7Var.H = hw7Var.e;
            iw7Var.I = true;
            my0 my0Var = iw7Var.e;
            my0Var.m(0, ((iw7) my0Var.d).h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hvb getResourceProvider() {
        return this.f;
    }

    public final void h0() {
        SparseArray sparseArray = this.J;
        int size = sparseArray.size();
        nsa nsaVar = this.simpleActionBar;
        if (size <= 0) {
            nsaVar.L();
        } else {
            nsaVar.Y(sparseArray.size(), this.simpleActionBar.M());
            this.simpleActionBar.f0();
        }
    }

    public final void i0() {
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

    @Override // s42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().o2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(rt7.j5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.O == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = rt7.j5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String T0 = pl.T0(intent.getData());
            if (T0 != null) {
                if (T0.startsWith("content://")) {
                    T0 = MediaController.q(-1L, intent.getData(), "mp3");
                }
                if (this.O.v1.d0(new File(T0))) {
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
                if (this.O.v1.d0(new File(uri2))) {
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
            String p = qv7.p(j, this.Q, false);
            str2 = a10.i("sound_document_id_", p);
            str = a10.i("sound_path_", p);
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
                    ol4.i("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        gw7 gw7Var = new gw7();
        this.N = gw7Var;
        if (j2 != 0) {
            gw7Var.e = new TLRPC.TL_document();
            this.N.e.id = j2;
        } else {
            gw7Var.g = string;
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
            str = "sound_" + qv7.p(this.L, this.Q, false);
            str2 = "sound_path_" + qv7.p(this.L, this.Q, false);
            str3 = "sound_document_id_" + qv7.p(this.L, this.Q, false);
            edit.putBoolean("sound_enabled_" + qv7.p(this.L, this.Q, false), true);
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
                ol4.i("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        gw7 gw7Var = this.H;
        if (gw7Var.a && (document = gw7Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.H.f);
            edit.putString(str2, "NoSound");
        } else if (gw7Var.g != null) {
            edit.putString(str, gw7Var.f);
            edit.putString(str2, this.H.g);
            edit.remove(str3);
        } else if (gw7Var.b) {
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
            getNotificationCenter().k(rt7.h0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, rt7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, rt7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        hvb hvbVar = this.f;
        try {
            int v0 = lvb.v0(lvb.N6, hvbVar);
            int v02 = lvb.v0(lvb.k7, hvbVar);
            if (this.d != null) {
                if (v0 == this.R && v02 == this.S) {
                    return;
                }
                this.R = v0;
                this.S = v02;
                for (int i = 0; i < this.d.getChildCount(); i++) {
                    f0(this.d.getChildAt(i), v0, v02);
                }
                for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                    f0(this.d.Q(i2), v0, v02);
                }
                for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                    f0(this.d.X(i3), v0, v02);
                }
                for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                    f0(this.d.P(i4), v0, v02);
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // s42
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // s42
    public final void T() {
    }

    @Override // s42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
