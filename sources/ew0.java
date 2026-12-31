// default package

import android.app.DownloadManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebView;
import java.net.URLDecoder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ew0 implements View.OnLongClickListener {
    public final /* synthetic */ sw0 a;

    public ew0(sw0 sw0Var) {
        this.a = sw0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        final byte b = 0;
        final byte b2 = 1;
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            pm.h3(new Runnable(this) { // from class: cw0
                public final /* synthetic */ ew0 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Can't wrap try/catch for region: R(8:22|23|24|(4:28|30|31|32)|37|30|31|32) */
                /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
                
                    r4 = e;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    String str;
                    String str2;
                    Uri parse;
                    String str3;
                    String str4;
                    byte b3 = b;
                    final String str5 = extra;
                    final ew0 ew0Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            sw0 sw0Var = ew0Var.a;
                            sy0 g = dd8.g(1, null, sw0Var.getContext(), false);
                            try {
                                parse = Uri.parse(str5);
                            } catch (Exception e) {
                                try {
                                    qe4.g(e, false);
                                } catch (Exception e2) {
                                    e = e2;
                                    str = str5;
                                    qe4.g(e, true);
                                    str2 = str;
                                    g.T = true;
                                    g.R = str2;
                                    g.S = false;
                                    CharSequence[] charSequenceArr = {rf6.M0(2131747324, null), rf6.M0(2131747326, null), rf6.M0(2131751690, null)};
                                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: dw0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b5;
                                            String str6 = str5;
                                            ew0 ew0Var2 = ew0Var;
                                            switch (b6) {
                                                case 0:
                                                    sw0 sw0Var2 = ew0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                pm.g(str6);
                                                                ww0 ww0Var = sw0Var2.U;
                                                                if (ww0Var != null) {
                                                                    new j41(ww0Var, ww0Var.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                                if (guessFileName == null) {
                                                                    guessFileName = "image.png";
                                                                }
                                                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                                request.setMimeType("image/*");
                                                                request.setDescription(rf6.M0(2131742237, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) sw0Var2.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                ww0 ww0Var2 = sw0Var2.U;
                                                                if (ww0Var2 != null) {
                                                                    new j41(ww0Var2, ww0Var2.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e3) {
                                                                qe4.g(e3, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", sw0Var2.getContext().getPackageName());
                                                            sw0Var2.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e4) {
                                                            qe4.g(e4, true);
                                                            sw0Var2.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    sw0 sw0Var3 = ew0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                pm.g(str6);
                                                                ww0 ww0Var3 = sw0Var3.U;
                                                                if (ww0Var3 != null) {
                                                                    new j41(ww0Var3, ww0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", sw0Var3.getContext().getPackageName());
                                                                sw0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                qe4.g(e5, true);
                                                                sw0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        sw0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    g.O = charSequenceArr;
                                    g.N = onClickListener;
                                    g.show();
                                    sw0Var.J = g;
                                    return;
                                }
                            }
                            if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                                str = j4h.x(parse, null, null, j4h.a(parse.getHost()), null);
                                str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                                g.T = true;
                                g.R = str2;
                                g.S = false;
                                CharSequence[] charSequenceArr2 = {rf6.M0(2131747324, null), rf6.M0(2131747326, null), rf6.M0(2131751690, null)};
                                DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: dw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        ew0 ew0Var2 = ew0Var;
                                        switch (b6) {
                                            case 0:
                                                sw0 sw0Var2 = ew0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pm.g(str6);
                                                            ww0 ww0Var = sw0Var2.U;
                                                            if (ww0Var != null) {
                                                                new j41(ww0Var, ww0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(rf6.M0(2131742237, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) sw0Var2.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            ww0 ww0Var2 = sw0Var2.U;
                                                            if (ww0Var2 != null) {
                                                                new j41(ww0Var2, ww0Var2.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e3) {
                                                            qe4.g(e3, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", sw0Var2.getContext().getPackageName());
                                                        sw0Var2.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e4) {
                                                        qe4.g(e4, true);
                                                        sw0Var2.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                sw0 sw0Var3 = ew0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pm.g(str6);
                                                            ww0 ww0Var3 = sw0Var3.U;
                                                            if (ww0Var3 != null) {
                                                                new j41(ww0Var3, ww0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", sw0Var3.getContext().getPackageName());
                                                            sw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e5) {
                                                            qe4.g(e5, true);
                                                            sw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    sw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                g.O = charSequenceArr2;
                                g.N = onClickListener2;
                                g.show();
                                sw0Var.J = g;
                            }
                            str = str5;
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            g.T = true;
                            g.R = str2;
                            g.S = false;
                            CharSequence[] charSequenceArr22 = {rf6.M0(2131747324, null), rf6.M0(2131747326, null), rf6.M0(2131751690, null)};
                            DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: dw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    ew0 ew0Var2 = ew0Var;
                                    switch (b6) {
                                        case 0:
                                            sw0 sw0Var2 = ew0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pm.g(str6);
                                                        ww0 ww0Var = sw0Var2.U;
                                                        if (ww0Var != null) {
                                                            new j41(ww0Var, ww0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(rf6.M0(2131742237, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) sw0Var2.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        ww0 ww0Var2 = sw0Var2.U;
                                                        if (ww0Var2 != null) {
                                                            new j41(ww0Var2, ww0Var2.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e3) {
                                                        qe4.g(e3, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", sw0Var2.getContext().getPackageName());
                                                    sw0Var2.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e4) {
                                                    qe4.g(e4, true);
                                                    sw0Var2.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            sw0 sw0Var3 = ew0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pm.g(str6);
                                                        ww0 ww0Var3 = sw0Var3.U;
                                                        if (ww0Var3 != null) {
                                                            new j41(ww0Var3, ww0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", sw0Var3.getContext().getPackageName());
                                                        sw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e5) {
                                                        qe4.g(e5, true);
                                                        sw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                sw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            g.O = charSequenceArr22;
                            g.N = onClickListener22;
                            g.show();
                            sw0Var.J = g;
                            break;
                        default:
                            sw0 sw0Var2 = ew0Var.a;
                            sy0 g2 = dd8.g(1, null, sw0Var2.getContext(), false);
                            try {
                                Uri parse2 = Uri.parse(str5);
                                str3 = j4h.x(parse2, null, null, j4h.a(parse2.getHost()), null);
                            } catch (Exception e3) {
                                try {
                                    qe4.g(e3, false);
                                    str3 = str5;
                                } catch (Exception e4) {
                                    e = e4;
                                    str3 = str5;
                                    qe4.g(e, true);
                                    str4 = str3;
                                    g2.T = true;
                                    g2.R = str4;
                                    g2.S = false;
                                    CharSequence[] charSequenceArr3 = {rf6.M0(2131747326, null), rf6.M0(2131754934, null), rf6.M0(2131751685, null)};
                                    DialogInterface.OnClickListener onClickListener3 = new DialogInterface.OnClickListener() { // from class: dw0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b4;
                                            String str6 = str5;
                                            ew0 ew0Var2 = ew0Var;
                                            switch (b6) {
                                                case 0:
                                                    sw0 sw0Var22 = ew0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                pm.g(str6);
                                                                ww0 ww0Var = sw0Var22.U;
                                                                if (ww0Var != null) {
                                                                    new j41(ww0Var, ww0Var.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                                if (guessFileName == null) {
                                                                    guessFileName = "image.png";
                                                                }
                                                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                                request.setMimeType("image/*");
                                                                request.setDescription(rf6.M0(2131742237, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) sw0Var22.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                ww0 ww0Var2 = sw0Var22.U;
                                                                if (ww0Var2 != null) {
                                                                    new j41(ww0Var2, ww0Var2.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e32) {
                                                                qe4.g(e32, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", sw0Var22.getContext().getPackageName());
                                                            sw0Var22.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e42) {
                                                            qe4.g(e42, true);
                                                            sw0Var22.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    sw0 sw0Var3 = ew0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                pm.g(str6);
                                                                ww0 ww0Var3 = sw0Var3.U;
                                                                if (ww0Var3 != null) {
                                                                    new j41(ww0Var3, ww0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", sw0Var3.getContext().getPackageName());
                                                                sw0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                qe4.g(e5, true);
                                                                sw0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        sw0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    g2.O = charSequenceArr3;
                                    g2.N = onClickListener3;
                                    g2.show();
                                    sw0Var2.J = g2;
                                }
                            }
                            try {
                                str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e5) {
                                e = e5;
                                qe4.g(e, true);
                                str4 = str3;
                                g2.T = true;
                                g2.R = str4;
                                g2.S = false;
                                CharSequence[] charSequenceArr32 = {rf6.M0(2131747326, null), rf6.M0(2131754934, null), rf6.M0(2131751685, null)};
                                DialogInterface.OnClickListener onClickListener32 = new DialogInterface.OnClickListener() { // from class: dw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        ew0 ew0Var2 = ew0Var;
                                        switch (b6) {
                                            case 0:
                                                sw0 sw0Var22 = ew0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pm.g(str6);
                                                            ww0 ww0Var = sw0Var22.U;
                                                            if (ww0Var != null) {
                                                                new j41(ww0Var, ww0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(rf6.M0(2131742237, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) sw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            ww0 ww0Var2 = sw0Var22.U;
                                                            if (ww0Var2 != null) {
                                                                new j41(ww0Var2, ww0Var2.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            qe4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", sw0Var22.getContext().getPackageName());
                                                        sw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        qe4.g(e42, true);
                                                        sw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                sw0 sw0Var3 = ew0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pm.g(str6);
                                                            ww0 ww0Var3 = sw0Var3.U;
                                                            if (ww0Var3 != null) {
                                                                new j41(ww0Var3, ww0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", sw0Var3.getContext().getPackageName());
                                                            sw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            qe4.g(e52, true);
                                                            sw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    sw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                g2.O = charSequenceArr32;
                                g2.N = onClickListener32;
                                g2.show();
                                sw0Var2.J = g2;
                            }
                            g2.T = true;
                            g2.R = str4;
                            g2.S = false;
                            CharSequence[] charSequenceArr322 = {rf6.M0(2131747326, null), rf6.M0(2131754934, null), rf6.M0(2131751685, null)};
                            DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: dw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    ew0 ew0Var2 = ew0Var;
                                    switch (b6) {
                                        case 0:
                                            sw0 sw0Var22 = ew0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pm.g(str6);
                                                        ww0 ww0Var = sw0Var22.U;
                                                        if (ww0Var != null) {
                                                            new j41(ww0Var, ww0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(rf6.M0(2131742237, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) sw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        ww0 ww0Var2 = sw0Var22.U;
                                                        if (ww0Var2 != null) {
                                                            new j41(ww0Var2, ww0Var2.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        qe4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", sw0Var22.getContext().getPackageName());
                                                    sw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    qe4.g(e42, true);
                                                    sw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            sw0 sw0Var3 = ew0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pm.g(str6);
                                                        ww0 ww0Var3 = sw0Var3.U;
                                                        if (ww0Var3 != null) {
                                                            new j41(ww0Var3, ww0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", sw0Var3.getContext().getPackageName());
                                                        sw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        qe4.g(e52, true);
                                                        sw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                sw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            g2.O = charSequenceArr322;
                            g2.N = onClickListener322;
                            g2.show();
                            sw0Var2.J = g2;
                    }
                }
            });
            return true;
        }
        if (hitTestResult.getType() != 5) {
            return false;
        }
        final String extra2 = hitTestResult.getExtra();
        pm.h3(new Runnable(this) { // from class: cw0
            public final /* synthetic */ ew0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(8:22|23|24|(4:28|30|31|32)|37|30|31|32) */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
            
                r4 = e;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                String str;
                String str2;
                Uri parse;
                String str3;
                String str4;
                byte b3 = b2;
                final String str5 = extra2;
                final ew0 ew0Var = this.b;
                final byte b4 = 0;
                final byte b5 = 1;
                switch (b3) {
                    case 0:
                        sw0 sw0Var = ew0Var.a;
                        sy0 g = dd8.g(1, null, sw0Var.getContext(), false);
                        try {
                            parse = Uri.parse(str5);
                        } catch (Exception e) {
                            try {
                                qe4.g(e, false);
                            } catch (Exception e2) {
                                e = e2;
                                str = str5;
                                qe4.g(e, true);
                                str2 = str;
                                g.T = true;
                                g.R = str2;
                                g.S = false;
                                CharSequence[] charSequenceArr22 = {rf6.M0(2131747324, null), rf6.M0(2131747326, null), rf6.M0(2131751690, null)};
                                DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: dw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        ew0 ew0Var2 = ew0Var;
                                        switch (b6) {
                                            case 0:
                                                sw0 sw0Var22 = ew0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pm.g(str6);
                                                            ww0 ww0Var = sw0Var22.U;
                                                            if (ww0Var != null) {
                                                                new j41(ww0Var, ww0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(rf6.M0(2131742237, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) sw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            ww0 ww0Var2 = sw0Var22.U;
                                                            if (ww0Var2 != null) {
                                                                new j41(ww0Var2, ww0Var2.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            qe4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", sw0Var22.getContext().getPackageName());
                                                        sw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        qe4.g(e42, true);
                                                        sw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                sw0 sw0Var3 = ew0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pm.g(str6);
                                                            ww0 ww0Var3 = sw0Var3.U;
                                                            if (ww0Var3 != null) {
                                                                new j41(ww0Var3, ww0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", sw0Var3.getContext().getPackageName());
                                                            sw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            qe4.g(e52, true);
                                                            sw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    sw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                g.O = charSequenceArr22;
                                g.N = onClickListener22;
                                g.show();
                                sw0Var.J = g;
                                return;
                            }
                        }
                        if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                            str = j4h.x(parse, null, null, j4h.a(parse.getHost()), null);
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            g.T = true;
                            g.R = str2;
                            g.S = false;
                            CharSequence[] charSequenceArr222 = {rf6.M0(2131747324, null), rf6.M0(2131747326, null), rf6.M0(2131751690, null)};
                            DialogInterface.OnClickListener onClickListener222 = new DialogInterface.OnClickListener() { // from class: dw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    ew0 ew0Var2 = ew0Var;
                                    switch (b6) {
                                        case 0:
                                            sw0 sw0Var22 = ew0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pm.g(str6);
                                                        ww0 ww0Var = sw0Var22.U;
                                                        if (ww0Var != null) {
                                                            new j41(ww0Var, ww0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(rf6.M0(2131742237, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) sw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        ww0 ww0Var2 = sw0Var22.U;
                                                        if (ww0Var2 != null) {
                                                            new j41(ww0Var2, ww0Var2.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        qe4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", sw0Var22.getContext().getPackageName());
                                                    sw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    qe4.g(e42, true);
                                                    sw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            sw0 sw0Var3 = ew0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pm.g(str6);
                                                        ww0 ww0Var3 = sw0Var3.U;
                                                        if (ww0Var3 != null) {
                                                            new j41(ww0Var3, ww0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", sw0Var3.getContext().getPackageName());
                                                        sw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        qe4.g(e52, true);
                                                        sw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                sw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            g.O = charSequenceArr222;
                            g.N = onClickListener222;
                            g.show();
                            sw0Var.J = g;
                        }
                        str = str5;
                        str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                        g.T = true;
                        g.R = str2;
                        g.S = false;
                        CharSequence[] charSequenceArr2222 = {rf6.M0(2131747324, null), rf6.M0(2131747326, null), rf6.M0(2131751690, null)};
                        DialogInterface.OnClickListener onClickListener2222 = new DialogInterface.OnClickListener() { // from class: dw0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b5;
                                String str6 = str5;
                                ew0 ew0Var2 = ew0Var;
                                switch (b6) {
                                    case 0:
                                        sw0 sw0Var22 = ew0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    pm.g(str6);
                                                    ww0 ww0Var = sw0Var22.U;
                                                    if (ww0Var != null) {
                                                        new j41(ww0Var, ww0Var.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                    if (guessFileName == null) {
                                                        guessFileName = "image.png";
                                                    }
                                                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                    request.setMimeType("image/*");
                                                    request.setDescription(rf6.M0(2131742237, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) sw0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    ww0 ww0Var2 = sw0Var22.U;
                                                    if (ww0Var2 != null) {
                                                        new j41(ww0Var2, ww0Var2.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    qe4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", sw0Var22.getContext().getPackageName());
                                                sw0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                qe4.g(e42, true);
                                                sw0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        sw0 sw0Var3 = ew0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    pm.g(str6);
                                                    ww0 ww0Var3 = sw0Var3.U;
                                                    if (ww0Var3 != null) {
                                                        new j41(ww0Var3, ww0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", sw0Var3.getContext().getPackageName());
                                                    sw0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    qe4.g(e52, true);
                                                    sw0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            sw0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        g.O = charSequenceArr2222;
                        g.N = onClickListener2222;
                        g.show();
                        sw0Var.J = g;
                        break;
                    default:
                        sw0 sw0Var2 = ew0Var.a;
                        sy0 g2 = dd8.g(1, null, sw0Var2.getContext(), false);
                        try {
                            Uri parse2 = Uri.parse(str5);
                            str3 = j4h.x(parse2, null, null, j4h.a(parse2.getHost()), null);
                        } catch (Exception e3) {
                            try {
                                qe4.g(e3, false);
                                str3 = str5;
                            } catch (Exception e4) {
                                e = e4;
                                str3 = str5;
                                qe4.g(e, true);
                                str4 = str3;
                                g2.T = true;
                                g2.R = str4;
                                g2.S = false;
                                CharSequence[] charSequenceArr322 = {rf6.M0(2131747326, null), rf6.M0(2131754934, null), rf6.M0(2131751685, null)};
                                DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: dw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        ew0 ew0Var2 = ew0Var;
                                        switch (b6) {
                                            case 0:
                                                sw0 sw0Var22 = ew0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pm.g(str6);
                                                            ww0 ww0Var = sw0Var22.U;
                                                            if (ww0Var != null) {
                                                                new j41(ww0Var, ww0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(rf6.M0(2131742237, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) sw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            ww0 ww0Var2 = sw0Var22.U;
                                                            if (ww0Var2 != null) {
                                                                new j41(ww0Var2, ww0Var2.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            qe4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", sw0Var22.getContext().getPackageName());
                                                        sw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        qe4.g(e42, true);
                                                        sw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                sw0 sw0Var3 = ew0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pm.g(str6);
                                                            ww0 ww0Var3 = sw0Var3.U;
                                                            if (ww0Var3 != null) {
                                                                new j41(ww0Var3, ww0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", sw0Var3.getContext().getPackageName());
                                                            sw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            qe4.g(e52, true);
                                                            sw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    sw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                g2.O = charSequenceArr322;
                                g2.N = onClickListener322;
                                g2.show();
                                sw0Var2.J = g2;
                            }
                        }
                        try {
                            str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                        } catch (Exception e5) {
                            e = e5;
                            qe4.g(e, true);
                            str4 = str3;
                            g2.T = true;
                            g2.R = str4;
                            g2.S = false;
                            CharSequence[] charSequenceArr3222 = {rf6.M0(2131747326, null), rf6.M0(2131754934, null), rf6.M0(2131751685, null)};
                            DialogInterface.OnClickListener onClickListener3222 = new DialogInterface.OnClickListener() { // from class: dw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    ew0 ew0Var2 = ew0Var;
                                    switch (b6) {
                                        case 0:
                                            sw0 sw0Var22 = ew0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pm.g(str6);
                                                        ww0 ww0Var = sw0Var22.U;
                                                        if (ww0Var != null) {
                                                            new j41(ww0Var, ww0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(rf6.M0(2131742237, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) sw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        ww0 ww0Var2 = sw0Var22.U;
                                                        if (ww0Var2 != null) {
                                                            new j41(ww0Var2, ww0Var2.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        qe4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", sw0Var22.getContext().getPackageName());
                                                    sw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    qe4.g(e42, true);
                                                    sw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            sw0 sw0Var3 = ew0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pm.g(str6);
                                                        ww0 ww0Var3 = sw0Var3.U;
                                                        if (ww0Var3 != null) {
                                                            new j41(ww0Var3, ww0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", sw0Var3.getContext().getPackageName());
                                                        sw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        qe4.g(e52, true);
                                                        sw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                sw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            g2.O = charSequenceArr3222;
                            g2.N = onClickListener3222;
                            g2.show();
                            sw0Var2.J = g2;
                        }
                        g2.T = true;
                        g2.R = str4;
                        g2.S = false;
                        CharSequence[] charSequenceArr32222 = {rf6.M0(2131747326, null), rf6.M0(2131754934, null), rf6.M0(2131751685, null)};
                        DialogInterface.OnClickListener onClickListener32222 = new DialogInterface.OnClickListener() { // from class: dw0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b4;
                                String str6 = str5;
                                ew0 ew0Var2 = ew0Var;
                                switch (b6) {
                                    case 0:
                                        sw0 sw0Var22 = ew0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    pm.g(str6);
                                                    ww0 ww0Var = sw0Var22.U;
                                                    if (ww0Var != null) {
                                                        new j41(ww0Var, ww0Var.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                    if (guessFileName == null) {
                                                        guessFileName = "image.png";
                                                    }
                                                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                    request.setMimeType("image/*");
                                                    request.setDescription(rf6.M0(2131742237, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) sw0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    ww0 ww0Var2 = sw0Var22.U;
                                                    if (ww0Var2 != null) {
                                                        new j41(ww0Var2, ww0Var2.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    qe4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", sw0Var22.getContext().getPackageName());
                                                sw0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                qe4.g(e42, true);
                                                sw0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        sw0 sw0Var3 = ew0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    pm.g(str6);
                                                    ww0 ww0Var3 = sw0Var3.U;
                                                    if (ww0Var3 != null) {
                                                        new j41(ww0Var3, ww0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", sw0Var3.getContext().getPackageName());
                                                    sw0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    qe4.g(e52, true);
                                                    sw0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            sw0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        g2.O = charSequenceArr32222;
                        g2.N = onClickListener32222;
                        g2.show();
                        sw0Var2.J = g2;
                }
            }
        });
        return true;
    }
}
