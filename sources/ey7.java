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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ey7 extends e implements x42, kv7 {
    public int E;
    public int F;
    public int G;
    public cy7 H;
    public boolean I;
    public final SparseArray J;
    public aa2 K;
    public long L;
    public int M;
    public cy7 N;
    public b32 O;
    public Ringtone P;
    public long Q;
    public int R;
    public int S;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public ag9 d;
    public wy0 e;
    public final rxb f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ey7(Bundle bundle, rxb rxbVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.G = 100;
        this.J = new SparseArray();
        this.M = -1;
        this.Q = 0L;
        this.f = rxbVar;
    }

    public static void g0(View view, int i, int i2) {
        if (view instanceof y43) {
            y43 y43Var = (y43) view;
            for (int i3 = 0; i3 < y43Var.getChildCount(); i3++) {
                View childAt = y43Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof lp2) {
                        lp2 lp2Var = (lp2) imageView.getDrawable();
                        Drawable drawable = lp2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = lp2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String h0(TLRPC.Document document, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        return (!TextUtils.isEmpty(str) || document == null) ? str : fi6.a0("SoundNameEmpty", null, 2131744912, fi6.u(document.date, true));
    }

    @Override // x42
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new by7(this, context));
        if (this.L == 0) {
            int i = this.M;
            if (i == 1) {
                this.simpleActionBar.setTitle(fi6.M0(2131747510, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(fi6.M0(2131747511, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(fi6.M0(2131747512, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(fi6.M0(2131747508, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(fi6.M0(2131747509, null));
            }
        } else {
            this.K = new aa2(context, null, false, this.f);
            if (this.L >= 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
                if (X1 != null) {
                    this.K.setUserAvatar(X1);
                    this.simpleActionBar.setTitle(by2.m(0, X1.first_name, X1.last_name));
                }
            } else if (this.Q != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(-this.L, this.Q);
                ms4.p(this.K.getAvatarImageView(), f, false, true, this.f);
                this.simpleActionBar.setTitle(f.title);
            } else {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L));
                this.K.setChatAvatar(M0);
                this.simpleActionBar.setTitle(M0.title);
            }
            this.simpleActionBar.setSubtitle(fi6.M0(2131747513, null));
            bm.E2(this.K.e);
            this.simpleActionBar.addView(this.K.e, x2f.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        eva A = this.simpleActionBar.A();
        A.c(2, R.drawable.msg_forward, bm.M(54.0f), fi6.M0(2131745093, null));
        A.c(1, R.drawable.msg_delete, bm.M(54.0f), fi6.M0(2131751557, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ag9 ag9Var = new ag9(context, null);
        this.d = ag9Var;
        ag9Var.y1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, x2f.c(-1.0f, -1));
        wy0 wy0Var = new wy0(this, (byte) 6);
        this.e = wy0Var;
        wy0Var.C(true);
        this.d.setAdapter(this.e);
        ((ve3) this.d.getItemAnimator()).m = false;
        ((ve3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new lb6());
        this.d.setOnItemClickListener(new l0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new rs6(this, (byte) 21));
        getMediaDataController().A0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().A0.e.size(); i2++) {
            pv9 pv9Var = (pv9) getMediaDataController().A0.e.get(i2);
            cy7 cy7Var = new cy7();
            int i3 = this.G;
            this.G = i3 + 1;
            cy7Var.c = i3;
            cy7Var.a = true;
            cy7Var.d = pv9Var.c;
            TLRPC.Document document3 = pv9Var.a;
            String str = document3.file_name_fixed;
            cy7Var.f = str;
            cy7Var.e = document3;
            cy7Var.f = h0(document3, str);
            cy7Var.g = pv9Var.b;
            cy7 cy7Var2 = this.N;
            if (cy7Var2 != null && (document = cy7Var2.e) != null && (document2 = pv9Var.a) != null && document.id == document2.id) {
                this.N = null;
                this.H = cy7Var;
            }
            this.a.add(cy7Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        cy7 cy7Var3 = new cy7();
        int i4 = this.G;
        this.G = i4 + 1;
        cy7Var3.c = i4;
        cy7Var3.f = fi6.M0(2131747797, null);
        this.b.add(cy7Var3);
        cy7 cy7Var4 = new cy7();
        int i5 = this.G;
        this.G = i5 + 1;
        cy7Var4.c = i5;
        cy7Var4.f = fi6.M0(2131751558, null);
        cy7Var4.b = true;
        this.b.add(cy7Var4);
        cy7 cy7Var5 = this.N;
        if (cy7Var5 != null && cy7Var5.e == null && cy7Var5.g.equals("NoSound")) {
            this.N = null;
            this.H = cy7Var3;
        }
        cy7 cy7Var6 = this.N;
        if (cy7Var6 != null && cy7Var6.e == null && cy7Var6.g.equals("Default")) {
            this.N = null;
            this.H = cy7Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            cy7 cy7Var7 = new cy7();
            int i6 = this.G;
            this.G = i6 + 1;
            cy7Var7.c = i6;
            cy7Var7.f = string;
            cy7Var7.g = str2;
            cy7 cy7Var8 = this.N;
            if (cy7Var8 != null && cy7Var8.e == null && cy7Var8.g.equals(str2)) {
                this.N = null;
                this.H = cy7Var7;
            }
            this.b.add(cy7Var7);
        }
        if (getMediaDataController().A0.f && this.H == null) {
            this.H = cy7Var4;
            this.I = true;
        }
        j0();
        j0();
        return this.fragmentView;
    }

    public final void d0(cy7 cy7Var) {
        int i = cy7Var.c;
        SparseArray sparseArray = this.J;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(cy7Var.c);
        } else if (!cy7Var.a) {
            return;
        } else {
            sparseArray.put(cy7Var.c, cy7Var);
        }
        i0();
        wy0 wy0Var = this.e;
        wy0Var.m(0, ((ey7) wy0Var.d).h);
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == ov7.j5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((cy7) arrayList.get(i3)).d), (cy7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().A0.e.size(); i4++) {
                pv9 pv9Var = (pv9) getMediaDataController().A0.e.get(i4);
                cy7 cy7Var = new cy7();
                cy7 cy7Var2 = (cy7) hashMap.get(Integer.valueOf(pv9Var.c));
                if (cy7Var2 != null) {
                    if (cy7Var2 == this.H) {
                        this.H = cy7Var;
                    }
                    cy7Var.c = cy7Var2.c;
                } else {
                    int i5 = this.G;
                    this.G = i5 + 1;
                    cy7Var.c = i5;
                }
                cy7Var.a = true;
                cy7Var.d = pv9Var.c;
                TLRPC.Document document3 = pv9Var.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    cy7Var.f = name;
                } else {
                    name = new File(pv9Var.b).getName();
                    cy7Var.f = name;
                }
                TLRPC.Document document4 = pv9Var.a;
                cy7Var.e = document4;
                cy7Var.f = h0(document4, name);
                cy7Var.g = pv9Var.b;
                cy7 cy7Var3 = this.N;
                if (cy7Var3 != null && (document = cy7Var3.e) != null && (document2 = pv9Var.a) != null && document.id == document2.id) {
                    this.N = null;
                    this.H = cy7Var;
                }
                arrayList.add(cy7Var);
            }
            j0();
            this.e.f();
            if (getMediaDataController().A0.f && this.H == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.N = null;
                    this.H = (cy7) arrayList2.get(0);
                }
            }
        }
    }

    public final void e0() {
        this.J.clear();
        wy0 wy0Var = this.e;
        wy0Var.m(0, ((ey7) wy0Var.d).h);
        i0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r11.exists() == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f0(Context context, View view, int i) {
        ey7 ey7Var;
        Context context2;
        File file;
        if (i == this.s) {
            ey7Var = this;
            context2 = context;
            b32 b32Var = new b32(context2, ey7Var, false, false, true, this.f);
            ey7Var.O = b32Var;
            b32Var.O0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v2.setText(fi6.M0(2131752080, null));
            ey7Var.O.v0();
            ey7Var.O.show();
        } else {
            ey7Var = this;
            context2 = context;
        }
        if (view instanceof dy7) {
            dy7 dy7Var = (dy7) view;
            if (ey7Var.simpleActionBar.M() || dy7Var.e == null) {
                ey7Var.d0(dy7Var.e);
                return;
            }
            Ringtone ringtone = ey7Var.P;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                cy7 cy7Var = dy7Var.e;
                if (cy7Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    ey7Var.P = ringtone2;
                    ringtone2.play();
                } else {
                    String str = cy7Var.g;
                    if (str != null && !cy7Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(dy7Var.e.g));
                        ringtone3.setStreamType(4);
                        ey7Var.P = ringtone3;
                        ringtone3.play();
                    } else if (cy7Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(dy7Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            uf4 fileLoader = ey7Var.getFileLoader();
                            TLRPC.Document document = dy7Var.e.e;
                            fileLoader.getClass();
                            file = uf4.K(document);
                        }
                        if (file == null || !file.exists()) {
                            uf4 fileLoader2 = ey7Var.getFileLoader();
                            TLRPC.Document document2 = dy7Var.e.e;
                            fileLoader2.Z(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            ey7Var.P = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            ey7Var.N = null;
            ey7Var.H = dy7Var.e;
            ey7Var.I = true;
            wy0 wy0Var = ey7Var.e;
            wy0Var.m(0, ((ey7) wy0Var.d).h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rxb getResourceProvider() {
        return this.f;
    }

    public final void i0() {
        SparseArray sparseArray = this.J;
        int size = sparseArray.size();
        yua yuaVar = this.simpleActionBar;
        if (size <= 0) {
            yuaVar.L();
        } else {
            yuaVar.Y(sparseArray.size(), this.simpleActionBar.M());
            this.simpleActionBar.f0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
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

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().o2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(ov7.j5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.O == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = ov7.j5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String U0 = bm.U0(intent.getData());
            if (U0 != null) {
                if (U0.startsWith("content://")) {
                    U0 = MediaController.p(-1L, intent.getData(), "mp3");
                }
                if (this.O.v1.e0(new File(U0))) {
                    getMediaDataController().o2(U0);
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
                    uri2 = MediaController.p(-1L, uri, "mp3");
                }
                if (this.O.v1.e0(new File(uri2))) {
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
            String p = mx7.p(j, this.Q, false);
            str2 = o40.j("sound_document_id_", p);
            str = o40.j("sound_path_", p);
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
                    im4.j("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        cy7 cy7Var = new cy7();
        this.N = cy7Var;
        if (j2 != 0) {
            cy7Var.e = new TLRPC.TL_document();
            this.N.e.id = j2;
        } else {
            cy7Var.g = string;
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
            str = "sound_" + mx7.p(this.L, this.Q, false);
            str2 = "sound_path_" + mx7.p(this.L, this.Q, false);
            str3 = "sound_document_id_" + mx7.p(this.L, this.Q, false);
            edit.putBoolean("sound_enabled_" + mx7.p(this.L, this.Q, false), true);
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
                im4.j("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        cy7 cy7Var = this.H;
        if (cy7Var.a && (document = cy7Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.H.f);
            edit.putString(str2, "NoSound");
        } else if (cy7Var.g != null) {
            edit.putString(str, cy7Var.f);
            edit.putString(str2, this.H.g);
            edit.remove(str3);
        } else if (cy7Var.b) {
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
            getNotificationCenter().k(ov7.h0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, ov7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, ov7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        rxb rxbVar = this.f;
        try {
            int u0 = vxb.u0(vxb.H6, rxbVar);
            int u02 = vxb.u0(vxb.e7, rxbVar);
            if (this.d != null) {
                if (u0 == this.R && u02 == this.S) {
                    return;
                }
                this.R = u0;
                this.S = u02;
                for (int i = 0; i < this.d.getChildCount(); i++) {
                    g0(this.d.getChildAt(i), u0, u02);
                }
                for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                    g0(this.d.R(i2), u0, u02);
                }
                for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                    g0(this.d.Y(i3), u0, u02);
                }
                for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                    g0(this.d.Q(i4), u0, u02);
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // x42
    public final void T() {
    }

    @Override // x42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
