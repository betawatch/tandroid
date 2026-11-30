// default package

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c22 extends k12 implements ap7, b94 {
    public String E;
    public int F;
    public boolean G;
    public boolean H;
    public ArrayList I;
    public final HashSet J;
    public final xd7 K;
    public final ArrayList L;
    public final ArrayList M;
    public final ArrayList N;
    public z12 O;
    public y57 P;
    public final boolean Q;
    public final byte R;
    public final byte S;
    public final t12 T;
    public int U;
    public int V;
    public String W;
    public boolean a0;
    public final t12 b0;
    public int c0;
    public boolean d0;
    public int e0;
    public String f0;
    public final t12 g0;
    public boolean h0;
    public TLRPC.User i0;
    public boolean j0;
    public boolean k0;
    public String l0;
    public int m0;
    public final fm0 n;
    public boolean n0;
    public final FrameLayout r;
    public final o12 s;
    public final va w;
    public final r12 x;
    public final gk3 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [t12] */
    /* JADX WARN: Type inference failed for: r3v2, types: [t12] */
    /* JADX WARN: Type inference failed for: r3v3, types: [t12] */
    public c22(s12 s12Var, kqb kqbVar, Context context) {
        super(s12Var, kqbVar, context);
        ViewGroup viewGroup;
        this.n = new fm0(0, this, t43.h, 380L, false);
        this.F = -1;
        this.I = new ArrayList();
        this.J = new HashSet();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new ArrayList();
        final byte b = 1;
        this.Q = true;
        final byte b2 = 2;
        this.R = (byte) 2;
        final byte b3 = 3;
        this.S = (byte) 3;
        final byte b4 = 0;
        this.T = new Runnable(this) { // from class: t12
            public final /* synthetic */ c22 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b4) {
                    case 0:
                        va vaVar = this.b.w;
                        int i = -1;
                        boolean canScrollVertically = vaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < vaVar.getChildCount()) {
                                View childAt = vaVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        vaVar.g3.O(true);
                        if (!canScrollVertically) {
                            vaVar.f3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                vaVar.f3.g1(i, i2 - vaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        this.b.Q();
                        return;
                    case 2:
                        this.b.R();
                        return;
                    case 3:
                        c22 c22Var = this.b;
                        c22Var.O();
                        c22Var.b.I1(c22Var, 0);
                        return;
                    default:
                        c22 c22Var2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    ip6 ip6Var = new ip6();
                                    query.getInt(0);
                                    ip6Var.a = query.getString(1);
                                    ip6Var.b = query.getString(2);
                                    ip6Var.d = query.getString(3);
                                    ip6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(ip6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = pdc.h(c22Var2.b.G3).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = ip6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String E = tc4.E(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (E.length() <= 0) {
                                        E = "mp3";
                                    }
                                    sb.append(E);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = ip6Var.c;
                                    tL_documentAttributeAudio.title = ip6Var.b;
                                    tL_documentAttributeAudio.performer = ip6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    ip6Var.e = new y57(c22Var2.b.G3, tL_message, false, true);
                                    g00 a = g00.a(file);
                                    if (a != null && a.o != null) {
                                        int M = gl.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            ip6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            ip6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(ip6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                        }
                        gl.d3(new gy1(c22Var2, arrayList, (byte) 9));
                        return;
                }
            }
        };
        this.V = -1;
        this.b0 = new Runnable(this) { // from class: t12
            public final /* synthetic */ c22 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        va vaVar = this.b.w;
                        int i = -1;
                        boolean canScrollVertically = vaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < vaVar.getChildCount()) {
                                View childAt = vaVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        vaVar.g3.O(true);
                        if (!canScrollVertically) {
                            vaVar.f3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                vaVar.f3.g1(i, i2 - vaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        this.b.Q();
                        return;
                    case 2:
                        this.b.R();
                        return;
                    case 3:
                        c22 c22Var = this.b;
                        c22Var.O();
                        c22Var.b.I1(c22Var, 0);
                        return;
                    default:
                        c22 c22Var2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    ip6 ip6Var = new ip6();
                                    query.getInt(0);
                                    ip6Var.a = query.getString(1);
                                    ip6Var.b = query.getString(2);
                                    ip6Var.d = query.getString(3);
                                    ip6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(ip6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = pdc.h(c22Var2.b.G3).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = ip6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String E = tc4.E(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (E.length() <= 0) {
                                        E = "mp3";
                                    }
                                    sb.append(E);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = ip6Var.c;
                                    tL_documentAttributeAudio.title = ip6Var.b;
                                    tL_documentAttributeAudio.performer = ip6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    ip6Var.e = new y57(c22Var2.b.G3, tL_message, false, true);
                                    g00 a = g00.a(file);
                                    if (a != null && a.o != null) {
                                        int M = gl.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            ip6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            ip6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(ip6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                        }
                        gl.d3(new gy1(c22Var2, arrayList, (byte) 9));
                        return;
                }
            }
        };
        this.e0 = -1;
        this.g0 = new Runnable(this) { // from class: t12
            public final /* synthetic */ c22 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b2) {
                    case 0:
                        va vaVar = this.b.w;
                        int i = -1;
                        boolean canScrollVertically = vaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < vaVar.getChildCount()) {
                                View childAt = vaVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        vaVar.g3.O(true);
                        if (!canScrollVertically) {
                            vaVar.f3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                vaVar.f3.g1(i, i2 - vaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        this.b.Q();
                        return;
                    case 2:
                        this.b.R();
                        return;
                    case 3:
                        c22 c22Var = this.b;
                        c22Var.O();
                        c22Var.b.I1(c22Var, 0);
                        return;
                    default:
                        c22 c22Var2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    ip6 ip6Var = new ip6();
                                    query.getInt(0);
                                    ip6Var.a = query.getString(1);
                                    ip6Var.b = query.getString(2);
                                    ip6Var.d = query.getString(3);
                                    ip6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(ip6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = pdc.h(c22Var2.b.G3).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = ip6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String E = tc4.E(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (E.length() <= 0) {
                                        E = "mp3";
                                    }
                                    sb.append(E);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = ip6Var.c;
                                    tL_documentAttributeAudio.title = ip6Var.b;
                                    tL_documentAttributeAudio.performer = ip6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    ip6Var.e = new y57(c22Var2.b.G3, tL_message, false, true);
                                    g00 a = g00.a(file);
                                    if (a != null && a.o != null) {
                                        int M = gl.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            ip6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            ip6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(ip6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                        }
                        gl.d3(new gy1(c22Var2, arrayList, (byte) 9));
                        return;
                }
            }
        };
        this.m0 = -1000000000;
        ep7.f(this.b.G3).b(this, ep7.f2);
        ep7.f(this.b.G3).b(this, ep7.h2);
        ep7.f(this.b.G3).b(this, ep7.g2);
        ep7.f(this.b.G3).b(this, ep7.W3);
        this.H = true;
        final byte b5 = 4;
        Utilities.e.c(new Runnable(this) { // from class: t12
            public final /* synthetic */ c22 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b5) {
                    case 0:
                        va vaVar = this.b.w;
                        int i = -1;
                        boolean canScrollVertically = vaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < vaVar.getChildCount()) {
                                View childAt = vaVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        vaVar.g3.O(true);
                        if (!canScrollVertically) {
                            vaVar.f3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                vaVar.f3.g1(i, i2 - vaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        this.b.Q();
                        return;
                    case 2:
                        this.b.R();
                        return;
                    case 3:
                        c22 c22Var = this.b;
                        c22Var.O();
                        c22Var.b.I1(c22Var, 0);
                        return;
                    default:
                        c22 c22Var2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    ip6 ip6Var = new ip6();
                                    query.getInt(0);
                                    ip6Var.a = query.getString(1);
                                    ip6Var.b = query.getString(2);
                                    ip6Var.d = query.getString(3);
                                    ip6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(ip6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = pdc.h(c22Var2.b.G3).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = ip6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String E = tc4.E(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (E.length() <= 0) {
                                        E = "mp3";
                                    }
                                    sb.append(E);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = ip6Var.c;
                                    tL_documentAttributeAudio.title = ip6Var.b;
                                    tL_documentAttributeAudio.performer = ip6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    ip6Var.e = new y57(c22Var2.b.G3, tL_message, false, true);
                                    g00 a = g00.a(file);
                                    if (a != null && a.o != null) {
                                        int M = gl.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            ip6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            ip6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(ip6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                        }
                        gl.d3(new gy1(c22Var2, arrayList, (byte) 9));
                        return;
                }
            }
        });
        r12 r12Var = new r12(pqb.d6, kqbVar, context);
        this.x = r12Var;
        r12Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        o12 o12Var = new o12(this.b, kqbVar, context);
        this.s = o12Var;
        o12Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        o12Var.r.addTextChangedListener(new b7(this, (byte) 7));
        o12Var.r.setHint(sc6.M0(2131745460, null));
        frameLayout.addView(r12Var, que.g());
        FrameLayout.LayoutParams d = que.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += gl.m;
        frameLayout.addView(o12Var, d);
        gk3 gk3Var = new gk3(context);
        this.y = gk3Var;
        gk3Var.setPadding(gl.M(11.0f), gl.M(21.0f), gl.M(11.0f), gl.M(21.0f));
        gk3Var.setOnAnimatedHeightChangedListener(new Runnable(this) { // from class: t12
            public final /* synthetic */ c22 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b3) {
                    case 0:
                        va vaVar = this.b.w;
                        int i = -1;
                        boolean canScrollVertically = vaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < vaVar.getChildCount()) {
                                View childAt = vaVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        vaVar.g3.O(true);
                        if (!canScrollVertically) {
                            vaVar.f3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                vaVar.f3.g1(i, i2 - vaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        this.b.Q();
                        return;
                    case 2:
                        this.b.R();
                        return;
                    case 3:
                        c22 c22Var = this.b;
                        c22Var.O();
                        c22Var.b.I1(c22Var, 0);
                        return;
                    default:
                        c22 c22Var2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    ip6 ip6Var = new ip6();
                                    query.getInt(0);
                                    ip6Var.a = query.getString(1);
                                    ip6Var.b = query.getString(2);
                                    ip6Var.d = query.getString(3);
                                    ip6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(ip6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = pdc.h(c22Var2.b.G3).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = ip6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String E = tc4.E(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (E.length() <= 0) {
                                        E = "mp3";
                                    }
                                    sb.append(E);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = ip6Var.c;
                                    tL_documentAttributeAudio.title = ip6Var.b;
                                    tL_documentAttributeAudio.performer = ip6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    ip6Var.e = new y57(c22Var2.b.G3, tL_message, false, true);
                                    g00 a = g00.a(file);
                                    if (a != null && a.o != null) {
                                        int M = gl.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            ip6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            ip6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(ip6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                        }
                        gl.d3(new gy1(c22Var2, arrayList, (byte) 9));
                        return;
                }
            }
        });
        if (s12Var.Z1 != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            gk3Var.addView(frameLayout2);
            gk3Var.j(frameLayout2, true, false);
            FragmentContextView y12Var = new y12(this, context, s12Var.Z1, frameLayout, kqbVar, frameLayout2);
            viewGroup = frameLayout;
            frameLayout2.addView(y12Var);
            gk3Var.setCallFragmentContextView(y12Var);
        } else {
            viewGroup = frameLayout;
        }
        FrameLayout.LayoutParams d2 = que.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = ck9.w(27.0f, gl.m, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        viewGroup.addView(gk3Var, d2);
        va vaVar = new va(this, context, s12Var.G3, new c(this, (byte) 27), new w12(this), new w12(this), kqbVar);
        this.w = vaVar;
        vaVar.g3.r = false;
        vaVar.u1();
        setBlur3Capture(vaVar);
        this.d = vaVar;
        this.h = true;
        this.f = true;
        vaVar.setClipToPadding(false);
        vaVar.setHorizontalScrollBarEnabled(false);
        vaVar.setVerticalScrollBarEnabled(false);
        addView(vaVar, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        nrb.l(vaVar, 21, pqb.A5, kqbVar);
        vaVar.setOnScrollListener(new y(this, (byte) 16));
        addView(viewGroup, que.e(-1, ep7.d3, 51));
        vaVar.g3.O(false);
        O();
        int i = this.b.G3;
        this.K = new xd7(i, pdc.h(i).e());
    }

    @Override // k12
    public final void C(int i, int i2) {
        this.U = i2;
        O();
    }

    @Override // k12
    public final void H(k12 k12Var) {
        Q();
        this.K.b();
        va vaVar = this.w;
        vaVar.f3.g1(0, 0);
        vaVar.g3.O(false);
    }

    @Override // k12
    public final void J() {
        this.w.B0(0);
    }

    @Override // k12
    public final boolean L(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        HashSet hashSet = this.J;
        if (hashSet.size() == 0 || this.O == null || this.G) {
            return false;
        }
        this.G = true;
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((ip6) it.next()).e);
        }
        s12 s12Var = this.b;
        return ij.Y(s12Var.G3, s12Var.W0(), s12Var.S0() + arrayList.size(), new gfc() { // from class: x12
            @Override // gfc
            public final void a(Object obj) {
                c22 c22Var = c22.this;
                z12 z12Var = c22Var.O;
                s12 s12Var2 = c22Var.b;
                z12Var.d(arrayList, s12Var2.V0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                s12Var2.a(true);
            }
        }, 0L);
    }

    public final void O() {
        int i;
        s12 s12Var = this.b;
        if (s12Var.o3.Q() > gl.M(20.0f)) {
            i = gl.M(8.0f);
            s12Var.r0 = false;
        } else {
            if (!gl.P1()) {
                Point point = gl.q;
                if (point.x > point.y) {
                    i = (int) (this.U / 3.5f);
                    s12Var.r0 = true;
                }
            }
            i = (this.U / 5) << 1;
            s12Var.r0 = true;
        }
        this.w.setPadding(0, (int) (this.y.c(0.0f) + gl.M(56.0f) + i + gl.m), 0, this.e);
    }

    public final void P(tac tacVar, View view) {
        if (tacVar != null) {
            int i = tacVar.d;
            if (i == this.S) {
                this.K.b();
                return;
            } else if (i == this.Q) {
                Q();
                return;
            } else if (i == this.R) {
                R();
                return;
            }
        }
        if (view instanceof iha) {
            iha ihaVar = (iha) view;
            ip6 ip6Var = (ip6) ihaVar.getTag();
            s12 s12Var = this.b;
            s12Var.getClass();
            int i2 = 1;
            if (s12Var.B1) {
                this.G = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(ip6Var.e);
                this.O.d(arrayList, s12Var.V0().getText(), false, 0, 0, 0L, false, 0L);
            } else {
                HashSet hashSet = this.J;
                if (hashSet.contains(ip6Var)) {
                    hashSet.remove(ip6Var);
                    tacVar.e = false;
                    ihaVar.e(false, true);
                    i2 = 2;
                } else {
                    if (this.F >= 0) {
                        int size = hashSet.size();
                        int i3 = this.F;
                        if (size >= i3) {
                            String a0 = sc6.a0(null, null, 2131747170, sc6.G(i3, "Files", new Object[0]));
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
                            String M0 = sc6.M0(R.string.AppName, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            hdVar.U = a0;
                            b00.u(null, 2131747550, alertDialog$Builder, null);
                            return;
                        }
                    }
                    tacVar.e = true;
                    hashSet.add(ip6Var);
                    ihaVar.e(true, true);
                }
            }
            s12Var.G1(i2);
        }
    }

    public final void Q() {
        gl.r(this.b0);
        String str = this.E;
        byte b = 0;
        if (str != null && str.length() > 0 && this.E.length() < 3) {
            if (this.a0) {
                this.a0 = false;
                S();
                return;
            }
            return;
        }
        boolean equals = TextUtils.equals(this.W, this.E);
        ArrayList arrayList = this.M;
        if (!equals) {
            arrayList.clear();
            this.c0 = 0;
            this.d0 = false;
        }
        if (!arrayList.isEmpty() && !this.d0) {
            if (this.a0) {
                this.a0 = false;
                S();
                return;
            }
            return;
        }
        int i = this.b.G3;
        ce7 s1 = ce7.s1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.V;
        byte b2 = 1;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.V = -1;
        }
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
        tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterMusic();
        String str2 = this.E;
        this.W = str2;
        if (str2 == null) {
            str2 = "";
        }
        tL_messages_searchGlobal.q = str2;
        tL_messages_searchGlobal.limit = arrayList.isEmpty() ? 3 : 15;
        if (arrayList.size() > 0) {
            y57 y57Var = ((ip6) b00.g(1, arrayList)).e;
            tL_messages_searchGlobal.offset_id = y57Var.e1();
            tL_messages_searchGlobal.offset_rate = this.c0;
            tL_messages_searchGlobal.offset_peer = s1.j1(y57.B1(y57Var.k.peer_id));
        } else {
            tL_messages_searchGlobal.offset_rate = 0;
            tL_messages_searchGlobal.offset_id = 0;
            tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        }
        this.V = connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new hc(b), new v12(this, s1, i, b2));
        S();
    }

    public final void R() {
        String str;
        gl.r(this.g0);
        byte b = 0;
        if (TextUtils.isEmpty(this.E) || this.E.length() < 3) {
            if (this.n0) {
                this.n0 = false;
                S();
                return;
            }
            return;
        }
        if (!TextUtils.equals(this.f0, this.E)) {
            this.N.clear();
            this.h0 = false;
        }
        int i = this.b.G3;
        ce7 s1 = ce7.s1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.e0;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.e0 = -1;
        }
        String str2 = s1.l4.Q.f;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        TLRPC.User user = this.i0;
        if (user == null) {
            TLObject c2 = s1.c2(str2);
            user = c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null;
            this.i0 = user;
        }
        if (user == null) {
            if (this.j0 || this.k0) {
                return;
            }
            this.j0 = true;
            s1.a2().a(str2, null, new ux1((Object) this, (Object) s1, (byte) 4));
            return;
        }
        TLRPC.User f = pdc.h(i).f();
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.bot = s1.q1(this.i0);
        tL_messages_getInlineBotResults.peer = ce7.n1(f);
        if (this.N.isEmpty() || (str = this.l0) == null) {
            str = "";
        }
        tL_messages_getInlineBotResults.offset = str;
        String str3 = this.E;
        String str4 = str3 != null ? str3 : "";
        this.f0 = str4;
        tL_messages_getInlineBotResults.query = str4;
        this.e0 = connectionsManager.sendRequestTyped(tL_messages_getInlineBotResults, new hc(b), new v12(this, s1, i, b));
        S();
    }

    public final void S() {
        t12 t12Var = this.T;
        gl.r(t12Var);
        gl.d3(t12Var);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.g2;
        int i4 = ep7.h2;
        va vaVar = this.w;
        int i5 = ep7.f2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == ep7.W3 && objArr[0] == this.K && vaVar != null) {
                vaVar.g3.O(true);
                return;
            }
            return;
        }
        if (i == i5 || i == i3) {
            int childCount = vaVar.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = vaVar.getChildAt(i6);
                if (childAt instanceof iha) {
                    iha ihaVar = (iha) childAt;
                    if (ihaVar.getMessage() != null) {
                        ihaVar.g(false, true);
                    }
                }
            }
            return;
        }
        if (i == i4 && ((y57) objArr[0]).T == 0) {
            int childCount2 = vaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = vaVar.getChildAt(i7);
                if (childAt2 instanceof iha) {
                    iha ihaVar2 = (iha) childAt2;
                    if (ihaVar2.getMessage() != null) {
                        ihaVar2.g(false, true);
                    }
                }
            }
        }
    }

    @Override // k12
    public int getCurrentItemTop() {
        va vaVar = this.w;
        if (vaVar.getChildCount() > 0) {
            boolean z = false;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < vaVar.getChildCount(); i2++) {
                View childAt = vaVar.getChildAt(i2);
                int S = RecyclerView.S(childAt);
                if (S == 0) {
                    z = true;
                }
                if (S >= 0 && childAt.getTop() < i) {
                    i = childAt.getTop();
                }
            }
            if (i != Integer.MAX_VALUE) {
                int M = (((i - gl.M(56.0f)) - ((int) this.y.c(0.0f))) - gl.m) - gl.M(8.0f);
                int i3 = (M <= 0 || !z) ? 0 : M;
                fm0 fm0Var = this.n;
                if (M < 0 || !z) {
                    fm0Var.a(true, true);
                    M = i3;
                } else {
                    fm0Var.a(false, true);
                }
                this.r.setTranslationY(M);
                return gl.M(12.0f) + M;
            }
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // k12
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return (this.w.getPaddingTop() - gl.M(56.0f)) - ((int) this.y.c(0.0f));
    }

    public ArrayList<y57> getSelected() {
        ArrayList<y57> arrayList = new ArrayList<>();
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            arrayList.add(((ip6) it.next()).e);
        }
        return arrayList;
    }

    @Override // k12
    public int getSelectedItemsCount() {
        return this.J.size();
    }

    @Override // k12
    public ArrayList<prb> getThemeDescriptions() {
        ArrayList<prb> arrayList = new ArrayList<>();
        int i = pqb.A5;
        va vaVar = this.w;
        arrayList.add(new prb(vaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(vaVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.i6));
        arrayList.add(new prb(vaVar, 0, new Class[]{View.class}, pqb.j0, (Drawable[]) null, (orb) null, pqb.d7));
        arrayList.add(new prb(vaVar, TLObject.FLAG_13, new Class[]{iha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.i7));
        arrayList.add(new prb(vaVar, TLObject.FLAG_14, new Class[]{iha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.k7));
        arrayList.add(new prb(vaVar, 4, new Class[]{iha.class}, pqb.f3, (Drawable[]) null, (orb) null, pqb.G6));
        arrayList.add(new prb(vaVar, 4, new Class[]{iha.class}, pqb.g3, (Drawable[]) null, (orb) null, pqb.z6));
        return arrayList;
    }

    @Override // k12
    public final void p() {
        v();
        s12 s12Var = this.b;
        ep7.f(s12Var.G3).n(this, ep7.f2);
        int i = s12Var.G3;
        ep7.f(i).n(this, ep7.h2);
        ep7.f(i).n(this, ep7.g2);
        ep7.f(i).n(this, ep7.W3);
    }

    @Override // k12
    public final boolean q() {
        if (this.P == null || !MediaController.z().H(this.P)) {
            return false;
        }
        MediaController.z().l(true, true);
        return false;
    }

    public void setDelegate(z12 z12Var) {
        this.O = z12Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.F = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    public void setupBlurredSearchField(ll0 ll0Var) {
        kqb kqbVar = this.a;
        o12 o12Var = this.s;
        if (o12Var != null) {
            o12Var.setupBlurredBackground(ll0Var.c(o12Var, awd.n(kqbVar), false));
        }
        gk3 gk3Var = this.y;
        if (gk3Var != null) {
            jl0 c = ll0Var.c(gk3Var, awd.n(kqbVar), false);
            c.s(gl.M(24.0f));
            c.r(gl.M(7.0f));
            gk3Var.setBlurredBackground(c);
        }
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            r12 r12Var = this.x;
            r12Var.setAlpha(f);
            r12Var.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    @Override // k12
    public final void u() {
        this.J.clear();
    }

    @Override // k12
    public final void v() {
        if (this.P != null && MediaController.z().H(this.P)) {
            MediaController.z().l(true, true);
        }
        this.P = null;
    }

    @Override // k12
    public final void m(float f) {
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
