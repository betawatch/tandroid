// default package

import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class d4i {
    public static void a(a9c a9cVar, lgc lgcVar) {
        lgcVar.voiceTranscription = a9cVar.voiceTranscription;
        lgcVar.voiceTranscriptionOpen = a9cVar.voiceTranscriptionOpen;
        lgcVar.voiceTranscriptionFinal = a9cVar.voiceTranscriptionFinal;
        lgcVar.voiceTranscriptionForce = a9cVar.voiceTranscriptionForce;
        lgcVar.voiceTranscriptionRated = a9cVar.voiceTranscriptionRated;
        lgcVar.voiceTranscriptionId = a9cVar.voiceTranscriptionId;
        lgcVar.voiceTranscriptionLocal = a9cVar.voiceTranscriptionLocal;
        lgcVar.voiceTranscriptionWords = a9cVar.voiceTranscriptionWords;
        lgcVar.voiceTranscriptionExpanded = a9cVar.voiceTranscriptionExpanded;
        lgcVar.premiumEffectWasPlayed = a9cVar.premiumEffectWasPlayed;
        lgcVar.originalLanguage = a9cVar.originalLanguage;
        lgcVar.videoSpeechLanguage = a9cVar.videoSpeechLanguage;
        lgcVar.translatedToLanguage = a9cVar.translatedToLanguage;
        lgcVar.translatedPoll = a9cVar.translatedPoll;
        lgcVar.translatedText = a9cVar.translatedText;
        lgcVar.translatedRichMessage = a9cVar.translatedRichMessage;
        lgcVar.errorAllowedPriceStars = a9cVar.errorAllowedPriceStars;
        lgcVar.errorNewPriceStars = a9cVar.errorNewPriceStars;
        lgcVar.translatedVoiceTranscription = a9cVar.translatedVoiceTranscription;
        lgcVar.summarizedOpen = a9cVar.summarizedOpen;
        lgcVar.summaryText = a9cVar.summaryText;
        lgcVar.translatedSummaryText = a9cVar.translatedSummaryText;
        lgcVar.translatedSummaryLanguage = a9cVar.translatedSummaryLanguage;
    }

    public static void b(a9c a9cVar, NativeByteBuffer nativeByteBuffer) {
        if (nativeByteBuffer == null) {
            return;
        }
        int readInt32 = nativeByteBuffer.readInt32(true);
        if (readInt32 == 1) {
            new o47(a9cVar).readParams(nativeByteBuffer, true);
        } else {
            zi4.h(dja.j(readInt32, "can't read params version = "));
        }
    }

    public static NativeByteBuffer c(a9c a9cVar) {
        b9c b9cVar = a9cVar.action;
        if (!((b9cVar instanceof rac) && ((rac) b9cVar).comment_encrypted_preparing) && a9cVar.voiceTranscription == null && a9cVar.translatedVoiceTranscription == null && !a9cVar.voiceTranscriptionOpen && !a9cVar.summarizedOpen && a9cVar.summaryText == null && a9cVar.translatedSummaryLanguage == null && a9cVar.translatedSummaryText == null && !a9cVar.voiceTranscriptionFinal && !a9cVar.voiceTranscriptionRated && !a9cVar.voiceTranscriptionForce && a9cVar.voiceTranscriptionId == 0 && !a9cVar.voiceTranscriptionLocal && a9cVar.voiceTranscriptionWords == null && !a9cVar.voiceTranscriptionExpanded && !a9cVar.premiumEffectWasPlayed && a9cVar.originalLanguage == null && a9cVar.videoSpeechLanguage == null && a9cVar.translatedToLanguage == null && a9cVar.translatedPoll == null && a9cVar.translatedText == null && a9cVar.translatedRichMessage == null && a9cVar.errorAllowedPriceStars == 0 && a9cVar.errorNewPriceStars == 0) {
            return null;
        }
        o47 o47Var = new o47(a9cVar);
        try {
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(o47Var.getObjectSize());
            o47Var.serializeToStream(nativeByteBuffer);
            return nativeByteBuffer;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
