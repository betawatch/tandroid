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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ov7 extends e implements o32, ss7 {
    public int H;
    public int I;
    public int J;
    public mv7 K;
    public boolean L;
    public final SparseArray M;
    public o82 N;
    public long O;
    public int P;
    public mv7 Q;
    public s12 R;
    public Ringtone S;
    public long T;
    public int U;
    public int V;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public rb9 d;
    public xc e;
    public final wue f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ov7(Bundle bundle, wue wueVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.J = 100;
        this.M = new SparseArray();
        this.P = -1;
        this.T = 0L;
        this.f = wueVar;
    }

    public static void m0(View view, int i, int i2) {
        if (view instanceof n23) {
            n23 n23Var = (n23) view;
            for (int i3 = 0; i3 < n23Var.getChildCount(); i3++) {
                View childAt = n23Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof in2) {
                        in2 in2Var = (in2) imageView.getDrawable();
                        Drawable drawable = in2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = in2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String n0(TLRPC.Document document, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        return (!TextUtils.isEmpty(str) || document == null) ? str : rf6.a0("SoundNameEmpty", null, 2131744770, rf6.u(document.date, true));
    }

    @Override // o32
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new lv7(this, context));
        if (this.O == 0) {
            int i = this.P;
            if (i == 1) {
                this.simpleActionBar.setTitle(rf6.M0(2131747400, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(rf6.M0(2131747401, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(rf6.M0(2131747402, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(rf6.M0(2131747398, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(rf6.M0(2131747399, null));
            }
        } else {
            this.N = new o82(context, null, false, this.f);
            if (this.O >= 0) {
                s8d b2 = getMessagesController().b2(Long.valueOf(this.O));
                if (b2 != null) {
                    this.N.setUserAvatar(b2);
                    this.simpleActionBar.setTitle(uv2.m(0, b2.first_name, b2.last_name));
                }
            } else if (this.T != 0) {
                fyb g = getMessagesController().m4.g(-this.O, this.T);
                xq4.p(this.N.getAvatarImageView(), g, false, true, this.f);
                this.simpleActionBar.setTitle(g.title);
            } else {
                iqb O0 = getMessagesController().O0(Long.valueOf(-this.O));
                this.N.setChatAvatar(O0);
                this.simpleActionBar.setTitle(O0.title);
            }
            this.simpleActionBar.setSubtitle(rf6.M0(2131747403, null));
            pm.F2(this.N.e);
            this.simpleActionBar.addView(this.N.e, g2i.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        voa B = this.simpleActionBar.B();
        B.c(2, R.drawable.msg_forward, pm.M(54.0f), rf6.M0(2131744982, null));
        B.c(1, R.drawable.msg_delete, pm.M(54.0f), rf6.M0(2131751521, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.d = rb9Var;
        rb9Var.z1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, g2i.c(-1.0f, -1));
        xc xcVar = new xc(this, (byte) 15);
        this.e = xcVar;
        xcVar.C(true);
        this.d.setAdapter(this.e);
        ((ad3) this.d.getItemAnimator()).m = false;
        ((ad3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new l86());
        this.d.setOnItemClickListener(new k0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new kv7(this, (byte) 0));
        getMediaDataController().D0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().D0.e.size(); i2++) {
            oq9 oq9Var = (oq9) getMediaDataController().D0.e.get(i2);
            mv7 mv7Var = new mv7();
            int i3 = this.J;
            this.J = i3 + 1;
            mv7Var.c = i3;
            mv7Var.a = true;
            mv7Var.d = oq9Var.c;
            TLRPC.Document document3 = oq9Var.a;
            String str = document3.file_name_fixed;
            mv7Var.f = str;
            mv7Var.e = document3;
            mv7Var.f = n0(document3, str);
            mv7Var.g = oq9Var.b;
            mv7 mv7Var2 = this.Q;
            if (mv7Var2 != null && (document = mv7Var2.e) != null && (document2 = oq9Var.a) != null && document.id == document2.id) {
                this.Q = null;
                this.K = mv7Var;
            }
            this.a.add(mv7Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        mv7 mv7Var3 = new mv7();
        int i4 = this.J;
        this.J = i4 + 1;
        mv7Var3.c = i4;
        mv7Var3.f = rf6.M0(2131747687, null);
        this.b.add(mv7Var3);
        mv7 mv7Var4 = new mv7();
        int i5 = this.J;
        this.J = i5 + 1;
        mv7Var4.c = i5;
        mv7Var4.f = rf6.M0(2131751522, null);
        mv7Var4.b = true;
        this.b.add(mv7Var4);
        mv7 mv7Var5 = this.Q;
        if (mv7Var5 != null && mv7Var5.e == null && mv7Var5.g.equals("NoSound")) {
            this.Q = null;
            this.K = mv7Var3;
        }
        mv7 mv7Var6 = this.Q;
        if (mv7Var6 != null && mv7Var6.e == null && mv7Var6.g.equals("Default")) {
            this.Q = null;
            this.K = mv7Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            mv7 mv7Var7 = new mv7();
            int i6 = this.J;
            this.J = i6 + 1;
            mv7Var7.c = i6;
            mv7Var7.f = string;
            mv7Var7.g = str2;
            mv7 mv7Var8 = this.Q;
            if (mv7Var8 != null && mv7Var8.e == null && mv7Var8.g.equals(str2)) {
                this.Q = null;
                this.K = mv7Var7;
            }
            this.b.add(mv7Var7);
        }
        if (getMediaDataController().D0.f && this.K == null) {
            this.K = mv7Var4;
            this.L = true;
        }
        p0();
        p0();
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == ws7.n5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((mv7) arrayList.get(i3)).d), (mv7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().D0.e.size(); i4++) {
                oq9 oq9Var = (oq9) getMediaDataController().D0.e.get(i4);
                mv7 mv7Var = new mv7();
                mv7 mv7Var2 = (mv7) hashMap.get(Integer.valueOf(oq9Var.c));
                if (mv7Var2 != null) {
                    if (mv7Var2 == this.K) {
                        this.K = mv7Var;
                    }
                    mv7Var.c = mv7Var2.c;
                } else {
                    int i5 = this.J;
                    this.J = i5 + 1;
                    mv7Var.c = i5;
                }
                mv7Var.a = true;
                mv7Var.d = oq9Var.c;
                TLRPC.Document document3 = oq9Var.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    mv7Var.f = name;
                } else {
                    name = new File(oq9Var.b).getName();
                    mv7Var.f = name;
                }
                TLRPC.Document document4 = oq9Var.a;
                mv7Var.e = document4;
                mv7Var.f = n0(document4, name);
                mv7Var.g = oq9Var.b;
                mv7 mv7Var3 = this.Q;
                if (mv7Var3 != null && (document = mv7Var3.e) != null && (document2 = oq9Var.a) != null && document.id == document2.id) {
                    this.Q = null;
                    this.K = mv7Var;
                }
                arrayList.add(mv7Var);
            }
            p0();
            this.e.f();
            if (getMediaDataController().D0.f && this.K == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.Q = null;
                    this.K = (mv7) arrayList2.get(0);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wue getResourceProvider() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(mv7 mv7Var) {
        int i = mv7Var.c;
        SparseArray sparseArray = this.M;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(mv7Var.c);
        } else if (!mv7Var.a) {
            return;
        } else {
            sparseArray.put(mv7Var.c, mv7Var);
        }
        o0();
        xc xcVar = this.e;
        xcVar.m(0, ((ov7) xcVar.d).h);
    }

    public final void k0() {
        this.M.clear();
        xc xcVar = this.e;
        xcVar.m(0, ((ov7) xcVar.d).h);
        o0();
    }

    @Override // o32
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().p2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(ws7.n5, new Object[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r11.exists() == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(Context context, View view, int i) {
        ov7 ov7Var;
        Context context2;
        File file;
        if (i == this.s) {
            ov7Var = this;
            context2 = context;
            s12 s12Var = new s12(context2, ov7Var, false, false, true, this.f);
            ov7Var.R = s12Var;
            s12Var.R0 = true;
            s12Var.E2.setVisibility(8);
            s12Var.y2.setText(rf6.M0(2131752044, null));
            ov7Var.R.u0();
            ov7Var.R.show();
        } else {
            ov7Var = this;
            context2 = context;
        }
        if (view instanceof nv7) {
            nv7 nv7Var = (nv7) view;
            if (ov7Var.simpleActionBar.M() || nv7Var.e == null) {
                ov7Var.j0(nv7Var.e);
                return;
            }
            Ringtone ringtone = ov7Var.S;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                mv7 mv7Var = nv7Var.e;
                if (mv7Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    ov7Var.S = ringtone2;
                    ringtone2.play();
                } else {
                    String str = mv7Var.g;
                    if (str != null && !mv7Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(nv7Var.e.g));
                        ringtone3.setStreamType(4);
                        ov7Var.S = ringtone3;
                        ringtone3.play();
                    } else if (mv7Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(nv7Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            le4 fileLoader = ov7Var.getFileLoader();
                            TLRPC.Document document = nv7Var.e.e;
                            fileLoader.getClass();
                            file = le4.L(document);
                        }
                        if (file == null || !file.exists()) {
                            le4 fileLoader2 = ov7Var.getFileLoader();
                            TLRPC.Document document2 = nv7Var.e.e;
                            fileLoader2.a0(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            ov7Var.S = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            ov7Var.Q = null;
            ov7Var.K = nv7Var.e;
            ov7Var.L = true;
            xc xcVar = ov7Var.e;
            xcVar.m(0, ((ov7) xcVar.d).h);
        }
    }

    public final void o0() {
        SparseArray sparseArray = this.M;
        int size = sparseArray.size();
        poa poaVar = this.simpleActionBar;
        if (size <= 0) {
            poaVar.L();
        } else {
            poaVar.Z(sparseArray.size(), this.simpleActionBar.M());
            this.simpleActionBar.g0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.R == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = ws7.n5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String V0 = pm.V0(intent.getData());
            if (V0 != null) {
                if (V0.startsWith("content://")) {
                    V0 = MediaController.o(-1L, intent.getData(), "mp3");
                }
                if (this.R.y1.d0(new File(V0))) {
                    getMediaDataController().p2(V0);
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
                    uri2 = MediaController.o(-1L, uri, "mp3");
                }
                if (this.R.y1.d0(new File(uri2))) {
                    getMediaDataController().p2(uri2);
                    getNotificationCenter().k(i3, new Object[0]);
                    z3 = true;
                }
            }
            z2 = z3;
        }
        if (z2) {
            this.R.dismiss();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        String str;
        String str2;
        if (getArguments() != null) {
            this.O = getArguments().getLong("dialog_id", 0L);
            this.T = getArguments().getLong("topic_id", 0L);
            this.P = getArguments().getInt(TeXSymbolParser.TYPE_ATTR, -1);
        }
        long j = this.O;
        if (j != 0) {
            String r = vu7.r(j, this.T, false);
            str2 = c50.i("sound_document_id_", r);
            str = c50.i("sound_path_", r);
        } else {
            int i = this.P;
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
                    tk4.h("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        mv7 mv7Var = new mv7();
        this.Q = mv7Var;
        if (j2 != 0) {
            mv7Var.e = new TLRPC.TL_document();
            this.Q.e.id = j2;
        } else {
            mv7Var.g = string;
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
        if (this.K == null || !this.L) {
            return;
        }
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        if (this.O != 0) {
            str = "sound_" + vu7.r(this.O, this.T, false);
            str2 = "sound_path_" + vu7.r(this.O, this.T, false);
            str3 = "sound_document_id_" + vu7.r(this.O, this.T, false);
            edit.putBoolean("sound_enabled_" + vu7.r(this.O, this.T, false), true);
        } else {
            int i = this.P;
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
                tk4.h("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        mv7 mv7Var = this.K;
        if (mv7Var.a && (document = mv7Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.K.f);
            edit.putString(str2, "NoSound");
        } else if (mv7Var.g != null) {
            edit.putString(str, mv7Var.f);
            edit.putString(str2, this.K.g);
            edit.remove(str3);
        } else if (mv7Var.b) {
            edit.putString(str, "Default");
            edit.putString(str2, "Default");
            edit.remove(str3);
        } else {
            edit.putString(str, "NoSound");
            edit.putString(str2, "NoSound");
            edit.remove(str3);
        }
        edit.apply();
        if (this.O != 0) {
            getNotificationsController().g0(this.O, this.T, true);
        } else {
            getNotificationsController().f0(this.P);
            getNotificationCenter().k(ws7.h0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, ws7.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, ws7.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        wue wueVar = this.f;
        try {
            int u0 = ave.u0(ave.H6, wueVar);
            int u02 = ave.u0(ave.e7, wueVar);
            if (this.d != null) {
                if (u0 == this.U && u02 == this.V) {
                    return;
                }
                this.U = u0;
                this.V = u02;
                for (int i = 0; i < this.d.getChildCount(); i++) {
                    m0(this.d.getChildAt(i), u0, u02);
                }
                for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                    m0(this.d.S(i2), u0, u02);
                }
                for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                    m0(this.d.Z(i3), u0, u02);
                }
                for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                    m0(this.d.R(i4), u0, u02);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0() {
        this.n = -1;
        this.r = -1;
        this.s = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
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
            this.H = i4;
            int size2 = arrayList2.size() + i4;
            this.h = size2;
            this.I = size2;
        }
        int i5 = this.h;
        this.h = i5 + 1;
        this.x = i5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // o32
    public final void Z() {
    }

    @Override // o32
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
