// default package

import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class af6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ af6(hg7 hg7Var, String str, int i, Object[] objArr, CountDownLatch countDownLatch) {
        this.a = (byte) 2;
        this.c = hg7Var;
        this.d = str;
        this.b = i;
        this.e = objArr;
        this.f = countDownLatch;
    }

    /* JADX WARN: Code restructure failed: missing block: B:369:0x058b, code lost:
    
        if ("ru".equals(r2) == false) goto L288;
     */
    /* JADX WARN: Removed duplicated region for block: B:256:0x039e A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03c7 A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03e7 A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x045d A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x04a6 A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04cd A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x04e1 A[Catch: Exception -> 0x0703, TRY_ENTER, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x04f0 A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0526 A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0540 A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x05b7 A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x05dc A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x05f5 A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x060b A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0619 A[Catch: Exception -> 0x0703, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0655 A[Catch: Exception -> 0x0703, TRY_LEAVE, TryCatch #15 {Exception -> 0x0703, blocks: (B:84:0x022f, B:86:0x0237, B:88:0x023d, B:91:0x0249, B:94:0x0254, B:96:0x0277, B:98:0x027b, B:100:0x0281, B:102:0x0287, B:104:0x0294, B:105:0x0298, B:107:0x029b, B:109:0x02a5, B:114:0x02a8, B:116:0x02ae, B:118:0x02ba, B:120:0x02c4, B:123:0x02d7, B:124:0x02d2, B:127:0x02d9, B:135:0x0699, B:207:0x02e1, B:226:0x02f0, B:228:0x030e, B:229:0x0312, B:231:0x0318, B:234:0x0320, B:236:0x032a, B:237:0x032e, B:239:0x0334, B:240:0x0338, B:242:0x034d, B:244:0x0357, B:246:0x0367, B:247:0x036f, B:249:0x0375, B:251:0x037f, B:253:0x038f, B:254:0x0398, B:256:0x039e, B:258:0x03a8, B:260:0x03b8, B:261:0x03c1, B:263:0x03c7, B:265:0x03cd, B:267:0x03d7, B:269:0x03dd, B:270:0x03e0, B:272:0x03e7, B:274:0x03f1, B:276:0x03ff, B:277:0x0405, B:279:0x040b, B:281:0x0415, B:283:0x0425, B:284:0x042e, B:286:0x0434, B:288:0x043e, B:290:0x044e, B:291:0x0457, B:293:0x045d, B:295:0x0463, B:297:0x046d, B:299:0x0473, B:300:0x0476, B:301:0x047b, B:304:0x0482, B:306:0x048a, B:308:0x0499, B:311:0x04a0, B:313:0x04a6, B:315:0x04ac, B:316:0x04af, B:318:0x04b4, B:320:0x04ba, B:321:0x04bd, B:323:0x04c3, B:325:0x04cd, B:326:0x04d3, B:329:0x04e1, B:331:0x04e7, B:332:0x04ea, B:334:0x04f0, B:336:0x04fa, B:338:0x0500, B:339:0x0503, B:340:0x0506, B:342:0x0510, B:344:0x0516, B:345:0x0519, B:346:0x051c, B:348:0x0526, B:350:0x052c, B:351:0x052f, B:352:0x0532, B:354:0x0540, B:356:0x0546, B:357:0x0549, B:361:0x0564, B:364:0x0577, B:366:0x057d, B:368:0x0585, B:370:0x05ac, B:372:0x05b7, B:374:0x05bf, B:376:0x05d3, B:379:0x05d6, B:381:0x05dc, B:382:0x05df, B:383:0x05eb, B:385:0x05f5, B:387:0x05fb, B:388:0x05fe, B:389:0x0601, B:391:0x060b, B:393:0x0611, B:394:0x0614, B:396:0x0619, B:398:0x0623, B:400:0x0629, B:401:0x062c, B:402:0x062f, B:404:0x0639, B:406:0x063f, B:407:0x0642, B:408:0x0645, B:412:0x0655, B:413:0x058d, B:415:0x0599, B:417:0x059f, B:447:0x0212), top: B:446:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x04c2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Location location;
        gfc gfcVar;
        gfc gfcVar2;
        gfc gfcVar3;
        String str;
        String str2;
        List<Address> list;
        String format;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        ewb ewbVar;
        gfc gfcVar4;
        gfc gfcVar5;
        String c;
        String M0;
        Locale locale;
        String str9;
        String str10;
        Address address;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        boolean z;
        String subThoroughfare;
        boolean z2;
        String thoroughfare;
        String locality;
        String countryName;
        boolean z3;
        String str17;
        StringBuilder sb;
        StringBuilder sb2;
        String countryName2;
        String locality2;
        String sb3;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        NativeByteBuffer byteBufferValue;
        SQLitePreparedStatement sQLitePreparedStatement;
        fec fecVar;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                Locale locale2 = (Locale) this.c;
                Location location2 = (Location) this.e;
                byte b = this.b;
                Locale locale3 = (Locale) this.d;
                re6 re6Var = (re6) this.f;
                StringBuilder sb4 = new StringBuilder();
                ewb ewbVar2 = new ewb();
                ewb ewbVar3 = new ewb();
                try {
                    List<Address> fromLocation = new Geocoder(a.b, locale2).getFromLocation(location2.getLatitude(), location2.getLongitude(), 1);
                    if (b != 2) {
                        list = null;
                    } else if (locale3 == locale2) {
                        list = fromLocation;
                    } else {
                        try {
                            list = new Geocoder(a.b, locale3).getFromLocation(location2.getLatitude(), location2.getLongitude(), 1);
                        } catch (Exception unused) {
                            location = location2;
                            gfcVar = null;
                            gfcVar2 = null;
                            str2 = String.format(Locale.US, "Unknown address (%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()));
                            str = str2;
                            gfcVar3 = gfcVar2;
                            pm.h3(new h97((Object) re6Var, str2, (Object) str, (Object) gfcVar3, (Object) gfcVar, (Object) location, (byte) 18));
                            return;
                        }
                    }
                    if (fromLocation.size() > 0) {
                        Address address2 = fromLocation.get(0);
                        Address address3 = (list == null || list.size() < 1) ? null : list.get(0);
                        if (b == 1) {
                            ArrayList arrayList = new ArrayList();
                            try {
                                str22 = address2.getAddressLine(0);
                            } catch (Exception unused2) {
                                str22 = null;
                            }
                            if (TextUtils.isEmpty(str22)) {
                                try {
                                    arrayList.add(address2.getSubThoroughfare());
                                } catch (Exception unused3) {
                                }
                                try {
                                    arrayList.add(address2.getThoroughfare());
                                } catch (Exception unused4) {
                                }
                                try {
                                    arrayList.add(address2.getAdminArea());
                                } catch (Exception unused5) {
                                }
                                try {
                                    arrayList.add(address2.getCountryName());
                                } catch (Exception unused6) {
                                }
                            } else {
                                arrayList.add(str22);
                            }
                            int i = 0;
                            while (i < arrayList.size()) {
                                if (arrayList.get(i) != null) {
                                    String[] split = ((String) arrayList.get(i)).split(", ");
                                    if (split.length > 1) {
                                        arrayList.remove(i);
                                        for (String str23 : split) {
                                            arrayList.add(i, str23);
                                            i++;
                                        }
                                    }
                                }
                                i++;
                            }
                            int i2 = 0;
                            while (i2 < arrayList.size()) {
                                if (TextUtils.isEmpty((CharSequence) arrayList.get(i2)) || arrayList.indexOf(arrayList.get(i2)) != i2 || ((String) arrayList.get(i2)).matches("^\\s*\\d{4,}\\s*$")) {
                                    arrayList.remove(i2);
                                    i2--;
                                }
                                i2++;
                            }
                            format = arrayList.isEmpty() ? null : TextUtils.join(", ", arrayList);
                            str3 = format;
                            sb3 = null;
                            str5 = null;
                            str17 = null;
                            str10 = null;
                            str16 = null;
                        } else {
                            StringBuilder sb5 = new StringBuilder();
                            StringBuilder sb6 = new StringBuilder();
                            StringBuilder sb7 = new StringBuilder();
                            StringBuilder sb8 = new StringBuilder();
                            String locality3 = address2.getLocality();
                            if (TextUtils.isEmpty(locality3)) {
                                locality3 = address2.getAdminArea();
                            }
                            if (TextUtils.isEmpty(locality3)) {
                                locality3 = address2.getSubAdminArea();
                            }
                            String str24 = locality3;
                            if (address3 != null) {
                                String locality4 = address3.getLocality();
                                if (TextUtils.isEmpty(locality4)) {
                                    locality4 = address3.getAdminArea();
                                }
                                if (TextUtils.isEmpty(locality4)) {
                                    locality4 = address3.getSubAdminArea();
                                }
                                String str25 = locality4;
                                locale = locale2;
                                str9 = address3.getAdminArea();
                                str10 = str25;
                            } else {
                                locale = locale2;
                                str9 = null;
                                str10 = null;
                            }
                            Address address4 = address3;
                            if (TextUtils.equals(address2.getThoroughfare(), str24)) {
                                address = address2;
                            } else {
                                address = address2;
                                if (!TextUtils.equals(address2.getThoroughfare(), address.getCountryName())) {
                                    str11 = address.getThoroughfare();
                                    if (TextUtils.isEmpty(str11) || TextUtils.equals(address.getSubLocality(), str24)) {
                                        str12 = str11;
                                    } else {
                                        str12 = str11;
                                        if (!TextUtils.equals(address.getSubLocality(), address.getCountryName())) {
                                            str13 = address.getSubLocality();
                                            if (TextUtils.isEmpty(str13) || TextUtils.equals(address.getLocality(), str24)) {
                                                str14 = str13;
                                            } else {
                                                str14 = str13;
                                                if (!TextUtils.equals(address.getLocality(), address.getCountryName())) {
                                                    str15 = address.getLocality();
                                                    if (!TextUtils.isEmpty(str15) || TextUtils.equals(str15, str24) || TextUtils.equals(str15, address.getCountryName())) {
                                                        sb8 = null;
                                                    } else {
                                                        if (sb8.length() > 0) {
                                                            sb8.append(", ");
                                                        }
                                                        sb8.append(str15);
                                                    }
                                                    if (address4 != null) {
                                                        String thoroughfare2 = (TextUtils.equals(address4.getThoroughfare(), str24) || TextUtils.equals(address4.getThoroughfare(), address4.getCountryName())) ? null : address4.getThoroughfare();
                                                        if (!TextUtils.isEmpty(thoroughfare2) || TextUtils.equals(address4.getSubLocality(), str24)) {
                                                            str18 = thoroughfare2;
                                                        } else {
                                                            str18 = thoroughfare2;
                                                            if (!TextUtils.equals(address4.getSubLocality(), address4.getCountryName())) {
                                                                str19 = address4.getSubLocality();
                                                                if (TextUtils.isEmpty(str19) || TextUtils.equals(address4.getLocality(), str24)) {
                                                                    str20 = str19;
                                                                } else {
                                                                    str20 = str19;
                                                                    if (!TextUtils.equals(address4.getLocality(), address4.getCountryName())) {
                                                                        str21 = address4.getLocality();
                                                                        if (!TextUtils.isEmpty(str21) || TextUtils.equals(str21, str9) || TextUtils.equals(str21, address4.getCountryName())) {
                                                                            sb4 = null;
                                                                        } else {
                                                                            if (sb4.length() > 0) {
                                                                                sb4.append(", ");
                                                                            }
                                                                            sb4.append(str21);
                                                                        }
                                                                        if (!TextUtils.isEmpty(sb4)) {
                                                                            int i3 = 0;
                                                                            while (true) {
                                                                                String[] strArr = df6.T;
                                                                                str16 = str9;
                                                                                if (i3 < 19) {
                                                                                    if (strArr[i3].equalsIgnoreCase(sb4.toString())) {
                                                                                        sb8 = null;
                                                                                        sb4 = null;
                                                                                    } else {
                                                                                        i3++;
                                                                                        str9 = str16;
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (TextUtils.isEmpty(str24)) {
                                                                                z = true;
                                                                            } else {
                                                                                if (sb7.length() > 0) {
                                                                                    sb7.append(", ");
                                                                                }
                                                                                sb7.append(str24);
                                                                                if (sb8 != null) {
                                                                                    if (sb8.length() > 0) {
                                                                                        sb8.append(", ");
                                                                                    }
                                                                                    sb8.append(str24);
                                                                                }
                                                                                z = false;
                                                                            }
                                                                            subThoroughfare = address.getSubThoroughfare();
                                                                            if (TextUtils.isEmpty(subThoroughfare)) {
                                                                                z2 = false;
                                                                            } else {
                                                                                sb5.append(subThoroughfare);
                                                                                z2 = true;
                                                                            }
                                                                            thoroughfare = address.getThoroughfare();
                                                                            boolean z5 = z;
                                                                            if (!TextUtils.isEmpty(thoroughfare)) {
                                                                                if (sb5.length() > 0) {
                                                                                    sb5.append(" ");
                                                                                }
                                                                                sb5.append(thoroughfare);
                                                                                z2 = true;
                                                                            }
                                                                            if (!z2) {
                                                                                String adminArea = address.getAdminArea();
                                                                                if (!TextUtils.isEmpty(adminArea)) {
                                                                                    if (sb5.length() > 0) {
                                                                                        sb5.append(", ");
                                                                                    }
                                                                                    sb5.append(adminArea);
                                                                                }
                                                                                String subAdminArea = address.getSubAdminArea();
                                                                                if (!TextUtils.isEmpty(subAdminArea)) {
                                                                                    if (sb5.length() > 0) {
                                                                                        sb5.append(", ");
                                                                                    }
                                                                                    sb5.append(subAdminArea);
                                                                                }
                                                                            }
                                                                            locality = address.getLocality();
                                                                            if (!TextUtils.isEmpty(locality)) {
                                                                                if (sb5.length() > 0) {
                                                                                    sb5.append(", ");
                                                                                }
                                                                                sb5.append(locality);
                                                                            }
                                                                            String countryCode = address.getCountryCode();
                                                                            countryName = address.getCountryName();
                                                                            if (TextUtils.isEmpty(countryName)) {
                                                                                z3 = z2;
                                                                                str17 = countryCode;
                                                                                sb = sb8;
                                                                                sb2 = sb5;
                                                                            } else {
                                                                                if (sb5.length() > 0) {
                                                                                    sb5.append(", ");
                                                                                }
                                                                                sb5.append(countryName);
                                                                                z3 = z2;
                                                                                String language = locale.getLanguage();
                                                                                str17 = countryCode;
                                                                                if ("US".equals(address.getCountryCode())) {
                                                                                    sb = sb8;
                                                                                    sb2 = sb5;
                                                                                } else {
                                                                                    sb = sb8;
                                                                                    sb2 = sb5;
                                                                                    if ("AE".equals(address.getCountryCode())) {
                                                                                    }
                                                                                    if (!"GB".equals(address.getCountryCode()) || !"en".equals(language)) {
                                                                                        if ("US".equals(address.getCountryCode())) {
                                                                                            countryName = "USA";
                                                                                        }
                                                                                        if (sb7.length() > 0) {
                                                                                            sb7.append(", ");
                                                                                        }
                                                                                        sb7.append(countryName);
                                                                                    }
                                                                                    String[] split2 = countryName.split(" ");
                                                                                    countryName = "";
                                                                                    for (String str26 : split2) {
                                                                                        if (str26.length() > 0) {
                                                                                            countryName = countryName + str26.charAt(0);
                                                                                        }
                                                                                    }
                                                                                    if (sb7.length() > 0) {
                                                                                    }
                                                                                    sb7.append(countryName);
                                                                                }
                                                                                if (!"en".equals(language)) {
                                                                                    if (!"uk".equals(language)) {
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                String[] split22 = countryName.split(" ");
                                                                                countryName = "";
                                                                                while (r2 < r4) {
                                                                                }
                                                                                if (sb7.length() > 0) {
                                                                                }
                                                                                sb7.append(countryName);
                                                                            }
                                                                            countryName2 = address.getCountryName();
                                                                            if (!TextUtils.isEmpty(countryName2)) {
                                                                                if (sb6.length() > 0) {
                                                                                    sb6.append(", ");
                                                                                }
                                                                                sb6.append(countryName2);
                                                                            }
                                                                            locality2 = address.getLocality();
                                                                            if (!TextUtils.isEmpty(locality2)) {
                                                                                if (sb6.length() > 0) {
                                                                                    sb6.append(", ");
                                                                                }
                                                                                sb6.append(locality2);
                                                                            }
                                                                            if (!z3) {
                                                                                String adminArea2 = address.getAdminArea();
                                                                                if (!TextUtils.isEmpty(adminArea2)) {
                                                                                    if (sb6.length() > 0) {
                                                                                        sb6.append(", ");
                                                                                    }
                                                                                    sb6.append(adminArea2);
                                                                                }
                                                                                String subAdminArea2 = address.getSubAdminArea();
                                                                                if (!TextUtils.isEmpty(subAdminArea2)) {
                                                                                    if (sb6.length() > 0) {
                                                                                        sb6.append(", ");
                                                                                    }
                                                                                    sb6.append(subAdminArea2);
                                                                                }
                                                                            }
                                                                            format = sb2.toString();
                                                                            str3 = sb6.toString();
                                                                            sb3 = sb7.toString();
                                                                            str5 = sb == null ? null : sb.toString();
                                                                            z4 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                str21 = str20;
                                                                if (TextUtils.isEmpty(str21)) {
                                                                }
                                                                sb4 = null;
                                                                if (!TextUtils.isEmpty(sb4)) {
                                                                }
                                                            }
                                                        }
                                                        str19 = str18;
                                                        if (TextUtils.isEmpty(str19)) {
                                                        }
                                                        str20 = str19;
                                                        str21 = str20;
                                                        if (TextUtils.isEmpty(str21)) {
                                                        }
                                                        sb4 = null;
                                                        if (!TextUtils.isEmpty(sb4)) {
                                                        }
                                                    }
                                                    str16 = str9;
                                                    if (TextUtils.isEmpty(str24)) {
                                                    }
                                                    subThoroughfare = address.getSubThoroughfare();
                                                    if (TextUtils.isEmpty(subThoroughfare)) {
                                                    }
                                                    thoroughfare = address.getThoroughfare();
                                                    boolean z52 = z;
                                                    if (!TextUtils.isEmpty(thoroughfare)) {
                                                    }
                                                    if (!z2) {
                                                    }
                                                    locality = address.getLocality();
                                                    if (!TextUtils.isEmpty(locality)) {
                                                    }
                                                    String countryCode2 = address.getCountryCode();
                                                    countryName = address.getCountryName();
                                                    if (TextUtils.isEmpty(countryName)) {
                                                    }
                                                    countryName2 = address.getCountryName();
                                                    if (!TextUtils.isEmpty(countryName2)) {
                                                    }
                                                    locality2 = address.getLocality();
                                                    if (!TextUtils.isEmpty(locality2)) {
                                                    }
                                                    if (!z3) {
                                                    }
                                                    format = sb2.toString();
                                                    str3 = sb6.toString();
                                                    sb3 = sb7.toString();
                                                    if (sb == null) {
                                                    }
                                                    z4 = z52;
                                                }
                                            }
                                            str15 = str14;
                                            if (TextUtils.isEmpty(str15)) {
                                            }
                                            sb8 = null;
                                            if (address4 != null) {
                                            }
                                            str16 = str9;
                                            if (TextUtils.isEmpty(str24)) {
                                            }
                                            subThoroughfare = address.getSubThoroughfare();
                                            if (TextUtils.isEmpty(subThoroughfare)) {
                                            }
                                            thoroughfare = address.getThoroughfare();
                                            boolean z522 = z;
                                            if (!TextUtils.isEmpty(thoroughfare)) {
                                            }
                                            if (!z2) {
                                            }
                                            locality = address.getLocality();
                                            if (!TextUtils.isEmpty(locality)) {
                                            }
                                            String countryCode22 = address.getCountryCode();
                                            countryName = address.getCountryName();
                                            if (TextUtils.isEmpty(countryName)) {
                                            }
                                            countryName2 = address.getCountryName();
                                            if (!TextUtils.isEmpty(countryName2)) {
                                            }
                                            locality2 = address.getLocality();
                                            if (!TextUtils.isEmpty(locality2)) {
                                            }
                                            if (!z3) {
                                            }
                                            format = sb2.toString();
                                            str3 = sb6.toString();
                                            sb3 = sb7.toString();
                                            if (sb == null) {
                                            }
                                            z4 = z522;
                                        }
                                    }
                                    str13 = str12;
                                    if (TextUtils.isEmpty(str13)) {
                                    }
                                    str14 = str13;
                                    str15 = str14;
                                    if (TextUtils.isEmpty(str15)) {
                                    }
                                    sb8 = null;
                                    if (address4 != null) {
                                    }
                                    str16 = str9;
                                    if (TextUtils.isEmpty(str24)) {
                                    }
                                    subThoroughfare = address.getSubThoroughfare();
                                    if (TextUtils.isEmpty(subThoroughfare)) {
                                    }
                                    thoroughfare = address.getThoroughfare();
                                    boolean z5222 = z;
                                    if (!TextUtils.isEmpty(thoroughfare)) {
                                    }
                                    if (!z2) {
                                    }
                                    locality = address.getLocality();
                                    if (!TextUtils.isEmpty(locality)) {
                                    }
                                    String countryCode222 = address.getCountryCode();
                                    countryName = address.getCountryName();
                                    if (TextUtils.isEmpty(countryName)) {
                                    }
                                    countryName2 = address.getCountryName();
                                    if (!TextUtils.isEmpty(countryName2)) {
                                    }
                                    locality2 = address.getLocality();
                                    if (!TextUtils.isEmpty(locality2)) {
                                    }
                                    if (!z3) {
                                    }
                                    format = sb2.toString();
                                    str3 = sb6.toString();
                                    sb3 = sb7.toString();
                                    if (sb == null) {
                                    }
                                    z4 = z5222;
                                }
                            }
                            str11 = null;
                            if (TextUtils.isEmpty(str11)) {
                            }
                            str12 = str11;
                            str13 = str12;
                            if (TextUtils.isEmpty(str13)) {
                            }
                            str14 = str13;
                            str15 = str14;
                            if (TextUtils.isEmpty(str15)) {
                            }
                            sb8 = null;
                            if (address4 != null) {
                            }
                            str16 = str9;
                            if (TextUtils.isEmpty(str24)) {
                            }
                            subThoroughfare = address.getSubThoroughfare();
                            if (TextUtils.isEmpty(subThoroughfare)) {
                            }
                            thoroughfare = address.getThoroughfare();
                            boolean z52222 = z;
                            if (!TextUtils.isEmpty(thoroughfare)) {
                            }
                            if (!z2) {
                            }
                            locality = address.getLocality();
                            if (!TextUtils.isEmpty(locality)) {
                            }
                            String countryCode2222 = address.getCountryCode();
                            countryName = address.getCountryName();
                            if (TextUtils.isEmpty(countryName)) {
                            }
                            countryName2 = address.getCountryName();
                            if (!TextUtils.isEmpty(countryName2)) {
                            }
                            locality2 = address.getLocality();
                            if (!TextUtils.isEmpty(locality2)) {
                            }
                            if (!z3) {
                            }
                            format = sb2.toString();
                            str3 = sb6.toString();
                            sb3 = sb7.toString();
                            if (sb == null) {
                            }
                            z4 = z52222;
                        }
                        str7 = sb3;
                        str4 = str17;
                        str6 = str10;
                        str8 = str16;
                    } else {
                        format = b == 1 ? null : String.format(Locale.US, "Unknown address (%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(location2.getLongitude()));
                        str3 = format;
                        str4 = null;
                        str5 = null;
                        z4 = true;
                        str6 = null;
                        str7 = null;
                        str8 = null;
                    }
                    String str27 = format;
                    String str28 = str3;
                    if (TextUtils.isEmpty(str7)) {
                        ewbVar = ewbVar3;
                        location = location2;
                        gfcVar4 = null;
                    } else {
                        gfcVar4 = new gfc();
                        try {
                            fwb fwbVar = new fwb();
                            gfcVar4.geo = fwbVar;
                            ewbVar = ewbVar3;
                            location = location2;
                            try {
                                fwbVar.lat = location.getLatitude();
                                gfcVar4.geo._long = location.getLongitude();
                                gfcVar4.query_id = -1L;
                                gfcVar4.title = str7;
                                gfcVar4.icon = z4 ? "country" : "city";
                                gfcVar4.emoji = df6.b(str4);
                                if (z4) {
                                    gfcVar5 = null;
                                    try {
                                        M0 = md6.M0(2131751677, null);
                                    } catch (Exception unused7) {
                                        gfcVar = gfcVar5;
                                        gfcVar2 = gfcVar4;
                                        str2 = String.format(Locale.US, "Unknown address (%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()));
                                        str = str2;
                                        gfcVar3 = gfcVar2;
                                        pm.h3(new h97((Object) re6Var, str2, (Object) str, (Object) gfcVar3, (Object) gfcVar, (Object) location, (byte) 18));
                                        return;
                                    }
                                } else {
                                    M0 = md6.M0(2131747127, null);
                                }
                                gfcVar4.address = M0;
                                gfcVar4.geoAddress = ewbVar2;
                                ewbVar2.country_iso2 = str4;
                                if (!z4) {
                                    if (!TextUtils.isEmpty(str8)) {
                                        ewbVar2.state = str8;
                                    }
                                    if (!TextUtils.isEmpty(str6)) {
                                        ewbVar2.city = str6;
                                    }
                                }
                            } catch (Exception unused8) {
                                gfcVar2 = gfcVar4;
                                gfcVar = null;
                                str2 = String.format(Locale.US, "Unknown address (%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()));
                                str = str2;
                                gfcVar3 = gfcVar2;
                                pm.h3(new h97((Object) re6Var, str2, (Object) str, (Object) gfcVar3, (Object) gfcVar, (Object) location, (byte) 18));
                                return;
                            }
                        } catch (Exception unused9) {
                            location = location2;
                        }
                    }
                    try {
                        if (TextUtils.isEmpty(str5)) {
                            gfcVar = null;
                        } else {
                            gfcVar = new gfc();
                            try {
                                fwb fwbVar2 = new fwb();
                                gfcVar.geo = fwbVar2;
                                fwbVar2.lat = location.getLatitude();
                                gfcVar.geo._long = location.getLongitude();
                                gfcVar.query_id = -1L;
                                gfcVar.title = str5;
                                gfcVar.icon = "pin";
                                gfcVar.address = md6.M0(2131746992, null);
                                ewb ewbVar4 = ewbVar;
                                gfcVar.geoAddress = ewbVar4;
                                ewbVar4.country_iso2 = str4;
                                if (!TextUtils.isEmpty(str8)) {
                                    ewbVar4.state = str8;
                                }
                                if (!TextUtils.isEmpty(str6)) {
                                    ewbVar4.city = str6;
                                }
                                if (!TextUtils.isEmpty(sb4)) {
                                    ewbVar4.street = sb4.toString();
                                }
                            } catch (Exception unused10) {
                                gfcVar2 = gfcVar4;
                                str2 = String.format(Locale.US, "Unknown address (%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()));
                                str = str2;
                                gfcVar3 = gfcVar2;
                                pm.h3(new h97((Object) re6Var, str2, (Object) str, (Object) gfcVar3, (Object) gfcVar, (Object) location, (byte) 18));
                                return;
                            }
                        }
                        if (gfcVar4 == null && gfcVar == null && (c = df6.c(location.getLongitude(), location.getLatitude())) != null) {
                            gfc gfcVar6 = new gfc();
                            try {
                                fwb fwbVar3 = new fwb();
                                gfcVar6.geo = fwbVar3;
                                fwbVar3.lat = location.getLatitude();
                                gfcVar6.geo._long = location.getLongitude();
                                gfcVar6.query_id = -1L;
                                gfcVar6.title = c;
                                gfcVar6.icon = "pin";
                                gfcVar6.emoji = "🌊";
                                gfcVar6.address = "Ocean";
                                gfcVar4 = gfcVar6;
                            } catch (Exception unused11) {
                                gfcVar2 = gfcVar6;
                                str2 = String.format(Locale.US, "Unknown address (%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()));
                                str = str2;
                                gfcVar3 = gfcVar2;
                                pm.h3(new h97((Object) re6Var, str2, (Object) str, (Object) gfcVar3, (Object) gfcVar, (Object) location, (byte) 18));
                                return;
                            }
                        }
                        str2 = str27;
                        gfcVar3 = gfcVar4;
                        str = str28;
                    } catch (Exception unused12) {
                        gfcVar5 = null;
                        gfcVar = gfcVar5;
                        gfcVar2 = gfcVar4;
                        str2 = String.format(Locale.US, "Unknown address (%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()));
                        str = str2;
                        gfcVar3 = gfcVar2;
                        pm.h3(new h97((Object) re6Var, str2, (Object) str, (Object) gfcVar3, (Object) gfcVar, (Object) location, (byte) 18));
                        return;
                    }
                } catch (Exception unused13) {
                    location = location2;
                    gfcVar = null;
                    gfcVar2 = null;
                }
                pm.h3(new h97((Object) re6Var, str2, (Object) str, (Object) gfcVar3, (Object) gfcVar, (Object) location, (byte) 18));
                return;
            case 1:
                ut6 ut6Var = (ut6) this.c;
                boolean[] zArr = (boolean[]) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                byte b2 = this.b;
                int[] iArr = (int[]) this.f;
                ArrayList[] arrayListArr = ut6Var.K;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ut6Var.j1(((jpd) arrayList2.get(i4)).set.id, false);
                    ((jpd) arrayList2.get(i4)).set.archived = false;
                    arrayListArr[b2].add(iArr[i4], (jpd) arrayList2.get(i4));
                    ut6Var.M.k(((jpd) arrayList2.get(i4)).set.id, (jpd) arrayList2.get(i4));
                    ut6Var.N.k(((jpd) arrayList2.get(i4)).set.id, (jpd) arrayList2.get(i4));
                    ut6Var.R.put(((jpd) arrayList2.get(i4)).set.short_name, (jpd) arrayList2.get(i4));
                    ut6Var.X.l(((jpd) arrayList2.get(i4)).set.id);
                }
                ArrayList arrayList3 = arrayListArr[b2];
                int i5 = ut6Var.c0[b2];
                long[] jArr = ut6Var.b0;
                long t = ut6.t(arrayList3);
                jArr[b2] = t;
                ut6Var.O1(b2, i5, t, arrayList3);
                ut6Var.getNotificationCenter().k(63, Integer.valueOf(b2), Boolean.TRUE);
                return;
            case 2:
                hg7 hg7Var = (hg7) this.c;
                String str29 = (String) this.d;
                byte b3 = this.b;
                Object[] objArr = (Object[]) this.e;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    try {
                        String a = Utilities.a(str29);
                        if (a != null) {
                            SQLiteDatabase sQLiteDatabase = hg7Var.b;
                            Locale locale4 = Locale.US;
                            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, parent FROM sent_files_v2 WHERE uid = '" + a + "' AND type = " + ((int) b3), new Object[0]);
                            if (queryFinalized.next() && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                                fec TLdeserialize = fec.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                byteBufferValue.reuse();
                                if (TLdeserialize instanceof kec) {
                                    objArr[0] = ((kec) TLdeserialize).document;
                                } else if (TLdeserialize instanceof zec) {
                                    objArr[0] = ((zec) TLdeserialize).photo;
                                }
                                if (objArr[0] != null) {
                                    objArr[1] = queryFinalized.stringValue(1);
                                }
                            }
                            queryFinalized.dispose();
                        }
                    } finally {
                        countDownLatch.countDown();
                    }
                } catch (Exception e) {
                    hg7Var.p(e, true);
                }
                return;
            default:
                hg7 hg7Var2 = (hg7) this.c;
                String str30 = (String) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte b4 = this.b;
                String str31 = (String) this.f;
                try {
                    String a2 = Utilities.a(str30);
                    if (a2 != null) {
                        if (tLObject instanceof TLRPC.Photo) {
                            fecVar = new zec();
                            fecVar.photo = (TLRPC.Photo) tLObject;
                            fecVar.flags |= 1;
                        } else if (tLObject instanceof dsb) {
                            fecVar = new kec();
                            fecVar.document = (dsb) tLObject;
                            fecVar.flags |= 1;
                        } else {
                            fecVar = null;
                        }
                        if (fecVar == null) {
                            return;
                        }
                        sQLitePreparedStatement = hg7Var2.b.executeFast("REPLACE INTO sent_files_v2 VALUES(?, ?, ?, ?)");
                        try {
                            try {
                                sQLitePreparedStatement.requery();
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(fecVar.getObjectSize());
                                fecVar.serializeToStream(nativeByteBuffer);
                                sQLitePreparedStatement.bindString(1, a2);
                                sQLitePreparedStatement.bindInteger(2, b4);
                                sQLitePreparedStatement.bindByteBuffer(3, nativeByteBuffer);
                                sQLitePreparedStatement.bindString(4, str31);
                                sQLitePreparedStatement.step();
                                nativeByteBuffer.reuse();
                            } catch (Exception e2) {
                                e = e2;
                                hg7Var2.p(e, true);
                                if (sQLitePreparedStatement == null) {
                                    return;
                                }
                                sQLitePreparedStatement.dispose();
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            throw th;
                        }
                    } else {
                        sQLitePreparedStatement = null;
                    }
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                } catch (Exception e3) {
                    e = e3;
                    sQLitePreparedStatement = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLitePreparedStatement = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    throw th;
                }
                sQLitePreparedStatement.dispose();
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ af6(ih0 ih0Var, Serializable serializable, Object obj, int i, Serializable serializable2, byte b) {
        this.a = b;
        this.c = ih0Var;
        this.d = serializable;
        this.e = obj;
        this.b = i;
        this.f = serializable2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ af6(Locale locale, Location location, int i, Locale locale2, re6 re6Var) {
        this.a = (byte) 0;
        this.c = locale;
        this.e = location;
        this.b = i;
        this.d = locale2;
        this.f = re6Var;
    }
}
