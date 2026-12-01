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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hu7 extends e implements f42, jr7 {
    public int E;
    public int F;
    public int G;
    public fu7 H;
    public boolean I;
    public final SparseArray J;
    public g92 K;
    public long L;
    public int M;
    public fu7 N;
    public j22 O;
    public Ringtone P;
    public long Q;
    public int R;
    public int S;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public tb9 d;
    public zx0 e;
    public final ysb f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public hu7(Bundle bundle, ysb ysbVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.G = 100;
        this.J = new SparseArray();
        this.M = -1;
        this.Q = 0L;
        this.f = ysbVar;
    }

    public static void e0(View view, int i, int i2) {
        if (view instanceof j33) {
            j33 j33Var = (j33) view;
            for (int i3 = 0; i3 < j33Var.getChildCount(); i3++) {
                View childAt = j33Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof co2) {
                        co2 co2Var = (co2) imageView.getDrawable();
                        Drawable drawable = co2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = co2Var.b;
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
        return (!TextUtils.isEmpty(str) || document == null) ? str : ve6.a0("SoundNameEmpty", null, 2131744998, ve6.u(document.date, true));
    }

    public final void b0(fu7 fu7Var) {
        int i = fu7Var.c;
        SparseArray sparseArray = this.J;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(fu7Var.c);
        } else if (!fu7Var.a) {
            return;
        } else {
            sparseArray.put(fu7Var.c, fu7Var);
        }
        g0();
        zx0 zx0Var = this.e;
        zx0Var.l(0, ((hu7) zx0Var.d).h);
    }

    public final void c0() {
        this.J.clear();
        zx0 zx0Var = this.e;
        zx0Var.l(0, ((hu7) zx0Var.d).h);
        g0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new eu7(this, context));
        byte b = 5;
        if (this.L == 0) {
            int i = this.M;
            if (i == 1) {
                this.simpleActionBar.setTitle(ve6.M0(2131747587, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(ve6.M0(2131747588, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(ve6.M0(2131747589, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(ve6.M0(2131747585, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(ve6.M0(2131747586, null));
            }
        } else {
            this.K = new g92(context, null, false, this.f);
            if (this.L >= 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
                if (X1 != null) {
                    this.K.setUserAvatar(X1);
                    this.simpleActionBar.setTitle(pw2.m(0, X1.first_name, X1.last_name));
                }
            } else if (this.Q != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(-this.L, this.Q);
                rq4.q(this.K.getAvatarImageView(), f, false, true, this.f);
                this.simpleActionBar.setTitle(f.title);
            } else {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L));
                this.K.setChatAvatar(M0);
                this.simpleActionBar.setTitle(M0.title);
            }
            this.simpleActionBar.setSubtitle(ve6.M0(2131747590, null));
            gl.C2(this.K.e);
            this.simpleActionBar.addView(this.K.e, uxe.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        qqa A = this.simpleActionBar.A();
        A.c(2, R.drawable.msg_forward, gl.M(54.0f), ve6.M0(2131745179, null));
        A.c(1, R.drawable.msg_delete, gl.M(54.0f), ve6.M0(2131751555, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        tb9 tb9Var = new tb9(context, null);
        this.d = tb9Var;
        tb9Var.x1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, uxe.c(-1.0f, -1));
        zx0 zx0Var = new zx0(this, b);
        this.e = zx0Var;
        zx0Var.C(true);
        this.d.setAdapter(this.e);
        ((fd3) this.d.getItemAnimator()).m = false;
        ((fd3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new b86());
        this.d.setOnItemClickListener(new l0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new hp6(this, (byte) 22));
        getMediaDataController().A0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().A0.e.size(); i2++) {
            pr9 pr9Var = (pr9) getMediaDataController().A0.e.get(i2);
            fu7 fu7Var = new fu7();
            int i3 = this.G;
            this.G = i3 + 1;
            fu7Var.c = i3;
            fu7Var.a = true;
            fu7Var.d = pr9Var.c;
            TLRPC.Document document3 = pr9Var.a;
            String str = document3.file_name_fixed;
            fu7Var.f = str;
            fu7Var.e = document3;
            fu7Var.f = f0(document3, str);
            fu7Var.g = pr9Var.b;
            fu7 fu7Var2 = this.N;
            if (fu7Var2 != null && (document = fu7Var2.e) != null && (document2 = pr9Var.a) != null && document.id == document2.id) {
                this.N = null;
                this.H = fu7Var;
            }
            this.a.add(fu7Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        fu7 fu7Var3 = new fu7();
        int i4 = this.G;
        this.G = i4 + 1;
        fu7Var3.c = i4;
        fu7Var3.f = ve6.M0(2131747874, null);
        this.b.add(fu7Var3);
        fu7 fu7Var4 = new fu7();
        int i5 = this.G;
        this.G = i5 + 1;
        fu7Var4.c = i5;
        fu7Var4.f = ve6.M0(2131751556, null);
        fu7Var4.b = true;
        this.b.add(fu7Var4);
        fu7 fu7Var5 = this.N;
        if (fu7Var5 != null && fu7Var5.e == null && fu7Var5.g.equals("NoSound")) {
            this.N = null;
            this.H = fu7Var3;
        }
        fu7 fu7Var6 = this.N;
        if (fu7Var6 != null && fu7Var6.e == null && fu7Var6.g.equals("Default")) {
            this.N = null;
            this.H = fu7Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            fu7 fu7Var7 = new fu7();
            int i6 = this.G;
            this.G = i6 + 1;
            fu7Var7.c = i6;
            fu7Var7.f = string;
            fu7Var7.g = str2;
            fu7 fu7Var8 = this.N;
            if (fu7Var8 != null && fu7Var8.e == null && fu7Var8.g.equals(str2)) {
                this.N = null;
                this.H = fu7Var7;
            }
            this.b.add(fu7Var7);
        }
        if (getMediaDataController().A0.f && this.H == null) {
            this.H = fu7Var4;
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
        hu7 hu7Var;
        Context context2;
        File file;
        if (i == this.s) {
            hu7Var = this;
            context2 = context;
            j22 j22Var = new j22(context2, hu7Var, false, false, true, this.f);
            hu7Var.O = j22Var;
            j22Var.O0 = true;
            j22Var.B2.setVisibility(8);
            j22Var.v2.setText(ve6.M0(2131752078, null));
            hu7Var.O.v0();
            hu7Var.O.show();
        } else {
            hu7Var = this;
            context2 = context;
        }
        if (view instanceof gu7) {
            gu7 gu7Var = (gu7) view;
            if (hu7Var.simpleActionBar.N() || gu7Var.e == null) {
                hu7Var.b0(gu7Var.e);
                return;
            }
            Ringtone ringtone = hu7Var.P;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                fu7 fu7Var = gu7Var.e;
                if (fu7Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    hu7Var.P = ringtone2;
                    ringtone2.play();
                } else {
                    String str = fu7Var.g;
                    if (str != null && !fu7Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(gu7Var.e.g));
                        ringtone3.setStreamType(4);
                        hu7Var.P = ringtone3;
                        ringtone3.play();
                    } else if (fu7Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(gu7Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            vd4 fileLoader = hu7Var.getFileLoader();
                            TLRPC.Document document = gu7Var.e.e;
                            fileLoader.getClass();
                            file = vd4.J(document);
                        }
                        if (file == null || !file.exists()) {
                            vd4 fileLoader2 = hu7Var.getFileLoader();
                            TLRPC.Document document2 = gu7Var.e.e;
                            fileLoader2.Z(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            hu7Var.P = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
            hu7Var.N = null;
            hu7Var.H = gu7Var.e;
            hu7Var.I = true;
            zx0 zx0Var = hu7Var.e;
            zx0Var.l(0, ((hu7) zx0Var.d).h);
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == nr7.h5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((fu7) arrayList.get(i3)).d), (fu7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().A0.e.size(); i4++) {
                pr9 pr9Var = (pr9) getMediaDataController().A0.e.get(i4);
                fu7 fu7Var = new fu7();
                fu7 fu7Var2 = (fu7) hashMap.get(Integer.valueOf(pr9Var.c));
                if (fu7Var2 != null) {
                    if (fu7Var2 == this.H) {
                        this.H = fu7Var;
                    }
                    fu7Var.c = fu7Var2.c;
                } else {
                    int i5 = this.G;
                    this.G = i5 + 1;
                    fu7Var.c = i5;
                }
                fu7Var.a = true;
                fu7Var.d = pr9Var.c;
                TLRPC.Document document3 = pr9Var.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    fu7Var.f = name;
                } else {
                    name = new File(pr9Var.b).getName();
                    fu7Var.f = name;
                }
                TLRPC.Document document4 = pr9Var.a;
                fu7Var.e = document4;
                fu7Var.f = f0(document4, name);
                fu7Var.g = pr9Var.b;
                fu7 fu7Var3 = this.N;
                if (fu7Var3 != null && (document = fu7Var3.e) != null && (document2 = pr9Var.a) != null && document.id == document2.id) {
                    this.N = null;
                    this.H = fu7Var;
                }
                arrayList.add(fu7Var);
            }
            h0();
            this.e.f();
            if (getMediaDataController().A0.f && this.H == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.N = null;
                    this.H = (fu7) arrayList2.get(0);
                }
            }
        }
    }

    public final void g0() {
        SparseArray sparseArray = this.J;
        int size = sparseArray.size();
        kqa kqaVar = this.simpleActionBar;
        if (size <= 0) {
            kqaVar.M();
        } else {
            kqaVar.Z(sparseArray.size(), this.simpleActionBar.N());
            this.simpleActionBar.g0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ysb getResourceProvider() {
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

    @Override // f42
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().o2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(nr7.h5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.O == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = nr7.h5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String T0 = gl.T0(intent.getData());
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
            String p = ot7.p(j, this.Q, false);
            str2 = m00.i("sound_document_id_", p);
            str = m00.i("sound_path_", p);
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
                    kk4.j("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        fu7 fu7Var = new fu7();
        this.N = fu7Var;
        if (j2 != 0) {
            fu7Var.e = new TLRPC.TL_document();
            this.N.e.id = j2;
        } else {
            fu7Var.g = string;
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
            str = "sound_" + ot7.p(this.L, this.Q, false);
            str2 = "sound_path_" + ot7.p(this.L, this.Q, false);
            str3 = "sound_document_id_" + ot7.p(this.L, this.Q, false);
            edit.putBoolean("sound_enabled_" + ot7.p(this.L, this.Q, false), true);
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
                kk4.j("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        fu7 fu7Var = this.H;
        if (fu7Var.a && (document = fu7Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.H.f);
            edit.putString(str2, "NoSound");
        } else if (fu7Var.g != null) {
            edit.putString(str, fu7Var.f);
            edit.putString(str2, this.H.g);
            edit.remove(str3);
        } else if (fu7Var.b) {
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
            getNotificationCenter().k(nr7.f0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, nr7.h5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, nr7.h5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ysb ysbVar = this.f;
        try {
            int v0 = ctb.v0(ctb.N6, ysbVar);
            int v02 = ctb.v0(ctb.k7, ysbVar);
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
            ae4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // f42
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // f42
    public final void S() {
    }

    @Override // f42
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
