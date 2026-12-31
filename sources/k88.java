// default package

import android.os.AsyncTask;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;
import java.util.Scanner;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k88 extends AsyncTask {
    public final /* synthetic */ be1 a;
    public final /* synthetic */ m b;

    public k88(m mVar, be1 be1Var) {
        this.b = mVar;
        this.a = be1Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:0|1|2|3|(15:52|53|(3:55|56|(1:58))|(1:7)(2:48|(1:50)(1:51))|8|9|10|11|12|13|14|15|(1:23)(1:19)|20|21)|5|(0)(0)|8|9|10|11|12|13|14|15|(1:17)|23|20|21|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x014a, code lost:
    
        r15 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0138, code lost:
    
        r15 = r14;
        r14 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0152, code lost:
    
        qe4.g(r14, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0155, code lost:
    
        if (r15 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0157, code lost:
    
        r15.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x015b, code lost:
    
        r14 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x015c, code lost:
    
        r4 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x015d, code lost:
    
        if (r4 != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x015f, code lost:
    
        r4.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0162, code lost:
    
        throw r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0148, code lost:
    
        r15 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0135, code lost:
    
        r4 = r14;
        r14 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0074, code lost:
    
        if (r14.endsWith(".smart-glocal.com/cds/v1/tokenize/card") == false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f A[Catch: all -> 0x014e, Exception -> 0x0150, TryCatch #0 {Exception -> 0x0150, blocks: (B:3:0x000c, B:7:0x0079, B:8:0x0096, B:48:0x007f, B:50:0x0087, B:51:0x008f), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0079 A[Catch: all -> 0x014e, Exception -> 0x0150, TRY_ENTER, TryCatch #0 {Exception -> 0x0150, blocks: (B:3:0x000c, B:7:0x0079, B:8:0x0096, B:48:0x007f, B:50:0x0087, B:51:0x008f), top: B:2:0x000c }] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground(Object[] objArr) {
        JSONObject jSONObject;
        nub nubVar;
        String string;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        int responseCode;
        m mVar = this.b;
        be1 be1Var = this.a;
        HttpURLConnection httpURLConnection2 = null;
        r4 = null;
        r4 = null;
        String str = null;
        try {
            try {
                jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("number", (String) be1Var.a);
                jSONObject2.put("expiration_month", String.format(Locale.US, "%02d", (Integer) be1Var.m));
                jSONObject2.put("expiration_year", String.valueOf((Integer) be1Var.n));
                jSONObject2.put("security_code", String.valueOf((String) be1Var.b));
                jSONObject.put("card", jSONObject2);
                nubVar = mVar.G0.native_params;
            } catch (Exception e) {
                e = e;
                HttpURLConnection httpURLConnection3 = null;
            }
            try {
                if (nubVar != null) {
                    try {
                        string = l8i.c(nubVar.data).getString("tokenize_url");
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
                    outputStream.write(jSONObject.toString().getBytes("UTF-8"));
                    outputStream.close();
                    responseCode = httpURLConnection.getResponseCode();
                    if (responseCode >= 200 || responseCode >= 300) {
                        boolean z = n21.a;
                        InputStream errorStream = httpURLConnection.getErrorStream();
                        String next = new Scanner(errorStream, "UTF-8").useDelimiter("\\A").next();
                        errorStream.close();
                        qe4.d(String.valueOf(next));
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        InputStream inputStream = httpURLConnection.getInputStream();
                        String next2 = new Scanner(inputStream, "UTF-8").useDelimiter("\\A").next();
                        inputStream.close();
                        jSONObject3.put("token", l8i.c(next2).getJSONObject("data").getString("token"));
                        jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "card");
                        str = jSONObject3.toString();
                    }
                    httpURLConnection.disconnect();
                    return str;
                }
                outputStream.write(jSONObject.toString().getBytes("UTF-8"));
                outputStream.close();
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode >= 200) {
                }
                boolean z2 = n21.a;
                InputStream errorStream2 = httpURLConnection.getErrorStream();
                String next3 = new Scanner(errorStream2, "UTF-8").useDelimiter("\\A").next();
                errorStream2.close();
                qe4.d(String.valueOf(next3));
                httpURLConnection.disconnect();
                return str;
            } catch (Throwable th) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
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
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        m mVar = this.b;
        if (mVar.U0) {
            return;
        }
        if (str == null) {
            sk.t0(rf6.M0(2131746936, null), mVar);
        } else {
            mVar.A0 = str;
            mVar.p0();
        }
        mVar.V0(true, false);
        mVar.R0(false);
    }
}
