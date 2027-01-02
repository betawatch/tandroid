// default package

import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.logging.Level;
import javax.net.ssl.SSLException;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dz1 {
    public int a;
    public int b;
    public int c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public dz1(ul7 ul7Var, ql7 ql7Var, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
        this.m = ul7Var;
        this.d = ql7Var;
        this.f = new BufferedInputStream(inputStream, TLObject.FLAG_13);
        this.e = outputStream;
        this.k = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "127.0.0.1" : inetAddress.getHostAddress().toString();
        if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress()) {
            inetAddress.getHostName().getClass();
        }
        this.i = new HashMap();
    }

    public static void c(String str, HashMap hashMap) {
        String trim;
        String str2;
        StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            int indexOf = nextToken.indexOf(61);
            if (indexOf >= 0) {
                trim = ul7.a(nextToken.substring(0, indexOf)).trim();
                str2 = ul7.a(nextToken.substring(indexOf + 1));
            } else {
                trim = ul7.a(nextToken).trim();
                str2 = "";
            }
            List list = (List) hashMap.get(trim);
            if (list == null) {
                list = new ArrayList();
                hashMap.put(trim, list);
            }
            list.add(str2);
        }
    }

    public static int e(int i, byte[] bArr) {
        int i2;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i) {
                return 0;
            }
            byte b = bArr[i3];
            if (b == 13 && bArr[i4] == 10 && (i2 = i3 + 3) < i && bArr[i3 + 2] == 13 && bArr[i2] == 10) {
                return i3 + 4;
            }
            if (b == 10 && bArr[i4] == 10) {
                return i3 + 2;
            }
            i3 = i4;
        }
    }

    public final void a(boolean z, boolean z2) {
        e eVar = (e) this.d;
        jlb jlbVar = (jlb) this.e;
        if (z != (((FrameLayout) this.f).getVisibility() == 0)) {
            if (z) {
                int i = this.c;
                if (i == -1 && jlbVar != null) {
                    rd7 messagesController = eVar.getMessagesController();
                    long j = jlbVar.id;
                    i = messagesController.d4.getInt("chatPendingRequests" + j, 0);
                    this.c = i;
                }
                if (this.b == i) {
                    return;
                }
                if (i != 0 && jlbVar != null) {
                    eVar.getMessagesController().W4(0, jlbVar.id);
                }
            }
            cz1 cz1Var = (cz1) this.m;
            if (cz1Var != null) {
                cz1Var.e(z, z2);
            }
        }
    }

    public final void b(BufferedReader bufferedReader, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        String a;
        try {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(readLine);
            if (!stringTokenizer.hasMoreTokens()) {
                throw new tl7("BAD REQUEST: Syntax error. Usage: GET /example/file.html");
            }
            hashMap.put("method", stringTokenizer.nextToken());
            if (!stringTokenizer.hasMoreTokens()) {
                throw new tl7("BAD REQUEST: Missing URI. Usage: GET /example/file.html");
            }
            String nextToken = stringTokenizer.nextToken();
            int indexOf = nextToken.indexOf(63);
            if (indexOf >= 0) {
                c(nextToken.substring(indexOf + 1), hashMap2);
                a = ul7.a(nextToken.substring(0, indexOf));
            } else {
                a = ul7.a(nextToken);
            }
            if (stringTokenizer.hasMoreTokens()) {
                this.l = stringTokenizer.nextToken();
            } else {
                this.l = "HTTP/1.1";
                ul7.d.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
            }
            String readLine2 = bufferedReader.readLine();
            while (readLine2 != null && !readLine2.trim().isEmpty()) {
                int indexOf2 = readLine2.indexOf(58);
                if (indexOf2 >= 0) {
                    hashMap3.put(readLine2.substring(0, indexOf2).trim().toLowerCase(Locale.US), readLine2.substring(indexOf2 + 1).trim());
                }
                readLine2 = bufferedReader.readLine();
            }
            hashMap.put("uri", a);
        } catch (IOException e) {
            throw new tl7("SERVER INTERNAL ERROR: IOException: " + e.getMessage(), e);
        }
    }

    public final void d() {
        String str = (String) this.k;
        ul7 ul7Var = (ul7) this.m;
        ql7 ql7Var = (ql7) this.d;
        BufferedInputStream bufferedInputStream = (BufferedInputStream) this.f;
        OutputStream outputStream = (OutputStream) this.e;
        try {
            try {
                try {
                    try {
                        try {
                            byte[] bArr = new byte[TLObject.FLAG_13];
                            boolean z = false;
                            this.a = 0;
                            this.b = 0;
                            bufferedInputStream.mark(TLObject.FLAG_13);
                            try {
                                int read = bufferedInputStream.read(bArr, 0, TLObject.FLAG_13);
                                if (read == -1) {
                                    ul7.c(bufferedInputStream);
                                    ul7.c(outputStream);
                                    throw new SocketException("NanoHttpd Shutdown");
                                }
                                while (read > 0) {
                                    int i = this.b + read;
                                    this.b = i;
                                    int e = e(i, bArr);
                                    this.a = e;
                                    if (e > 0) {
                                        break;
                                    }
                                    int i2 = this.b;
                                    read = bufferedInputStream.read(bArr, i2, 8192 - i2);
                                }
                                if (this.a < this.b) {
                                    bufferedInputStream.reset();
                                    bufferedInputStream.skip(this.a);
                                }
                                this.h = new HashMap();
                                ((HashMap) this.i).clear();
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.b)));
                                HashMap hashMap = new HashMap();
                                b(bufferedReader, hashMap, (HashMap) this.h, (HashMap) this.i);
                                if (str != null) {
                                    ((HashMap) this.i).put("remote-addr", str);
                                    ((HashMap) this.i).put("http-client-ip", str);
                                }
                                int d = tm6.d((String) hashMap.get("method"));
                                this.c = d;
                                if (d == 0) {
                                    throw new tl7("BAD REQUEST: Syntax error. HTTP verb " + ((String) hashMap.get("method")) + " unhandled.");
                                }
                                this.g = (String) hashMap.get("uri");
                                this.j = new aw5((HashMap) this.i);
                                String str2 = (String) ((HashMap) this.i).get("connection");
                                boolean z2 = "HTTP/1.1".equals((String) this.l) && (str2 == null || !str2.matches("(?i).*close.*"));
                                sl7 d2 = ul7Var.d(this);
                                String str3 = (String) ((HashMap) this.i).get("accept-encoding");
                                ((aw5) this.j).c();
                                d2.h = this.c;
                                if (ul7.f(d2) && str3 != null && str3.contains("gzip")) {
                                    z = true;
                                }
                                d2.r = z;
                                d2.s = z2;
                                d2.e(outputStream);
                                if (!z2 || d2.b()) {
                                    throw new SocketException("NanoHttpd Shutdown");
                                }
                                ul7.c(d2);
                                ql7Var.a();
                            } catch (SSLException e2) {
                                throw e2;
                            } catch (IOException unused) {
                                ul7.c(bufferedInputStream);
                                ul7.c(outputStream);
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                        } catch (SocketTimeoutException e3) {
                            throw e3;
                        }
                    } catch (tl7 e4) {
                        ul7.b(e4.a, "text/plain", e4.getMessage()).e(outputStream);
                        ul7.c(outputStream);
                    }
                } catch (SocketException e5) {
                    throw e5;
                }
            } catch (SSLException e6) {
                ul7.b(29, "text/plain", "SSL PROTOCOL FAILURE: " + e6.getMessage()).e(outputStream);
                ul7.c(outputStream);
            } catch (IOException e7) {
                ul7.b(29, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e7.getMessage()).e(outputStream);
                ul7.c(outputStream);
            }
        } finally {
            ul7.c(null);
            ql7Var.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FrameLayout f() {
        e eVar = (e) this.d;
        if (((FrameLayout) this.f) == null) {
            FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
            this.f = frameLayout;
            final byte b = 0;
            frameLayout.setBackground(eve.L0(false));
            ((FrameLayout) this.f).setOnClickListener(new View.OnClickListener(this) { // from class: zy1
                public final /* synthetic */ dz1 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    dz1 dz1Var = this.b;
                    switch (b2) {
                        case 0:
                            e eVar2 = (e) dz1Var.d;
                            bz1 bz1Var = (bz1) dz1Var.k;
                            if (bz1Var == null) {
                                bz1Var = new bz1(dz1Var, eVar2, ((jlb) dz1Var.e).id);
                                dz1Var.k = bz1Var;
                            }
                            eVar2.showDialog(bz1Var);
                            break;
                        default:
                            ((e) dz1Var.d).getMessagesController().W4(dz1Var.b, ((jlb) dz1Var.e).id);
                            dz1Var.c = dz1Var.b;
                            dz1Var.a(false, true);
                            break;
                    }
                }
            });
            LinearLayout linearLayout = new LinearLayout(eVar.getParentActivity());
            this.h = linearLayout;
            linearLayout.setOrientation(0);
            ((FrameLayout) this.f).addView((LinearLayout) this.h, f2i.d(-1, -1.0f, 48, 0.0f, 0.0f, 100.0f, 0.0f));
            az1 az1Var = new az1(0 == true ? 1 : 0, eVar.getParentActivity(), 0 == true ? 1 : 0);
            this.g = az1Var;
            az1Var.setAvatarsTextSize(pm.M(18.0f));
            be0 be0Var = ((az1) this.g).a;
            for (int i = 0; i < be0Var.c.length; i++) {
                be0Var.j(0, 0, null);
            }
            ((LinearLayout) this.h).addView((az1) this.g, f2i.d(-2, -1.0f, 48, 8.0f, 0.0f, 10.0f, 0.0f));
            TextView textView = new TextView(eVar.getParentActivity());
            this.i = textView;
            textView.setEllipsize(TextUtils.TruncateAt.END);
            ((TextView) this.i).setGravity(16);
            ((TextView) this.i).setSingleLine();
            ((TextView) this.i).setText((CharSequence) null);
            fwe.X((TextView) this.i, eve.Qe, eVar.getResourceProvider());
            ((TextView) this.i).setTypeface(pm.o());
            ((LinearLayout) this.h).addView((TextView) this.i, f2i.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            this.j = new ImageView(eVar.getParentActivity());
            int i2 = eve.r7;
            int themedColor = eVar.getThemedColor(i2);
            final byte b2 = 1;
            km9 d0 = eve.d0(436207615 & themedColor, 1, pm.M(14.0f));
            int i3 = themedColor >>> 24;
            ImageView imageView = (ImageView) this.j;
            if (i3 == 255) {
                fwe.R(imageView, d0, null, fwe.g(i2, 25), eVar.getResourceProvider());
            } else {
                imageView.setBackground(d0);
            }
            fwe.s((ImageView) this.j, eve.Oe, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ((ImageView) this.j).setContentDescription(md6.M0(2131751964, null));
            ((ImageView) this.j).setImageResource(R.drawable.miniplayer_close);
            ((ImageView) this.j).setScaleType(ImageView.ScaleType.CENTER);
            ((ImageView) this.j).setOnClickListener(new View.OnClickListener(this) { // from class: zy1
                public final /* synthetic */ dz1 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    dz1 dz1Var = this.b;
                    switch (b22) {
                        case 0:
                            e eVar2 = (e) dz1Var.d;
                            bz1 bz1Var = (bz1) dz1Var.k;
                            if (bz1Var == null) {
                                bz1Var = new bz1(dz1Var, eVar2, ((jlb) dz1Var.e).id);
                                dz1Var.k = bz1Var;
                            }
                            eVar2.showDialog(bz1Var);
                            break;
                        default:
                            ((e) dz1Var.d).getMessagesController().W4(dz1Var.b, ((jlb) dz1Var.e).id);
                            dz1Var.c = dz1Var.b;
                            dz1Var.a(false, true);
                            break;
                    }
                }
            });
            ((FrameLayout) this.f).addView((ImageView) this.j, f2i.d(36, -1.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
            nlb nlbVar = (nlb) this.l;
            if (nlbVar != null) {
                g(nlbVar.requests_pending, nlbVar.recent_requesters, false);
            }
        }
        return (FrameLayout) this.f;
    }

    public final void g(int i, List list, boolean z) {
        e eVar = (e) this.d;
        jlb jlbVar = (jlb) this.e;
        if (((FrameLayout) this.f) != null) {
            if (i <= 0) {
                if (jlbVar != null) {
                    eVar.getMessagesController().W4(0, jlbVar.id);
                    this.c = 0;
                }
                a(false, z);
                this.b = 0;
                return;
            }
            if (this.b != i) {
                this.b = i;
                ((TextView) this.i).setText(md6.G(i, "JoinUsersRequests", new Object[0]));
                a(true, z);
                if (list == null || list.isEmpty()) {
                    return;
                }
                int min = Math.min(3, list.size());
                for (int i2 = 0; i2 < min; i2++) {
                    w8d b2 = eVar.getMessagesController().b2((Long) list.get(i2));
                    if (b2 != null) {
                        ((az1) this.g).b(i2, this.a, b2);
                    }
                }
                ((az1) this.g).setCount(min);
                ((az1) this.g).a(true);
            }
        }
    }

    public dz1(e eVar, jlb jlbVar) {
        this.c = -1;
        this.d = eVar;
        this.e = jlbVar;
        this.a = eVar.getCurrentAccount();
    }
}
