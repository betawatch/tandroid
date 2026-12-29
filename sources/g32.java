// default package

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Paint;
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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g32 extends k22 implements ax7, lc4 {
    public int A0;
    public boolean B0;
    public final fo0 M;
    public final FrameLayout N;
    public final o22 O;
    public final xa P;
    public final u22 Q;
    public final dn3 R;
    public String S;
    public int T;
    public boolean U;
    public boolean V;
    public ArrayList W;
    public final HashSet a0;
    public final hk7 b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public d32 f0;
    public dc7 g0;
    public final boolean h0;
    public final byte i0;
    public final byte j0;
    public final x22 k0;
    public int l0;
    public int m0;
    public String n0;
    public boolean o0;
    public final x22 p0;
    public int q0;
    public boolean r0;
    public int s0;
    public String t0;
    public final x22 u0;
    public boolean v0;
    public k2d w0;
    public boolean x0;
    public boolean y0;
    public String z0;

    /* JADX WARN: Type inference failed for: r0v7, types: [x22] */
    /* JADX WARN: Type inference failed for: r3v1, types: [x22] */
    /* JADX WARN: Type inference failed for: r3v2, types: [x22] */
    public g32(w22 w22Var, ule uleVar, Context context) {
        super(w22Var, uleVar, context);
        ViewGroup viewGroup;
        this.M = new fo0(0, this, i63.h, 380L, false);
        this.T = -1;
        this.W = new ArrayList();
        this.a0 = new HashSet();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        final byte b = 1;
        this.h0 = true;
        final byte b2 = 2;
        this.i0 = (byte) 2;
        final byte b3 = 3;
        this.j0 = (byte) 3;
        final byte b4 = 0;
        this.k0 = new Runnable(this) { // from class: x22
            public final /* synthetic */ g32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b4) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        g32 g32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    sv6 sv6Var = new sv6();
                                    query.getInt(0);
                                    sv6Var.a = query.getString(1);
                                    sv6Var.b = query.getString(2);
                                    sv6Var.d = query.getString(3);
                                    sv6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(sv6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new llc();
                                    llc llcVar = new llc();
                                    tL_message.from_id = llcVar;
                                    ukc ukcVar = tL_message.peer_id;
                                    long e = t9f.h(g32Var.d.Q2).e();
                                    llcVar.user_id = e;
                                    ukcVar.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = sv6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = pg4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = sv6Var.c;
                                    tL_documentAttributeAudio.title = sv6Var.b;
                                    tL_documentAttributeAudio.performer = sv6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    x0c x0cVar = new x0c();
                                    x0cVar.file_name = file.getName();
                                    tL_message.media.document.attributes.add(x0cVar);
                                    sv6Var.e = new dc7(g32Var.d.Q2, tL_message, false, true);
                                    h20 a = h20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = nm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            sv6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            sv6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(sv6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                        nm.h3(new bz1(g32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        g32 g32Var2 = this.b;
                        g32Var2.d0();
                        g32Var2.Q.invalidate();
                        g32Var2.d.q1(g32Var2, 0);
                        return;
                }
            }
        };
        this.m0 = -1;
        this.p0 = new Runnable(this) { // from class: x22
            public final /* synthetic */ g32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b2) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        g32 g32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    sv6 sv6Var = new sv6();
                                    query.getInt(0);
                                    sv6Var.a = query.getString(1);
                                    sv6Var.b = query.getString(2);
                                    sv6Var.d = query.getString(3);
                                    sv6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(sv6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new llc();
                                    llc llcVar = new llc();
                                    tL_message.from_id = llcVar;
                                    ukc ukcVar = tL_message.peer_id;
                                    long e = t9f.h(g32Var.d.Q2).e();
                                    llcVar.user_id = e;
                                    ukcVar.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = sv6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = pg4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = sv6Var.c;
                                    tL_documentAttributeAudio.title = sv6Var.b;
                                    tL_documentAttributeAudio.performer = sv6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    x0c x0cVar = new x0c();
                                    x0cVar.file_name = file.getName();
                                    tL_message.media.document.attributes.add(x0cVar);
                                    sv6Var.e = new dc7(g32Var.d.Q2, tL_message, false, true);
                                    h20 a = h20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = nm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            sv6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            sv6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(sv6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                        nm.h3(new bz1(g32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        g32 g32Var2 = this.b;
                        g32Var2.d0();
                        g32Var2.Q.invalidate();
                        g32Var2.d.q1(g32Var2, 0);
                        return;
                }
            }
        };
        this.s0 = -1;
        this.u0 = new Runnable(this) { // from class: x22
            public final /* synthetic */ g32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b3) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        g32 g32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    sv6 sv6Var = new sv6();
                                    query.getInt(0);
                                    sv6Var.a = query.getString(1);
                                    sv6Var.b = query.getString(2);
                                    sv6Var.d = query.getString(3);
                                    sv6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(sv6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new llc();
                                    llc llcVar = new llc();
                                    tL_message.from_id = llcVar;
                                    ukc ukcVar = tL_message.peer_id;
                                    long e = t9f.h(g32Var.d.Q2).e();
                                    llcVar.user_id = e;
                                    ukcVar.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = sv6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = pg4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = sv6Var.c;
                                    tL_documentAttributeAudio.title = sv6Var.b;
                                    tL_documentAttributeAudio.performer = sv6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    x0c x0cVar = new x0c();
                                    x0cVar.file_name = file.getName();
                                    tL_message.media.document.attributes.add(x0cVar);
                                    sv6Var.e = new dc7(g32Var.d.Q2, tL_message, false, true);
                                    h20 a = h20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = nm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            sv6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            sv6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(sv6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                        nm.h3(new bz1(g32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        g32 g32Var2 = this.b;
                        g32Var2.d0();
                        g32Var2.Q.invalidate();
                        g32Var2.d.q1(g32Var2, 0);
                        return;
                }
            }
        };
        this.A0 = -1000000000;
        ex7.f(this.d.Q2).b(this, ex7.h2);
        ex7.f(this.d.Q2).b(this, ex7.j2);
        ex7.f(this.d.Q2).b(this, ex7.i2);
        ex7.f(this.d.Q2).b(this, ex7.a4);
        this.V = true;
        Utilities.e.b(new Runnable(this) { // from class: x22
            public final /* synthetic */ g32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        g32 g32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    sv6 sv6Var = new sv6();
                                    query.getInt(0);
                                    sv6Var.a = query.getString(1);
                                    sv6Var.b = query.getString(2);
                                    sv6Var.d = query.getString(3);
                                    sv6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(sv6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new llc();
                                    llc llcVar = new llc();
                                    tL_message.from_id = llcVar;
                                    ukc ukcVar = tL_message.peer_id;
                                    long e = t9f.h(g32Var.d.Q2).e();
                                    llcVar.user_id = e;
                                    ukcVar.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = sv6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = pg4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = sv6Var.c;
                                    tL_documentAttributeAudio.title = sv6Var.b;
                                    tL_documentAttributeAudio.performer = sv6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    x0c x0cVar = new x0c();
                                    x0cVar.file_name = file.getName();
                                    tL_message.media.document.attributes.add(x0cVar);
                                    sv6Var.e = new dc7(g32Var.d.Q2, tL_message, false, true);
                                    h20 a = h20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = nm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            sv6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            sv6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(sv6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                        nm.h3(new bz1(g32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        g32 g32Var2 = this.b;
                        g32Var2.d0();
                        g32Var2.Q.invalidate();
                        g32Var2.d.q1(g32Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        o22 o22Var = new o22(this.d, uleVar, context);
        this.O = o22Var;
        u22 u22Var = new u22(context, this.d, new a32(this));
        this.Q = u22Var;
        o22Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        o22Var.r.addTextChangedListener(new u(this, (byte) 9));
        o22Var.r.setHint(fj6.M0(2131745269, null));
        frameLayout.addView(u22Var, euh.g());
        FrameLayout.LayoutParams d = euh.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(o22Var, d);
        dn3 dn3Var = new dn3(context);
        this.R = dn3Var;
        dn3Var.setPadding(nm.M(11.0f), nm.M(21.0f), nm.M(11.0f), nm.M(21.0f));
        final byte b5 = 4;
        dn3Var.setOnAnimatedHeightChangedListener(new Runnable(this) { // from class: x22
            public final /* synthetic */ g32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b5) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        g32 g32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    sv6 sv6Var = new sv6();
                                    query.getInt(0);
                                    sv6Var.a = query.getString(1);
                                    sv6Var.b = query.getString(2);
                                    sv6Var.d = query.getString(3);
                                    sv6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(sv6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new llc();
                                    llc llcVar = new llc();
                                    tL_message.from_id = llcVar;
                                    ukc ukcVar = tL_message.peer_id;
                                    long e = t9f.h(g32Var.d.Q2).e();
                                    llcVar.user_id = e;
                                    ukcVar.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = sv6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = pg4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = sv6Var.c;
                                    tL_documentAttributeAudio.title = sv6Var.b;
                                    tL_documentAttributeAudio.performer = sv6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    x0c x0cVar = new x0c();
                                    x0cVar.file_name = file.getName();
                                    tL_message.media.document.attributes.add(x0cVar);
                                    sv6Var.e = new dc7(g32Var.d.Q2, tL_message, false, true);
                                    h20 a = h20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = nm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            sv6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            sv6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(sv6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                        nm.h3(new bz1(g32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        g32 g32Var2 = this.b;
                        g32Var2.d0();
                        g32Var2.Q.invalidate();
                        g32Var2.d.q1(g32Var2, 0);
                        return;
                }
            }
        });
        if (w22Var.n1 != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            dn3Var.addView(frameLayout2);
            dn3Var.j(frameLayout2, true, false);
            FragmentContextView c32Var = new c32(this, context, w22Var.n1, frameLayout, uleVar, frameLayout2);
            viewGroup = frameLayout;
            frameLayout2.addView(c32Var);
            dn3Var.setCallFragmentContextView(c32Var);
        } else {
            viewGroup = frameLayout;
        }
        FrameLayout.LayoutParams d2 = euh.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = y69.v(27.0f, this.d.W.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        viewGroup.addView(dn3Var, d2);
        xa xaVar = new xa(this, context, w22Var.Q2, new d(this, (byte) 27), new a32(this), new a32(this), uleVar);
        this.P = xaVar;
        xaVar.j3.r = false;
        xaVar.z1();
        setBlur3Capture(xaVar);
        this.r = true;
        this.n = true;
        xaVar.setClipToPadding(false);
        xaVar.setHorizontalScrollBarEnabled(false);
        xaVar.setVerticalScrollBarEnabled(false);
        addView(xaVar, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ane.l(xaVar, 21, yle.u5, uleVar);
        xaVar.setOnScrollListener(new x(this, (byte) 18));
        addView(viewGroup, euh.e(-1, ex7.d3, 51));
        xaVar.j3.O(false);
        d0();
        int i = this.d.Q2;
        this.b0 = new hk7(i, t9f.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        w22 w22Var = this.d;
        if (w22Var.K1 == this || w22Var.L1 == this) {
            w22Var.M = z;
        }
    }

    @Override // k22
    public final void B() {
        this.a0.clear();
    }

    @Override // k22
    public final void C() {
        if (this.g0 != null && MediaController.x().H(this.g0)) {
            MediaController.x().k(true, true);
        }
        this.g0 = null;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            this.Q.setFadeAlpha(f);
        }
    }

    @Override // k22
    public final void M(int i, int i2) {
        this.l0 = i2;
        d0();
    }

    @Override // k22
    public final void T(k22 k22Var) {
        f0();
        this.b0.b();
        xa xaVar = this.P;
        xaVar.i3.g1(0, 0);
        xaVar.j3.O(false);
    }

    @Override // k22
    public final void W() {
        this.P.E0(0);
    }

    @Override // k22
    public final boolean X(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        HashSet hashSet = this.a0;
        if (hashSet.size() == 0 || this.f0 == null || this.U) {
            return false;
        }
        this.U = true;
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((sv6) it.next()).e);
        }
        w22 w22Var = this.d;
        return qk.Y(w22Var.Q2, w22Var.k0(), w22Var.f0() + arrayList.size(), new ubf() { // from class: b32
            @Override // ubf
            public final void a(Object obj) {
                g32 g32Var = g32.this;
                d32 d32Var = g32Var.f0;
                w22 w22Var2 = g32Var.d;
                d32Var.d(arrayList, w22Var2.j0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                w22Var2.W(true);
            }
        }, 0L);
    }

    @Override // k22
    public final boolean a0() {
        return false;
    }

    public final void d0() {
        int i;
        w22 w22Var = this.d;
        if (w22Var.B2.J() > nm.M(20.0f)) {
            i = nm.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = w22Var.l();
            int i2 = this.l0;
            i = l ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            setAllowNestedScrollIfShown(true);
        }
        this.P.setPadding(0, (int) (this.R.c(0.0f) + nm.M(56.0f) + i + w22Var.W.c), 0, this.f);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.i2;
        int i4 = ex7.j2;
        xa xaVar = this.P;
        int i5 = ex7.h2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == ex7.a4 && objArr[0] == this.b0 && xaVar != null) {
                xaVar.j3.O(true);
                return;
            }
            return;
        }
        if (i == i5 || i == i3) {
            int childCount = xaVar.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = xaVar.getChildAt(i6);
                if (childAt instanceof yoa) {
                    yoa yoaVar = (yoa) childAt;
                    if (yoaVar.getMessage() != null) {
                        yoaVar.g(false, true);
                    }
                }
            }
            return;
        }
        if (i == i4 && ((dc7) objArr[0]).T == 0) {
            int childCount2 = xaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = xaVar.getChildAt(i7);
                if (childAt2 instanceof yoa) {
                    yoa yoaVar2 = (yoa) childAt2;
                    if (yoaVar2.getMessage() != null) {
                        yoaVar2.g(false, true);
                    }
                }
            }
        }
    }

    public final void e0(v6f v6fVar, View view) {
        if (v6fVar != null) {
            int i = v6fVar.d;
            if (i == this.j0) {
                this.b0.b();
                return;
            } else if (i == this.h0) {
                f0();
                return;
            } else if (i == this.i0) {
                g0();
                return;
            }
        }
        if (view instanceof yoa) {
            yoa yoaVar = (yoa) view;
            sv6 sv6Var = (sv6) yoaVar.getTag();
            w22 w22Var = this.d;
            w22Var.getClass();
            int i2 = 1;
            if (w22Var.L0) {
                this.U = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(sv6Var.e);
                this.f0.d(arrayList, w22Var.j0().getText(), false, 0, 0, 0L, false, 0L);
            } else {
                HashSet hashSet = this.a0;
                if (hashSet.contains(sv6Var)) {
                    hashSet.remove(sv6Var);
                    v6fVar.e = false;
                    yoaVar.e(false, true);
                    i2 = 2;
                } else {
                    if (this.T >= 0) {
                        int size = hashSet.size();
                        int i3 = this.T;
                        if (size >= i3) {
                            String a0 = fj6.a0(null, null, 2131746983, fj6.G(i3, "Files", new Object[0]));
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                            String M0 = fj6.M0(R.string.AppName, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = a0;
                            h50.v(null, 2131747363, alertDialog$Builder, null);
                            return;
                        }
                    }
                    v6fVar.e = true;
                    hashSet.add(sv6Var);
                    yoaVar.e(true, true);
                }
            }
            w22Var.m1(i2);
        }
    }

    public final void f0() {
        nm.r(this.p0);
        String str = this.S;
        byte b = 0;
        if (str != null && str.length() > 0 && this.S.length() < 3) {
            if (this.o0) {
                this.o0 = false;
                h0();
                return;
            }
            return;
        }
        boolean equals = TextUtils.equals(this.n0, this.S);
        ArrayList arrayList = this.d0;
        if (!equals) {
            arrayList.clear();
            this.q0 = 0;
            this.r0 = false;
        }
        if (!arrayList.isEmpty() && !this.r0) {
            if (this.o0) {
                this.o0 = false;
                h0();
                return;
            }
            return;
        }
        int i = this.d.Q2;
        mk7 w1 = mk7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.m0;
        byte b2 = 1;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.m0 = -1;
        }
        n5e n5eVar = new n5e();
        n5eVar.filter = new wic();
        String str2 = this.S;
        this.n0 = str2;
        if (str2 == null) {
            str2 = "";
        }
        n5eVar.q = str2;
        n5eVar.limit = arrayList.isEmpty() ? 3 : 15;
        if (arrayList.size() > 0) {
            dc7 dc7Var = ((sv6) h50.g(1, arrayList)).e;
            n5eVar.offset_id = dc7Var.j1();
            n5eVar.offset_rate = this.q0;
            n5eVar.offset_peer = w1.n1(dc7.G1(dc7Var.k.peer_id));
        } else {
            n5eVar.offset_rate = 0;
            n5eVar.offset_id = 0;
            n5eVar.offset_peer = new o8c();
        }
        this.m0 = connectionsManager.sendRequestTyped(n5eVar, new lc(b), new z22(this, w1, i, b2));
        h0();
    }

    public final void g0() {
        String str;
        nm.r(this.u0);
        byte b = 0;
        if (TextUtils.isEmpty(this.S) || this.S.length() < 3) {
            if (this.B0) {
                this.B0 = false;
                h0();
                return;
            }
            return;
        }
        if (!TextUtils.equals(this.t0, this.S)) {
            this.e0.clear();
            this.v0 = false;
        }
        int i = this.d.Q2;
        mk7 w1 = mk7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.s0;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.s0 = -1;
        }
        String str2 = (String) w1.r4.X.g;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        k2d k2dVar = this.w0;
        if (k2dVar == null) {
            TLObject g2 = w1.g2(str2);
            k2dVar = g2 instanceof k2d ? (k2d) g2 : null;
            this.w0 = k2dVar;
        }
        if (k2dVar == null) {
            if (this.x0 || this.y0) {
                return;
            }
            this.x0 = true;
            w1.e2().a(str2, null, new ox1(this, w1, (byte) 5));
            return;
        }
        k2d f = t9f.h(i).f();
        r1e r1eVar = new r1e();
        r1eVar.bot = w1.u1(this.w0);
        r1eVar.peer = mk7.q1(f);
        if (this.e0.isEmpty() || (str = this.z0) == null) {
            str = "";
        }
        r1eVar.offset = str;
        String str3 = this.S;
        String str4 = str3 != null ? str3 : "";
        this.t0 = str4;
        r1eVar.query = str4;
        this.s0 = connectionsManager.sendRequestTyped(r1eVar, new lc(b), new z22(this, w1, i, b));
        h0();
    }

    @Override // k22
    public int getCurrentItemTop() {
        xa xaVar = this.P;
        if (xaVar.getChildCount() > 0) {
            boolean z = false;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < xaVar.getChildCount(); i2++) {
                View childAt = xaVar.getChildAt(i2);
                int U = RecyclerView.U(childAt);
                if (U == 0) {
                    z = true;
                }
                if (U >= 0 && childAt.getTop() < i) {
                    i = childAt.getTop();
                }
            }
            if (i != Integer.MAX_VALUE) {
                int M = (((i - nm.M(56.0f)) - ((int) this.R.c(0.0f))) - this.d.W.c) - nm.M(8.0f);
                int i3 = (M <= 0 || !z) ? 0 : M;
                fo0 fo0Var = this.M;
                if (M < 0 || !z) {
                    fo0Var.a(true, true);
                    M = i3;
                } else {
                    fo0Var.a(false, true);
                }
                this.N.setTranslationY(M);
                return nm.M(12.0f) + M;
            }
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // k22
    public int getFirstOffset() {
        return nm.M(4.0f) + getListTopPadding();
    }

    @Override // k22
    public int getListTopPadding() {
        return (this.P.getPaddingTop() - nm.M(56.0f)) - ((int) this.R.c(0.0f));
    }

    public ArrayList<dc7> getSelected() {
        ArrayList<dc7> arrayList = new ArrayList<>();
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            arrayList.add(((sv6) it.next()).e);
        }
        return arrayList;
    }

    @Override // k22
    public int getSelectedItemsCount() {
        return this.a0.size();
    }

    @Override // k22
    public ArrayList<cne> getThemeDescriptions() {
        ArrayList<cne> arrayList = new ArrayList<>();
        int i = yle.u5;
        xa xaVar = this.P;
        arrayList.add(new cne(xaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(xaVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.c6));
        arrayList.add(new cne(xaVar, 0, new Class[]{View.class}, yle.h0, (Drawable[]) null, (bne) null, yle.X6));
        arrayList.add(new cne(xaVar, TLObject.FLAG_13, new Class[]{yoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.c7));
        arrayList.add(new cne(xaVar, TLObject.FLAG_14, new Class[]{yoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.e7));
        arrayList.add(new cne(xaVar, 4, new Class[]{yoa.class}, yle.Z2, (Drawable[]) null, (bne) null, yle.A6));
        arrayList.add(new cne(xaVar, 4, new Class[]{yoa.class}, yle.a3, (Drawable[]) null, (bne) null, yle.t6));
        return arrayList;
    }

    public final void h0() {
        x22 x22Var = this.k0;
        nm.r(x22Var);
        nm.h3(x22Var);
    }

    @Override // k22
    public final boolean s() {
        return this.O.h();
    }

    public void setDelegate(d32 d32Var) {
        this.f0 = d32Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.T = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(kn0 kn0Var) {
        ule uleVar = this.c;
        o22 o22Var = this.O;
        if (o22Var != null) {
            o22Var.setupBlurredBackground(kn0Var.c(o22Var, awg.o(uleVar), false));
        }
        dn3 dn3Var = this.R;
        if (dn3Var != null) {
            in0 c = kn0Var.c(dn3Var, awg.o(uleVar), false);
            c.s(nm.M(24.0f));
            c.r(nm.M(7.0f));
            dn3Var.setBlurredBackground(c);
        }
    }

    @Override // k22
    public final void w() {
        C();
        w22 w22Var = this.d;
        ex7.f(w22Var.Q2).n(this, ex7.h2);
        int i = w22Var.Q2;
        ex7.f(i).n(this, ex7.j2);
        ex7.f(i).n(this, ex7.i2);
        ex7.f(i).n(this, ex7.a4);
    }

    @Override // k22
    public final boolean x() {
        if (this.g0 == null || !MediaController.x().H(this.g0)) {
            return false;
        }
        MediaController.x().k(true, true);
        return false;
    }

    @Override // k22
    public final void u() {
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
