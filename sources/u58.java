// default package

import android.os.AsyncTask;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u58 extends AsyncTask {
    public final /* synthetic */ vd1 a;
    public final /* synthetic */ m b;

    public u58(m mVar, vd1 vd1Var) {
        this.b = mVar;
        this.a = vd1Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:0|1|2|3|(15:52|53|(3:55|56|(1:58))|(1:7)(2:48|(1:50)(1:51))|8|9|10|11|12|13|14|15|(1:23)(1:19)|20|21)|5|(0)(0)|8|9|10|11|12|13|14|15|(1:17)|23|20|21|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x014c, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x013a, code lost:
    
        r14 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0154, code lost:
    
        xc4.g(r13, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0157, code lost:
    
        if (r14 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0159, code lost:
    
        r14.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x015d, code lost:
    
        r13 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x015e, code lost:
    
        r3 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x015f, code lost:
    
        if (r3 != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0161, code lost:
    
        r3.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0164, code lost:
    
        throw r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x014a, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0137, code lost:
    
        r3 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0072, code lost:
    
        if (r13.endsWith(".smart-glocal.com/cds/v1/tokenize/card") == false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d A[Catch: all -> 0x0150, Exception -> 0x0152, TryCatch #0 {all -> 0x0150, blocks: (B:3:0x000a, B:53:0x0056, B:56:0x0064, B:58:0x006c, B:7:0x0077, B:8:0x0094, B:48:0x007d, B:50:0x0085, B:51:0x008d), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0077 A[Catch: all -> 0x0150, Exception -> 0x0152, TRY_ENTER, TryCatch #0 {all -> 0x0150, blocks: (B:3:0x000a, B:53:0x0056, B:56:0x0064, B:58:0x006c, B:7:0x0077, B:8:0x0094, B:48:0x007d, B:50:0x0085, B:51:0x008d), top: B:2:0x000a }] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground(Object[] objArr) {
        JSONObject jSONObject;
        vpb vpbVar;
        String string;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        int responseCode;
        m mVar = this.b;
        vd1 vd1Var = this.a;
        HttpURLConnection httpURLConnection2 = null;
        r3 = null;
        r3 = null;
        String str = null;
        try {
            try {
                jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("number", (String) vd1Var.a);
                jSONObject2.put("expiration_month", String.format(Locale.US, "%02d", (Integer) vd1Var.m));
                jSONObject2.put("expiration_year", String.valueOf((Integer) vd1Var.n));
                jSONObject2.put("security_code", String.valueOf((String) vd1Var.b));
                jSONObject.put("card", jSONObject2);
                vpbVar = mVar.G0.native_params;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            HttpURLConnection httpURLConnection3 = null;
        }
        try {
            if (vpbVar != null) {
                try {
                    string = y8i.c(vpbVar.data).getString("tokenize_url");
                    if (string != null) {
                        try {
                            if (string.startsWith("https://")) {
                            }
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                }
                httpURLConnection = (HttpURLConnection) (string == null ? new URL(string) : mVar.G0.invoice.test ? new URL("https://tgb-playground.smart-glocal.com/cds/v1/tokenize/card") : new URL("https://tgb.smart-glocal.com/cds/v1/tokenize/card")).openConnection();
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(80000);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", "application/json");
                httpURLConnection.setRequestProperty("X-PUBLIC-TOKEN", mVar.n0);
                outputStream = httpURLConnection.getOutputStream();
                outputStream.write(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
                outputStream.close();
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode >= 200 || responseCode >= 300) {
                    boolean z = i21.a;
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    String next = new Scanner(errorStream, "UTF-8").useDelimiter("\\A").next();
                    errorStream.close();
                    xc4.d(String.valueOf(next));
                } else {
                    JSONObject jSONObject3 = new JSONObject();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    String next2 = new Scanner(inputStream, "UTF-8").useDelimiter("\\A").next();
                    inputStream.close();
                    jSONObject3.put("token", y8i.c(next2).getJSONObject("data").getString("token"));
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "card");
                    str = jSONObject3.toString();
                }
                httpURLConnection.disconnect();
                return str;
            }
            outputStream.write(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
            outputStream.close();
            responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 200) {
            }
            boolean z2 = i21.a;
            InputStream errorStream2 = httpURLConnection.getErrorStream();
            String next3 = new Scanner(errorStream2, "UTF-8").useDelimiter("\\A").next();
            errorStream2.close();
            xc4.d(String.valueOf(next3));
            httpURLConnection.disconnect();
            return str;
        } catch (Throwable th2) {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
        string = null;
        httpURLConnection = (HttpURLConnection) (string == null ? new URL(string) : mVar.G0.invoice.test ? new URL("https://tgb-playground.smart-glocal.com/cds/v1/tokenize/card") : new URL("https://tgb.smart-glocal.com/cds/v1/tokenize/card")).openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(80000);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("X-PUBLIC-TOKEN", mVar.n0);
        outputStream = httpURLConnection.getOutputStream();
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        m mVar = this.b;
        if (mVar.U0) {
            return;
        }
        if (str == null) {
            sk.t0(md6.M0(2131746936, null), mVar);
        } else {
            mVar.A0 = str;
            mVar.p0();
        }
        mVar.V0(true, false);
        mVar.R0(false);
    }
}
